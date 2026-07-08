package com.emissions.calculo_emissoes.application.services;

import com.emissions.calculo_emissoes.application.ports.inbound.GerirMetodosUseCase;
import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioMetodoPort;
import com.emissions.calculo_emissoes.application.services.dto.MetodoRequest;
import com.emissions.calculo_emissoes.domain.model.MetodoCalculo;
import com.emissions.calculo_emissoes.shared.exceptions.ResourceNotFoundException;

public class GerirMetodosService implements GerirMetodosUseCase {

    private final RepositorioMetodoPort repositorioMetodoPort;

    public GerirMetodosService(RepositorioMetodoPort repositorioMetodoPort) {
        this.repositorioMetodoPort = repositorioMetodoPort;
    }

    @Override
    public void adicionarMetodo(MetodoRequest request) {
        MetodoCalculo metodo = new MetodoCalculo(
            null,
            request.getNome(),
            request.getVersao(),
            request.getDescricao(),
            request.getFonteNormativa(),
            true,
            null,
            null
        );
        repositorioMetodoPort.salvar(metodo);
    }

    @Override
    public void atualizarVersao(Long id, String novaVersao) {
        MetodoCalculo metodo = repositorioMetodoPort.buscarPorId(id)
            .orElseThrow(() -> new ResourceNotFoundException("Método não encontrado com id: " + id));
        
        // Criar um novo objeto com a versão atualizada
        MetodoCalculo metodoAtualizado = new MetodoCalculo(
            metodo.getId(),
            metodo.getNome(),
            novaVersao,
            metodo.getDescricao(),
            metodo.getFonteNormativa(),
            metodo.isAtivo(),
            null,
            null
        );
        
        repositorioMetodoPort.salvar(metodoAtualizado);
    }
}