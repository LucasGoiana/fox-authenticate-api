package com.financeiro.auth;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HexFormat;

/**
 * Serviço responsável pela geração e validação de tokens JWT.
 * O token contém apenas o subject (email) — nenhuma informação sensível é incluída.
 */
@Service
public class JwtService {

    // chave secreta em hexadecimal definida no application.yml
    @Value("${jwt.secret}")
    private String secret;

    // tempo de expiração em milissegundos definido no application.yml
    @Value("${jwt.expiration}")
    private long expiration;

    /**
     * Gera um token JWT assinado com o email do usuário como subject.
     * Define a data de emissão e o tempo de expiração com base na configuração.
     */
    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                .subject(userDetails.getUsername())     // email do usuário como identificador
                .issuedAt(new Date())                   // data/hora de emissão
                .expiration(new Date(System.currentTimeMillis() + expiration)) // prazo de validade
                .signWith(signingKey())                 // assina com HMAC-SHA256
                .compact();
    }

    /** Extrai o email (subject) embutido no token. */
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    /**
     * Verifica se o token é válido para o usuário informado.
     * O token é válido se o subject bate com o email do usuário e não está expirado.
     */
    public boolean isTokenValid(String token, UserDetails userDetails) {
        String username = extractUsername(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    /** Retorna true se a data de expiração do token já passou. */
    private boolean isTokenExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date());
    }

    /**
     * Faz o parse do token JWT e retorna todos os claims do payload.
     * Lança exceção se a assinatura for inválida ou o token estiver malformado.
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(signingKey())   // valida a assinatura com a chave secreta
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * Converte a chave secreta de hexadecimal para um SecretKey compatível com HMAC-SHA256.
     * A chave precisa ter pelo menos 256 bits (32 bytes) para o algoritmo HS256.
     */
    private SecretKey signingKey() {
        byte[] keyBytes = HexFormat.of().parseHex(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
