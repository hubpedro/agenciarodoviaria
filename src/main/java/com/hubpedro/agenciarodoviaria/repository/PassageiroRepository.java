package com.hubpedro.agenciarodoviaria.repository;

import com.hubpedro.agenciarodoviaria.model.entity.Passageiro;
import com.hubpedro.agenciarodoviaria.model.entity.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PassageiroRepository extends JpaRepository<Passageiro, Long> {
    List<Passageiro> findByReserva(Reserva reserva);
    Optional<Passageiro> findByCpf(String cpf);
}
