package com.emissions.calculo_emissoes.infrastructure.persistence.adapter;

import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioMetodoPort;
import com.emissions.calculo_emissoes.domain.model.MetodoCalculo;
import com.emissions.calculo_emissoes.infrastructure.persistence.entity.MetodoCalculoEntity;
import com.emissions.calculo_emissoes.infrastructure.persistence.repository.MetodoCalculoJpaRepository;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
public class RepositorioMetodoJpaAdapter implements RepositorioMetodoPort {

    private final MetodoCalculoJpaRepository repository;

    public RepositorioMetodoJpaAdapter(MetodoCalculoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public MetodoCalculo salvar(MetodoCalculo metodo) {
        MetodoCalculoEntity entity = toEntity(metodo);
        MetodoCalculoEntity saved = repository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<MetodoCalculo> buscarPorId(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<MetodoCalculo> buscarAtivo() {
        return repository.findFirstByAtivoTrue().map(this::toDomain);
    }

    private MetodoCalculoEntity toEntity(MetodoCalculo domain) {
        MetodoCalculoEntity entity = new MetodoCalculoEntity();
        if (domain.getId() != null) {
            entity.setId(domain.getId());
        }
        entity.setNome(domain.getNome());
        entity.setVersao(domain.getVersao());
        entity.setDescricao(domain.getDescricao());
        entity.setFonteNormativa(domain.getFonteNormativa());
        entity.setAtivo(domain.isAtivo());
        return entity;
    }

    private MetodoCalculo toDomain(MetodoCalculoEntity entity) {
        return new MetodoCalculo(
            entity.getId(),
            entity.getNome(),
            entity.getVersao(),
            entity.getDescricao(),
            entity.getFonteNormativa(),
            entity.getAtivo(),
            null,
            null
        );
    }
}