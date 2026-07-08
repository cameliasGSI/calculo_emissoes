package com.emissions.calculo_emissoes.infrastructure.persistence.adapter;

import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioPedidoPort;
import com.emissions.calculo_emissoes.domain.model.PedidoCalculo;
import com.emissions.calculo_emissoes.infrastructure.persistence.entity.PedidoCalculoEntity;
import com.emissions.calculo_emissoes.infrastructure.persistence.repository.PedidoCalculoJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class RepositorioPedidoJpaAdapter implements RepositorioPedidoPort {

    private final PedidoCalculoJpaRepository repository;

    public RepositorioPedidoJpaAdapter(PedidoCalculoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public PedidoCalculo salvar(PedidoCalculo pedido) {
        PedidoCalculoEntity entity = toEntity(pedido);
        PedidoCalculoEntity saved = repository.save(entity);
        return toDomain(saved);
    }

    private PedidoCalculoEntity toEntity(PedidoCalculo domain) {
        PedidoCalculoEntity entity = new PedidoCalculoEntity();
        entity.setId(domain.getId());
        entity.setIdUser(domain.getIdUser());
        entity.setIdPlataforma(domain.getIdPlataforma());
        entity.setCorrelationId(domain.getCorrelationId());
        entity.setHashPayload(domain.getHashPayload());
        entity.setDataHoraPedido(domain.getDataHoraPedido());
        entity.setEstado(domain.getEstado().name());
        entity.setModoBaseline(domain.getModoBaseline().name());
        return entity;
    }

    private PedidoCalculo toDomain(PedidoCalculoEntity entity) {
        return new PedidoCalculo(
            entity.getId(),
            entity.getIdUser(),
            entity.getIdPlataforma(),
            entity.getCorrelationId(),
            entity.getHashPayload(),
            entity.getDataHoraPedido(),
            com.emissions.calculo_emissoes.domain.model.enums.ModoTransporte.valueOf(entity.getModoBaseline())
        );
    }
}