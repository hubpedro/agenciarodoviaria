package com.hubpedro.agenciarodoviaria.repository;

import com.hubpedro.agenciarodoviaria.model.entity.Viagem;
import com.hubpedro.agenciarodoviaria.model.enums.StatusViagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository para gerenciar operações de banco de dados da entidade Viagem.
 */
@Repository
public interface ViagemRepository extends JpaRepository<Viagem, Long> {

    /**
     * Busca todas as viagens para um determinado destino.
     * CORRIGIDO: Retorna List porque podem existir várias viagens para o mesmo destino.
     * @param destino - Nome do destino
     * @return Lista de viagens para o destino informado
     */
    List<Viagem> findByDestino(String destino); // CORRIGIDO: era Optional e parâmetro "email"

    /**
     * Busca todas as viagens com uma data/hora de partida específica.
     * @param dataHoraPartida - Data e hora de partida
     * @return Lista de viagens com a data informada
     */
    List<Viagem> findByDataHoraPartida(LocalDateTime dataHoraPartida); // CORRIGIDO: era Optional

    /**
     * Busca todas as viagens por status (PROGRAMADA, EM_ANDAMENTO, etc).
     * @param status - Status da viagem
     * @return Lista de viagens com o status informado
     */
    List<Viagem> findByStatus(StatusViagem status); // CORRIGIDO: era Optional e parâmetro "statusViagem"

    /**
     * Busca viagens com partida entre duas datas.
     * Útil para consultas de viagens disponíveis em um período.
     * @param inicio - Data/hora inicial
     * @param fim - Data/hora final
     * @return Lista de viagens no período
     */
    List<Viagem> findByDataHoraPartidaBetween(LocalDateTime inicio, LocalDateTime fim);
}
