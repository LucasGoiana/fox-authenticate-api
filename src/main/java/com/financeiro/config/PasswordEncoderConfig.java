package com.financeiro.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Configuração isolada do PasswordEncoder.
 * Separada do SecurityConfig para evitar dependência circular:
 * SecurityConfig → JwtAuthenticationFilter → AuthService → PasswordEncoder → SecurityConfig.
 */
@Configuration
public class PasswordEncoderConfig {

    /** Bean BCrypt utilizado para criptografar e comparar senhas em toda a aplicação. */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
