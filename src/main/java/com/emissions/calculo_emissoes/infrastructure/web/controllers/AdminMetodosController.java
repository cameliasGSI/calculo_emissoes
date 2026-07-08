package com.emissions.calculo_emissoes.infrastructure.web.controllers;

import com.emissions.calculo_emissoes.application.ports.inbound.GerirMetodosUseCase;
import com.emissions.calculo_emissoes.application.services.dto.MetodoRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/metodos")
public class AdminMetodosController {

    private final GerirMetodosUseCase gerirMetodosUseCase;

    public AdminMetodosController(GerirMetodosUseCase gerirMetodosUseCase) {
        this.gerirMetodosUseCase = gerirMetodosUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void adicionarMetodo(@RequestBody MetodoRequest request) {
        gerirMetodosUseCase.adicionarMetodo(request);
    }

    @PutMapping("/{id}/versao")
        public void atualizarVersao(@PathVariable Long id, @RequestParam String versao) {
            gerirMetodosUseCase.atualizarVersao(id, versao);
    }
}