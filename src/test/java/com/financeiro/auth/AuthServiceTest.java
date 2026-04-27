package com.financeiro.auth;

import com.financeiro.auth.record.LoginRequest;
import com.financeiro.exception.InvalidCredentialsException;
import com.financeiro.user.User;
import com.financeiro.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Testes unitários para {@link AuthService}.
 * Cobre as regras de negócio de autenticação, geração de token e cenários de erro.
 */
@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    // -------------------------------------------------------------------------
    // authenticate
    // -------------------------------------------------------------------------

    @Test
    void authenticate_shouldReturnTokenWhenCredentialsAreValid() {
        // cenário: usuário existe e a senha confere — deve gerar e retornar o token JWT
        var user = buildUser();
        var request = new LoginRequest("john@example.com", "secret123");

        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("secret123", "hashed")).thenReturn(true);
        when(jwtService.generateToken(user)).thenReturn("jwt-token");

        var response = authService.authenticate(request);

        assertThat(response.token()).isEqualTo("jwt-token");
    }

    @Test
    void authenticate_shouldThrowWhenEmailNotFound() {
        // cenário: email não cadastrado — deve lançar credenciais inválidas sem revelar o motivo
        var request = new LoginRequest("unknown@example.com", "secret123");
        when(userRepository.findByEmail("unknown@example.com")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authService.authenticate(request))
                .isInstanceOf(InvalidCredentialsException.class)
                .hasMessage("Invalid email or password");

        // o token nunca deve ser gerado quando as credenciais são inválidas
        verify(jwtService, never()).generateToken(any());
    }

    @Test
    void authenticate_shouldThrowWhenPasswordDoesNotMatch() {
        // cenário: email existe mas a senha está errada — deve lançar credenciais inválidas
        var user = buildUser();
        var request = new LoginRequest("john@example.com", "wrong-password");

        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrong-password", "hashed")).thenReturn(false);

        assertThatThrownBy(() -> authService.authenticate(request))
                .isInstanceOf(InvalidCredentialsException.class)
                .hasMessage("Invalid email or password");

        verify(jwtService, never()).generateToken(any());
    }

    @Test
    void authenticate_shouldNeverExposeWhichCredentialIsWrong() {
        // garante que email inválido e senha inválida lançam a mesma exceção com a mesma mensagem,
        // impedindo que o cliente descubra qual campo está incorreto
        var user = buildUser();

        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches(any(), any())).thenReturn(false);

        when(userRepository.findByEmail("notfound@example.com")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authService.authenticate(new LoginRequest("notfound@example.com", "any")))
                .isInstanceOf(InvalidCredentialsException.class)
                .hasMessage("Invalid email or password");

        assertThatThrownBy(() -> authService.authenticate(new LoginRequest("john@example.com", "wrong")))
                .isInstanceOf(InvalidCredentialsException.class)
                .hasMessage("Invalid email or password");
    }

    // -------------------------------------------------------------------------
    // loadUserByUsername
    // -------------------------------------------------------------------------

    @Test
    void loadUserByUsername_shouldReturnUserWhenFound() {
        // cenário: o Spring Security chama este método durante a validação do token JWT
        var user = buildUser();
        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));

        var result = authService.loadUserByUsername("john@example.com");

        assertThat(result.getUsername()).isEqualTo("john@example.com");
    }

    @Test
    void loadUserByUsername_shouldThrowWhenUserNotFound() {
        // cenário: token com email que não existe mais no banco — deve rejeitar a autenticação
        when(userRepository.findByEmail("ghost@example.com")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authService.loadUserByUsername("ghost@example.com"))
                .isInstanceOf(UsernameNotFoundException.class);
    }

    // -------------------------------------------------------------------------
    // helpers
    // -------------------------------------------------------------------------

    private User buildUser() {
        return User.builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .password("hashed")
                .build();
    }
}
