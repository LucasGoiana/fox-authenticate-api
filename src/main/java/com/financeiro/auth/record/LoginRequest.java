package com.financeiro.auth.record;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Record de entrada para o endpoint de login (POST /auth/login).
 * As anotações de validação garantem que email e senha não estejam em branco
 * e que o email tenha um formato válido antes de chegar ao service.
 */
public record LoginRequest(

        // deve ser um endereço de email válido e não pode estar vazio
        @Email(message = "Email must be valid")
        @NotBlank(message = "Email is required")
        String email,

        // a senha em texto puro é comparada com o hash BCrypt armazenado no banco
        @NotBlank(message = "Password is required")
        String password
) {}
