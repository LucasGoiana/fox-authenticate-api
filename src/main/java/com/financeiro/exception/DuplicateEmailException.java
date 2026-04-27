package com.financeiro.exception;

/**
 * Lançada quando um usuário tenta se cadastrar ou atualizar com um email já em uso.
 * Mapeada para HTTP 409 Conflict pelo {@link GlobalExceptionHandler}.
 */
public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String email) {
        super("Email already in use: " + email);
    }
}
