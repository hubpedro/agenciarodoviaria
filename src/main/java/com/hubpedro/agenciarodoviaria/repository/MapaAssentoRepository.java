package com.hubpedro.agenciarodoviaria.repository;

import com.hubpedro.agenciarodoviaria.model.entity.AssentoReservado;
import com.hubpedro.agenciarodoviaria.model.entity.MapaAssento;
import com.hubpedro.agenciarodoviaria.model.entity.Viagem;
import com.hubpedro.agenciarodoviaria.model.enums.StatusAssento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository para gerenciar operações de banco de dados da entidade MapaAssento.
 * Mapas de assento são templates reutilizáveis (ex: "46 lugares 2x2").
 */
@Repository
public interface MapaAssentoRepository extends JpaRepository<MapaAssento, Long> {

    /**
     * Busca todos os mapas de assento ativos ou inativos.
     * CORRIGIDO: Retorna List porque podem existir vários mapas com o mesmo status.
     * @param ativo - true para mapas ativos, false para inativos
     * @return Lista de mapas de assento
     */
    List<MapaAssento> findByAtivo(boolean ativo); // CORRIGIDO: era Optional

    /**
     * Busca um mapa de assento pelo nome.
     * Exemplo: "46 lugares 2x2", "40 lugares leito"
     * @param nome - Nome do mapa de assento
     * @return Optional contendo o mapa se encontrado
     */
    Optional<MapaAssento> findByNome(String nome);


    @Query("SELECT ar from AssentoReservado ar where ar.viagem = :viagem AND ar.status = :status")
    List<AssentoReservado> findAssentosDisponiveis(@Param("viagem") Viagem viagem, @Param("status") StatusAssento status);
}
