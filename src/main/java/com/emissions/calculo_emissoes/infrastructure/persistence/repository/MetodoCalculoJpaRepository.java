package com.emissions.calculo_emissoes.infrastructure.persistence.repository;

import com.emissions.calculo_emissoes.infrastructure.persistence.entity.MetodoCalculoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface MetodoCalculoJpaRepository extends JpaRepository<MetodoCalculoEntity, Long> {
    
    Optional<MetodoCalculoEntity> findFirstByAtivoTrue();
}