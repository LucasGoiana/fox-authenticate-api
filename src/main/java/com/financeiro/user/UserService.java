package com.financeiro.user;

import com.financeiro.exception.DuplicateEmailException;
import com.financeiro.exception.UserNotFoundException;
import com.financeiro.user.record.CreateUserRequest;
import com.financeiro.user.record.UpdateUserRequest;
import com.financeiro.user.record.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Serviço responsável pelas regras de negócio dos usuários.
 * Centraliza criação, consulta, atualização e remoção, garantindo
 * que senhas sejam sempre criptografadas antes de serem persistidas.
 */
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Cria um novo usuário após validar a unicidade do email.
     * A senha é criptografada com BCrypt antes de ser salva.
     */
    public UserResponse create(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new DuplicateEmailException(request.email());
        }

        User user = User.builder()
                .name(request.name())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .build();

        return toResponse(userRepository.save(user));
    }

    /** Retorna todos os usuários cadastrados sem expor as senhas. */
    public List<UserResponse> findAll() {
        return userRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    /** Busca um usuário pelo ID. Lança {@link UserNotFoundException} se não encontrado. */
    public UserResponse findById(Long id) {
        return userRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    /**
     * Atualiza os dados de um usuário existente.
     * A senha só é alterada se um novo valor não nulo e não vazio for informado —
     * caso contrário, a senha atual é preservada.
     */
    public UserResponse update(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        if (userRepository.existsByEmailAndIdNot(request.email(), id)) {
            throw new DuplicateEmailException(request.email());
        }

        user.setName(request.name());
        user.setEmail(request.email());

        if (request.password() != null && !request.password().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.password()));
        }

        return toResponse(userRepository.save(user));
    }

    /** Remove um usuário pelo ID. Lança {@link UserNotFoundException} se não encontrado. */
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException(id);
        }
        userRepository.deleteById(id);
    }

    /** Converte a entidade User para o record de resposta, omitindo a senha. */
    private UserResponse toResponse(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }
}
