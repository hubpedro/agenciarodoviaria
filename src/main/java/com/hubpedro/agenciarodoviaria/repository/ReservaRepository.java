package com.hubpedro.agenciarodoviaria.repository;

import com.hubpedro.agenciarodoviaria.model.entity.Reserva;
import com.hubpedro.agenciarodoviaria.model.entity.User;
import com.hubpedro.agenciarodoviaria.model.entity.Viagem;
import com.hubpedro.agenciarodoviaria.model.enums.StatusPagamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findByTitular(User titular);

    List<Reserva> findByViagem(Viagem viagem);

    List<Reserva> findByStatusPagamento(StatusPagamento statusPagamento);

}
