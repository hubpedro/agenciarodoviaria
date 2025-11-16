package com.hubpedro.agenciarodoviaria.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "mapas_assentos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MapaAssento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String descricao;

    @Column(nullable = false)
    private Integer quantidadeLinhas;

    @Column(nullable = false)
    private Integer quantidadeColunas;

    @Column(nullable = false)
    private Integer capacidadeTotal;

    @OneToMany(mappedBy = "mapaAssento", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConfiguracaoAssento> configuracoes;

    private LocalDateTime dataCriacao;

    @Column(nullable = false)
    private boolean ativo = true;
}
