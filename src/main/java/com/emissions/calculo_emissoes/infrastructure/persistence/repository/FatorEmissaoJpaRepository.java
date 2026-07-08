package com.emissions.calculo_emissoes.infrastructure.persistence.repository;

import com.emissions.calculo_emissoes.infrastructure.persistence.entity.FatorEmissaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FatorEmissaoJpaRepository extends JpaRepository<FatorEmissaoEntity, Long> {

    Optional<FatorEmissaoEntity> findFirstByModoTransporteAndPaisAndAtivoTrueOrderByAnoDesc(
        String modoTransporte, String pais
    );
}