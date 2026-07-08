package com.emissions.calculo_emissoes.application.services;

import com.emissions.calculo_emissoes.application.ports.inbound.ConsultarMetodosUseCase;
import com.emissions.calculo_emissoes.infrastructure.persistence.entity.MetodoCalculoEntity;
import com.emissions.calculo_emissoes.infrastructure.persistence.repository.MetodoCalculoJpaRepository;
import java.util.*;

public class ConsultarMetodosService implements ConsultarMetodosUseCase {

    private final MetodoCalculoJpaRepository repository;

    public ConsultarMetodosService(MetodoCalculoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Map<String, Object>> listarMetodos() {
        List<MetodoCalculoEntity> entities = repository.findAll();
        List<Map<String, Object>> metodos = new ArrayList<>();
        
        for (MetodoCalculoEntity entity : entities) {
            Map<String, Object> metodo = new HashMap<>();
            metodo.put("id", entity.getId());
            metodo.put("nome", entity.getNome());
            metodo.put("versao", entity.getVersao());
            metodo.put("descricao", entity.getDescricao());
            metodo.put("fonteNormativa", entity.getFonteNormativa());
            metodo.put("ativo", entity.getAtivo());
            metodos.add(metodo);
        }
        
        return metodos;
    }

    @Override
    public List<Map<String, Object>> listarFatores() {
        // Podes implementar depois, ou deixar vazio por agora
        return new ArrayList<>();
    }
}