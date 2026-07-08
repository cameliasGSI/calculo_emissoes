package com.emissions.calculo_emissoes.application.services;

import com.emissions.calculo_emissoes.domain.model.MetodoCalculo;
import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioMetodoPort;

public class ServicoSelecaoMetodo {
    
    private final RepositorioMetodoPort repositorioMetodoPort;
    
    public ServicoSelecaoMetodo(RepositorioMetodoPort repositorioMetodoPort) {
        this.repositorioMetodoPort = repositorioMetodoPort;
    }
    
    public MetodoCalculo getMetodoParaCalculo(Long metodoId) {
        if (metodoId != null) {
            return repositorioMetodoPort.buscarPorId(metodoId)
                .orElseThrow(() -> new RuntimeException("Método não encontrado: " + metodoId));
        }
        
        // Se não especificado, buscar o primeiro método ativo
        return repositorioMetodoPort.buscarAtivo()
            .orElseThrow(() -> new RuntimeException("Nenhum método ativo encontrado"));
    }
}