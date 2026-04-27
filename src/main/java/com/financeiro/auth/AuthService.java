package com.financeiro.auth;

import com.financeiro.auth.record.LoginRequest;
import com.financeiro.auth.record.TokenResponse;
import com.financeiro.exception.InvalidCredentialsException;
import com.financeiro.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Serviço responsável pela lógica de autenticação.
 * Implementa {@link UserDetailsService} para integração com o Spring Security,
 * permitindo que o filtro JWT carregue o usuário pelo email durante a validação do token.
 */
@Service
@RequiredArgsConstructor
public class AuthService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    /**
     * Carrega o usuário pelo email — chamado internamente pelo Spring Security
     * durante a validação do token JWT no filtro de autenticação.
     * Lança {@link UsernameNotFoundException} se o email não existir no banco.
     */
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
    }

    /**
     * Autentica o usuário com email e senha.
     * Busca o usuário no banco, compara a senha com BCrypt e gera o token JWT.
     * Para não revelar qual dado está errado, lança a mesma exceção para email
     * inexistente e para senha inválida.
     */
    public TokenResponse authenticate(LoginRequest request) {
        // busca o usuário pelo email — lança credenciais inválidas se não encontrar
        UserDetails user = userRepository.findByEmail(request.email())
                .orElseThrow(InvalidCredentialsException::new);

        // compara a senha em texto puro com o hash BCrypt armazenado no banco
        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new InvalidCredentialsException();
        }

        // gera e retorna o token JWT com o email como subject
        return new TokenResponse(jwtService.generateToken(user));
    }
}
