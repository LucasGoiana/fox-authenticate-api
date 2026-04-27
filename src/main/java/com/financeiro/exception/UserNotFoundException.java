package com.financeiro.exception;

/**
 * Lançada quando a busca de um usuário por ID não retorna resultado.
 * Mapeada para HTTP 404 Not Found pelo {@link GlobalExceptionHandler}.
 */
public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(Long id) {
        super("User not found with id: " + id);
    }
}
