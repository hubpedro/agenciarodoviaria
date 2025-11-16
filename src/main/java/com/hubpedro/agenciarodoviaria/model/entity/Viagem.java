package com.hubpedro.agenciarodoviaria.model.entity;

import com.hubpedro.agenciarodoviaria.model.enums.StatusViagem;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "viagens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Viagem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String origem;

    @Column(nullable = false)
    private String destino;

    @Column(nullable = false)
    private LocalDateTime dataHoraPartida;

    @Column(nullable = false)
    private LocalDateTime dataHoraChegada;

    @Column(nullable = false)
    private BigDecimal valorUnitario;

    @ManyToOne
    @JoinColumn(name = "mapa_assento_id", nullable = false)
    private MapaAssento mapaAssento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusViagem status;

    @OneToMany(mappedBy = "viagem")
    private List<Reserva> reservas;
}
