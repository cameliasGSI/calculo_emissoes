package com.emissions.calculo_emissoes.infrastructure.persistence.repository;

import com.emissions.calculo_emissoes.infrastructure.persistence.entity.PedidoCalculoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PedidoCalculoJpaRepository extends JpaRepository<PedidoCalculoEntity, UUID> {
}