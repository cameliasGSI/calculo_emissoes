package com.emissions.calculo_emissoes.infrastructure.persistence.adapter;

import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioResultadoPort;
import com.emissions.calculo_emissoes.domain.model.ResultadoCalculo;
import com.emissions.calculo_emissoes.domain.model.valueobjects.Distancia;
import com.emissions.calculo_emissoes.domain.model.valueobjects.Emissao;
import com.emissions.calculo_emissoes.infrastructure.persistence.entity.ResultadoCalculoEntity;
import com.emissions.calculo_emissoes.infrastructure.persistence.repository.ResultadoCalculoJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class RepositorioResultadoJpaAdapter implements RepositorioResultadoPort {

    private final ResultadoCalculoJpaRepository repository;

    public RepositorioResultadoJpaAdapter(ResultadoCalculoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public ResultadoCalculo salvar(ResultadoCalculo resultado) {
        ResultadoCalculoEntity entity = toEntity(resultado);
        ResultadoCalculoEntity saved = repository.save(entity);
        System.out.println(">>> [JPA] Resultado salvo no banco: " + saved.getId());
        return toDomain(saved);
    }

    @Override
    public Page<ResultadoCalculo> buscarPorUtilizadorEPeriodo(UUID userPublicId, 
                                                               LocalDateTime inicio, 
                                                               LocalDateTime fim, 
                                                               Pageable pageable) {
        System.out.println(">>> Buscando resultados para user: " + userPublicId);
        System.out.println(">>> Periodo: " + inicio + " até " + fim);
        
        Page<ResultadoCalculoEntity> page = repository.findByUserAndPeriod(userPublicId, inicio, fim, pageable);
        System.out.println(">>> Total de registos encontrados: " + page.getTotalElements());
        
        return page.map(this::toDomain);
    }

    private ResultadoCalculoEntity toEntity(ResultadoCalculo domain) {
        ResultadoCalculoEntity entity = new ResultadoCalculoEntity();
        entity.setId(domain.getId());
        entity.setIdPedido(domain.getIdPedido());
        entity.setIdMetodo(domain.getIdMetodo());
        
        // AGORA usa o userId do domínio (vem do request)
        entity.setIdUser(domain.getIdUser());  // ← ALTERADO (já não é hardcoded)
        
        entity.setIdPlataforma(UUID.fromString("11111111-1111-1111-1111-111111111111"));
        entity.setDistanciaTotal(domain.getDistanciaTotal().emKm());
        entity.setEmissaoBaseline(domain.getEmissaoBaseline().emKgCO2e());
        entity.setEmissaoEfetiva(domain.getEmissaoEfetiva().emKgCO2e());
        entity.setEmissaoEvitada(domain.getEmissaoEvitada().emKgCO2e());
        entity.setUnidade("kgCO2e");
        entity.setDataHoraCalculo(domain.getDataHoraCalculo());
        entity.setStatusToken(domain.getStatusToken() != null ? domain.getStatusToken().name() : "NAO_PROCESSADO");
        return entity;
    }

    private ResultadoCalculo toDomain(ResultadoCalculoEntity entity) {
        return new ResultadoCalculo(
            Emissao.emKgCO2e(entity.getEmissaoBaseline()),
            Emissao.emKgCO2e(entity.getEmissaoEfetiva()),
            Distancia.emKm(entity.getDistanciaTotal()),
            entity.getIdMetodo()
        );
    }
}