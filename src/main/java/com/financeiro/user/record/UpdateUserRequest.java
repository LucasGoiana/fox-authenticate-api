package com.financeiro.user.record;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Record de entrada para o endpoint de atualização de usuário (PUT /users/{id}).
 * A senha é opcional — quando nula ou vazia, a senha existente é mantida sem alteração.
 */
public record UpdateUserRequest(
        @NotBlank String name,
        @Email @NotBlank String email,
        String password
) {}
