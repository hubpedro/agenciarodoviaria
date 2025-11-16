package com.hubpedro.agenciarodoviaria.repository;

import com.hubpedro.agenciarodoviaria.model.entity.AssentoReservado;
import com.hubpedro.agenciarodoviaria.model.entity.Viagem;
import com.hubpedro.agenciarodoviaria.model.enums.StatusAssento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AssentoReservadoRepository extends JpaRepository<AssentoReservado, Long> {
    List<AssentoReservado> findByViagem(Viagem viagem);
    List<AssentoReservado> findByStatus(StatusAssento status);
    Optional<AssentoReservado> findByViagemAndIdentificador(Viagem viagem, String identificador);
}
