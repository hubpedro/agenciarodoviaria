package com.hubpedro.agenciarodoviaria.model.mapper;

import com.hubpedro.agenciarodoviaria.model.dto.UserDTO;
import com.hubpedro.agenciarodoviaria.model.entity.User;
import org.springframework.stereotype.Component;

/**
 * Mapper responsável por converter entre User (entidade) e UserDTO.
 * Utiliza o padrão Builder do Lombok para construção dos objetos.
 */
@Component
public class UserMapper {

    /**
     * Converte UserDTO para User (entidade).
     * Usado ao criar/atualizar usuários a partir de requisições.
     *
     * @param dto - DTO com dados do usuário
     * @return User entity
     */
    public User toEntity(UserDTO dto) {
        if (dto == null) {
            return null;
        }

        return User.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .senha(dto.getSenha())
                .telefone(dto.getTelefone())
                .cpf(dto.getCpf())
                .foto(dto.getFoto())
                .tipo(dto.getTipo()) // Enum já vem correto do DTO
                .dataCadastro(dto.getDataCadastro())
                .ativo(dto.isAtivo())
                .build();
    }

    /**
     * Converte User (entidade) para UserDTO.
     * Usado ao retornar dados em respostas de API.
     * IMPORTANTE: Não expõe a senha por segurança.
     *
     * @param entity - Entidade User
     * @return UserDTO
     */
    public UserDTO toDTO(User entity) {
        if (entity == null) {
            return null;
        }

        return UserDTO.builder()
                .nome(entity.getNome())
                .email(entity.getEmail())
                // NOTA: Senha NÃO é exposta no DTO por segurança
                .telefone(entity.getTelefone())
                .cpf(entity.getCpf())
                .foto(entity.getFoto())
                .tipo(entity.getTipo()) // Enum já é do tipo correto
                .dataCadastro(entity.getDataCadastro())
                .ativo(entity.isAtivo())
                .build();
    }
}
