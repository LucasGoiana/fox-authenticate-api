package com.financeiro.user.record;

/**
 * Record de saída retornado por todos os endpoints de usuário.
 * A senha é intencionalmente omitida para não ser exposta via API.
 */
public record UserResponse(
        Long id,
        String name,
        String email
) {}
