package com.emissions.calculo_emissoes.infrastructure.web.controllers;

import com.emissions.calculo_emissoes.application.ports.inbound.ConsultarMetodosUseCase;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

@RestController
@RequestMapping("/api/metodos")
public class MetodosController {

    private final ConsultarMetodosUseCase consultarMetodosUseCase;

    public MetodosController(ConsultarMetodosUseCase consultarMetodosUseCase) {
        this.consultarMetodosUseCase = consultarMetodosUseCase;
    }

    @GetMapping
    public Map<String, Object> listar() {
        Map<String, Object> response = new HashMap<>();
        response.put("metodos", consultarMetodosUseCase.listarMetodos());
        response.put("fatores", consultarMetodosUseCase.listarFatores());
        return response;
    }
}
