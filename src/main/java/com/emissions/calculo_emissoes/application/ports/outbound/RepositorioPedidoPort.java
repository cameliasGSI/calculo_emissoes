package com.emissions.calculo_emissoes.application.ports.outbound;

import com.emissions.calculo_emissoes.domain.model.PedidoCalculo;

public interface RepositorioPedidoPort {
    PedidoCalculo salvar(PedidoCalculo pedido);
}