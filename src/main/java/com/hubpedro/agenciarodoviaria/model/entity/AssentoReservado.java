package com.hubpedro.agenciarodoviaria.model.entity;

import com.hubpedro.agenciarodoviaria.model.enums.StatusAssento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "assentos_reservados",
        uniqueConstraints = @UniqueConstraint(columnNames = {"viagem_id", "identificador"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssentoReservado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "viagem_id", nullable = false)
    private Viagem viagem;

    @ManyToOne
    @JoinColumn(name = "reserva_id")
    private Reserva reserva;

    @OneToOne
    @JoinColumn(name = "passageiro_id")
    private Passageiro passageiro;

    @Column(nullable = false)
    private String identificador;

    @Column(nullable = false)
    private Integer linha;

    @Column(nullable = false)
    private Integer coluna;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusAssento status;

    @Version
    private Long version;

    private LocalDateTime dataReserva;
}