package com.emissions.calculo_emissoes.infrastructure.web.controllers;

import com.emissions.calculo_emissoes.application.ports.inbound.ProcessarPedidoUseCase;
import com.emissions.calculo_emissoes.application.services.dto.PedidoCalculoRequest;
import com.emissions.calculo_emissoes.application.services.dto.PedidoCalculoResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calcular")
public class CalculoController {

    private final ProcessarPedidoUseCase processarPedidoUseCase;

    public CalculoController(ProcessarPedidoUseCase processarPedidoUseCase) {
        this.processarPedidoUseCase = processarPedidoUseCase;
    }

    @PostMapping
    public ResponseEntity<PedidoCalculoResponse> processar(@RequestBody PedidoCalculoRequest request) {
        PedidoCalculoResponse response = processarPedidoUseCase.processar(request, "teste");
        return ResponseEntity.ok(response);
    }
}