package com.financeiro.auth;

import com.financeiro.auth.record.LoginRequest;
import com.financeiro.auth.record.TokenResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller REST responsável pelos endpoints de autenticação.
 * Recebe e retorna apenas Records (DTOs) — toda a lógica de autenticação
 * é delegada ao {@link AuthService}.
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Autentica o usuário e retorna um token JWT.
     * O @Valid aciona as anotações de validação do {@link LoginRequest}
     * antes de chegar ao service — email inválido ou campos em branco retornam 400.
     */
    @PostMapping("/login")
    public TokenResponse login(@RequestBody @Valid LoginRequest request) {
        return authService.authenticate(request);
    }
}
