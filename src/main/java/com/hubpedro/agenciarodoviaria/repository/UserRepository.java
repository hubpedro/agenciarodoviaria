package com.hubpedro.agenciarodoviaria.repository;

import com.hubpedro.agenciarodoviaria.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository para gerenciar operações de banco de dados da entidade Usuario.
 * Spring Data JPA gera automaticamente a implementação dos métodos.
 */
@Repository // Marca como componente de acesso a dados do Spring
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Busca um usuário pelo email.
     * @param email - Email do usuário
     * @return Optional contendo o usuário se encontrado
     */
    Optional<User> findByEmail(String email);

    /**
     * Busca um usuário pelo CPF.
     * @param cpf - CPF do usuário
     * @return Optional contendo o usuário se encontrado
     */
    Optional<User> findByCpf(String cpf);

    /**
     * Verifica se existe um usuário com o email informado.
     * Útil para validações antes de criar novo usuário.
     * @param email - Email a ser verificado
     * @return true se existe, false caso contrário
     */
    boolean existsByEmail(String email); // CORRIGIDO: era "existByEmail"
}
