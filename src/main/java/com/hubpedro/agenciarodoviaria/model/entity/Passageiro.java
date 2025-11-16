package com.hubpedro.agenciarodoviaria.model.entity;

import com.hubpedro.agenciarodoviaria.model.enums.TipoPassageiro;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "passageiros")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Passageiro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "reserva_id", nullable = false)
    private Reserva reserva;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String cpf;

    private String rg;
    private LocalDate dataNascimento;
    private String telefone;
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoPassageiro tipo;

    @ManyToOne
    @JoinColumn(name = "assento_id")
    private AssentoReservado assentoReservado;
}
