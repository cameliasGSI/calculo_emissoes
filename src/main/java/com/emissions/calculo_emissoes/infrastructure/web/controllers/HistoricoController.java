package com.emissions.calculo_emissoes.infrastructure.web.controllers;

import com.emissions.calculo_emissoes.application.ports.inbound.ConsultarHistoricoUseCase;
import com.emissions.calculo_emissoes.application.services.dto.HistoricoResponse;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/api/historico")
public class HistoricoController {

    private final ConsultarHistoricoUseCase consultarHistoricoUseCase;

    public HistoricoController(ConsultarHistoricoUseCase consultarHistoricoUseCase) {
        this.consultarHistoricoUseCase = consultarHistoricoUseCase;
    }

    @GetMapping
    public ResponseEntity<HistoricoResponse> consultarHistorico(
            @RequestParam UUID user,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "20") int tamanho) {

        HistoricoResponse response = consultarHistoricoUseCase.consultar(user, inicio, fim, pagina, tamanho);
        return ResponseEntity.ok(response);
    }
}