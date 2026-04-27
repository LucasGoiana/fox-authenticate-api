package com.financeiro.exception;

/**
 * Lançada quando as credenciais informadas no login são inválidas.
 * Usada tanto para email inexistente quanto para senha incorreta — a mensagem genérica
 * evita revelar ao cliente qual das duas informações está errada (segurança por obscuridade).
 * Mapeada para HTTP 401 Unauthorized pelo {@link GlobalExceptionHandler}.
 */
public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException() {
        super("Invalid email or password");
    }
}
