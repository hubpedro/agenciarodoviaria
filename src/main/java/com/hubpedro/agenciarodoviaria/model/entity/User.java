package com.hubpedro.agenciarodoviaria.model.entity;

import com.hubpedro.agenciarodoviaria.model.enums.TipoUsuario;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String senha;

    private String telefone;

    @Column(unique = true)
    private String cpf;

    @Lob
    private byte[] foto;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoUsuario tipo;

    private LocalDateTime dataCadastro;

    @Column(nullable = false)
    private boolean ativo = true;

    @OneToMany(mappedBy = "titular")
    private List<Reserva> reservas;
}