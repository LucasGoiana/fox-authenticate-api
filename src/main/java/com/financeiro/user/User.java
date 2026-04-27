package com.financeiro.user;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

/**
 * Entidade que representa um usuário do sistema.
 * Implementa {@link UserDetails} para integração com o Spring Security,
 * permitindo que o framework carregue e autentique o usuário pelo email.
 * Senhas nunca são armazenadas em texto puro — BCrypt é aplicado antes da persistência.
 */
@Entity
@Table(name = "tb_users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    // armazenado como hash BCrypt — nunca como texto puro
    @Column(nullable = false)
    private String password;

    /**
     * Retorna lista vazia pois o sistema não utiliza controle de roles por enquanto.
     * Necessário para satisfazer o contrato do {@link UserDetails}.
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    /**
     * Retorna o email como identificador único do usuário no Spring Security.
     * O email é utilizado como subject no token JWT.
     */
    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return false;
    }

    @Override
    public boolean isAccountNonLocked() {
        return false;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return false;
    }

    @Override
    public boolean isEnabled() {
        return false;
    }
}
