package com.hubpedro.agenciarodoviaria.model.dto;

import com.hubpedro.agenciarodoviaria.model.entity.User;
import com.hubpedro.agenciarodoviaria.model.enums.TipoUsuario;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Value;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO for {@link User}
 */
@Value
@Builder
public class UserDTO implements Serializable {

    @Size(min = 5 , max = 255)
    String nome;

    @Email
    String email;

    @Size(min = 8, max = 255)
    String senha;

    @Size(max=13)
    String telefone;

    @Size(min = 14, max = 14)
    String cpf;

    byte[] foto;

    TipoUsuario tipo;

    @CreationTimestamp
    LocalDateTime dataCadastro;

    boolean ativo;
}