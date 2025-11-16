package com.hubpedro.agenciarodoviaria.repository;

import com.hubpedro.agenciarodoviaria.model.entity.ConfiguracaoAssento;
import com.hubpedro.agenciarodoviaria.model.entity.MapaAssento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository para gerenciar operações de banco de dados da entidade ConfiguracaoAssento.
 * Configurações definem o layout do mapa (quais posições são assentos, corredores ou vazias).
 */
@Repository
public interface ConfiguracaoAssentoRepository extends JpaRepository<ConfiguracaoAssento, Long> {

    /**
     * Busca todas as configurações de assento de um mapa específico.
     * CORRIGIDO: Retorna List porque um mapa tem VÁRIAS configurações (uma para cada posição).
     * Exemplo: Um ônibus de 46 lugares terá 46+ configurações (assentos + corredores).
     * @param mapaAssento - Mapa de assento pai
     * @return Lista de configurações do mapa
     */
    List<ConfiguracaoAssento> findByMapaAssento(MapaAssento mapaAssento); // CORRIGIDO: era Optional

    /**
     * Busca uma configuração específica por mapa, linha e coluna.
     * Útil para localizar uma posição exata no layout.
     * @param mapaAssento - Mapa de assento
     * @param linha - Número da linha
     * @param coluna - Número da coluna
     * @return Lista de configurações (normalmente retorna 1 ou 0 elementos)
     */
    List<ConfiguracaoAssento> findByMapaAssentoAndLinhaAndColuna(MapaAssento mapaAssento, Integer linha, Integer coluna);
}
