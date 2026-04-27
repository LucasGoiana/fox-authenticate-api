package com.financeiro.user;

import com.financeiro.exception.DuplicateEmailException;
import com.financeiro.exception.UserNotFoundException;
import com.financeiro.user.record.CreateUserRequest;
import com.financeiro.user.record.UpdateUserRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Testes unitários para {@link UserService}.
 * Cobre as regras de negócio, cenários de erro e a segurança das senhas.
 */
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    // -------------------------------------------------------------------------
    // create
    // -------------------------------------------------------------------------

    @Test
    void create_shouldCreateUserSuccessfully() {
        var request = new CreateUserRequest("John Doe", "john@example.com", "secret123");
        when(userRepository.existsByEmail("john@example.com")).thenReturn(false);
        when(passwordEncoder.encode("secret123")).thenReturn("hashed");
        when(userRepository.save(any(User.class))).thenAnswer(inv -> {
            User user = inv.getArgument(0);
            user.setId(1L);
            return user;
        });

        var response = userService.create(request);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.name()).isEqualTo("John Doe");
        assertThat(response.email()).isEqualTo("john@example.com");
    }

    @Test
    void create_shouldThrowWhenEmailAlreadyExists() {
        var request = new CreateUserRequest("John Doe", "john@example.com", "secret123");
        when(userRepository.existsByEmail("john@example.com")).thenReturn(true);

        assertThatThrownBy(() -> userService.create(request))
                .isInstanceOf(DuplicateEmailException.class)
                .hasMessageContaining("john@example.com");

        verify(userRepository, never()).save(any());
    }

    @Test
    void create_shouldEncryptPasswordWithBCrypt() {
        var request = new CreateUserRequest("John Doe", "john@example.com", "secret123");
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(passwordEncoder.encode("secret123")).thenReturn("bcrypt-hashed");
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        userService.create(request);

        verify(userRepository).save(argThat(user ->
                user.getPassword().equals("bcrypt-hashed") && !user.getPassword().equals("secret123")
        ));
    }

    // -------------------------------------------------------------------------
    // findAll
    // -------------------------------------------------------------------------

    @Test
    void findAll_shouldReturnAllUsersWithoutPassword() {
        var user = User.builder().id(1L).name("John Doe").email("john@example.com").password("hashed").build();
        when(userRepository.findAll()).thenReturn(List.of(user));

        var result = userService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.getFirst().id()).isEqualTo(1L);
        assertThat(result.getFirst().name()).isEqualTo("John Doe");
        assertThat(result.getFirst().email()).isEqualTo("john@example.com");
    }

    @Test
    void findAll_shouldReturnEmptyListWhenNoUsersExist() {
        when(userRepository.findAll()).thenReturn(List.of());

        var result = userService.findAll();

        assertThat(result).isEmpty();
    }

    // -------------------------------------------------------------------------
    // findById
    // -------------------------------------------------------------------------

    @Test
    void findById_shouldReturnUserWhenFound() {
        var user = User.builder().id(1L).name("John Doe").email("john@example.com").password("hashed").build();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        var response = userService.findById(1L);

        assertThat(response.id()).isEqualTo(1L);
        assertThat(response.name()).isEqualTo("John Doe");
        assertThat(response.email()).isEqualTo("john@example.com");
    }

    @Test
    void findById_shouldThrowWhenUserNotFound() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.findById(99L))
                .isInstanceOf(UserNotFoundException.class)
                .hasMessageContaining("99");
    }

    // -------------------------------------------------------------------------
    // update
    // -------------------------------------------------------------------------

    @Test
    void update_shouldUpdateNameAndEmailSuccessfully() {
        var user = User.builder().id(1L).name("Old Name").email("old@example.com").password("hashed").build();
        var request = new UpdateUserRequest("New Name", "new@example.com", null);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.existsByEmailAndIdNot("new@example.com", 1L)).thenReturn(false);
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        var response = userService.update(1L, request);

        assertThat(response.name()).isEqualTo("New Name");
        assertThat(response.email()).isEqualTo("new@example.com");
    }

    @Test
    void update_shouldEncryptNewPasswordWhenProvided() {
        var user = User.builder().id(1L).name("John").email("john@example.com").password("old-hashed").build();
        var request = new UpdateUserRequest("John", "john@example.com", "newpassword");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.existsByEmailAndIdNot("john@example.com", 1L)).thenReturn(false);
        when(passwordEncoder.encode("newpassword")).thenReturn("new-hashed");
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        userService.update(1L, request);

        verify(userRepository).save(argThat(u -> u.getPassword().equals("new-hashed")));
    }

    @Test
    void update_shouldKeepExistingPasswordWhenNotProvided() {
        var user = User.builder().id(1L).name("John").email("john@example.com").password("existing-hashed").build();
        var request = new UpdateUserRequest("John", "john@example.com", null);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.existsByEmailAndIdNot("john@example.com", 1L)).thenReturn(false);
        when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        userService.update(1L, request);

        verify(passwordEncoder, never()).encode(any());
        verify(userRepository).save(argThat(u -> u.getPassword().equals("existing-hashed")));
    }

    @Test
    void update_shouldThrowWhenEmailAlreadyTakenByAnotherUser() {
        var user = User.builder().id(1L).name("John").email("john@example.com").password("hashed").build();
        var request = new UpdateUserRequest("John", "taken@example.com", null);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.existsByEmailAndIdNot("taken@example.com", 1L)).thenReturn(true);

        assertThatThrownBy(() -> userService.update(1L, request))
                .isInstanceOf(DuplicateEmailException.class)
                .hasMessageContaining("taken@example.com");

        verify(userRepository, never()).save(any());
    }

    @Test
    void update_shouldThrowWhenUserNotFound() {
        var request = new UpdateUserRequest("John", "john@example.com", null);
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.update(99L, request))
                .isInstanceOf(UserNotFoundException.class);
    }

    // -------------------------------------------------------------------------
    // delete
    // -------------------------------------------------------------------------

    @Test
    void delete_shouldDeleteUserSuccessfully() {
        when(userRepository.existsById(1L)).thenReturn(true);

        userService.delete(1L);

        verify(userRepository).deleteById(1L);
    }

    @Test
    void delete_shouldThrowWhenUserNotFound() {
        when(userRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> userService.delete(99L))
                .isInstanceOf(UserNotFoundException.class)
                .hasMessageContaining("99");

        verify(userRepository, never()).deleteById(any());
    }
}
