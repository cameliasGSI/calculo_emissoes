package com.emissions.calculo_emissoes.infrastructure.persistence.repository;

import com.emissions.calculo_emissoes.infrastructure.persistence.entity.ResultadoCalculoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.UUID;

@Repository
public interface ResultadoCalculoJpaRepository extends JpaRepository<ResultadoCalculoEntity, UUID> {

    @Query("SELECT r FROM ResultadoCalculoEntity r WHERE r.idUser = :userId AND r.dataHoraCalculo >= :inicio AND r.dataHoraCalculo <= :fim")
    Page<ResultadoCalculoEntity> findByUserAndPeriod(@Param("userId") UUID userId,
                                                      @Param("inicio") LocalDateTime inicio,
                                                      @Param("fim") LocalDateTime fim,
                                                      Pageable pageable);
}