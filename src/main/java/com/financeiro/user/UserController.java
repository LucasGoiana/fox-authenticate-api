package com.financeiro.user;

import com.financeiro.user.record.CreateUserRequest;
import com.financeiro.user.record.UpdateUserRequest;
import com.financeiro.user.record.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST para gerenciamento de usuários.
 * Recebe e retorna apenas Records (DTOs) — toda regra de negócio
 * é delegada ao {@link UserService}.
 */
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /** Cria um novo usuário. Retorna 201 Created com os dados do usuário criado. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(@RequestBody @Valid CreateUserRequest request) {
        return userService.create(request);
    }

    /** Retorna a lista de todos os usuários sem expor as senhas. */
    @GetMapping
    public List<UserResponse> findAll() {
        return userService.findAll();
    }

    /** Busca um usuário pelo ID. Retorna 404 se não encontrado. */
    @GetMapping("/{id}")
    public UserResponse findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    /** Atualiza os dados de um usuário existente. */
    @PutMapping("/{id}")
    public UserResponse update(@PathVariable Long id, @RequestBody @Valid UpdateUserRequest request) {
        return userService.update(id, request);
    }

    /** Remove um usuário pelo ID. Retorna 204 No Content em caso de sucesso. */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
