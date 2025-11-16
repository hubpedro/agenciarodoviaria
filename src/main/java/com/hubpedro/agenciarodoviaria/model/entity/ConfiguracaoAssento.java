package com.hubpedro.agenciarodoviaria.model.entity;

import com.hubpedro.agenciarodoviaria.model.enums.TipoPosicao;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "configuracoes_assentos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ConfiguracaoAssento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "mapa_assento_id", nullable = false)
    private MapaAssento mapaAssento;

    @Column(nullable = false)
    private Integer linha;

    @Column(nullable = false)
    private Integer coluna;

    @Column(nullable = false)
    private String identificador;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoPosicao tipo;

    @Column(nullable = false)
    private boolean disponivel = true;
}