package com.financeiro.exception;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Handler centralizado de exceções para toda a aplicação.
 * Intercepta exceções lançadas por qualquer controller e retorna respostas de erro
 * padronizadas em JSON, mantendo a formatação consistente em todos os endpoints.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** Retorna 404 quando o usuário solicitado não existe. */
    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleUserNotFound(UserNotFoundException ex) {
        return Map.of("error", ex.getMessage());
    }

    /** Retorna 409 quando o email informado já está cadastrado. */
    @ExceptionHandler(DuplicateEmailException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> handleDuplicateEmail(DuplicateEmailException ex) {
        return Map.of("error", ex.getMessage());
    }

    /**
     * Retorna 401 quando o email não existe ou a senha não confere durante o login.
     * A mensagem genérica impede que o cliente descubra qual campo está incorreto.
     */
    @ExceptionHandler(InvalidCredentialsException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public Map<String, String> handleInvalidCredentials(InvalidCredentialsException ex) {
        return Map.of("error", ex.getMessage());
    }

    /** Retorna 400 com a lista de mensagens por campo quando a validação do Bean Validation falha. */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, List<String>> handleValidation(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .toList();
        return Map.of("errors", errors);
    }
}
