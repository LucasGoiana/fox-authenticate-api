package com.financeiro.user.record;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Record de entrada para o endpoint de criação de usuário (POST /users).
 * A senha recebida aqui é criptografada pelo serviço antes de ser persistida.
 */
public record CreateUserRequest(
        @NotBlank String name,
        @Email @NotBlank String email,
        @NotBlank String password
) {}
