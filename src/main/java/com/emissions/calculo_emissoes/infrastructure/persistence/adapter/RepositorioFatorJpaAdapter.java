package com.emissions.calculo_emissoes.infrastructure.persistence.adapter;

import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioFatorPort;
import com.emissions.calculo_emissoes.domain.model.FatorEmissao;
import com.emissions.calculo_emissoes.domain.model.enums.ModoTransporte;
import com.emissions.calculo_emissoes.infrastructure.persistence.entity.FatorEmissaoEntity;
import com.emissions.calculo_emissoes.infrastructure.persistence.repository.FatorEmissaoJpaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class RepositorioFatorJpaAdapter implements RepositorioFatorPort {

    private final FatorEmissaoJpaRepository repository;

    public RepositorioFatorJpaAdapter(FatorEmissaoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<FatorEmissao> obterFator(ModoTransporte modo, String pais) {
        return repository.findFirstByModoTransporteAndPaisAndAtivoTrueOrderByAnoDesc(
                modo.name(), pais
        ).map(this::toDomain);
    }

    private FatorEmissao toDomain(FatorEmissaoEntity entity) {
        return new FatorEmissao(
            entity.getId(),
            ModoTransporte.valueOf(entity.getModoTransporte()),
            entity.getTipoCombustivel(),
            entity.getValor(),
            entity.getUnidade(),
            entity.getPais(),
            entity.getAno(),
            entity.getFonte(),
            entity.getAtivo()
        );
    }
}