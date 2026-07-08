package com.emissions.calculo_emissoes.application.ports.inbound;

import com.emissions.calculo_emissoes.application.services.dto.PedidoCalculoRequest;
import com.emissions.calculo_emissoes.application.services.dto.PedidoCalculoResponse;

public interface ProcessarPedidoUseCase {
    PedidoCalculoResponse processar(PedidoCalculoRequest request, String apiKey);
}