package com.financeiro.auth.record;

/**
 * Record de saída retornado após autenticação bem-sucedida.
 * Contém apenas o token JWT gerado — a senha e outros dados sensíveis nunca são expostos.
 * O cliente deve enviar este token no header Authorization: Bearer <token> nas próximas requisições.
 */
public record TokenResponse(String token) {}
