package com.financeiro.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repositório para operações de persistência de usuários.
 * Os métodos de consulta são derivados pelo Spring Data JPA — nenhum SQL manual é utilizado.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /** Verifica se um email já está cadastrado no sistema. */
    boolean existsByEmail(String email);

    /** Verifica se um email pertence a outro usuário — usado para validar alterações de email no update. */
    boolean existsByEmailAndIdNot(String email, Long id);

    /** Busca um usuário pelo email — utilizado durante o login e a validação do token JWT. */
    Optional<User> findByEmail(String email);
}
