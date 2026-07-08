package com.emissions.calculo_emissoes.application.ports.inbound;

import com.emissions.calculo_emissoes.application.services.dto.MetodoRequest;

public interface GerirMetodosUseCase {
    void adicionarMetodo(MetodoRequest request);
    void atualizarVersao(Long id, String novaVersao);
}