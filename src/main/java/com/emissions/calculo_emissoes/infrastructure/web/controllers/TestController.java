package com.emissions.calculo_emissoes.infrastructure.web.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/teste2")
public class TestController {

    @GetMapping
    public String teste() {
        return "Controller de teste funcionando!";
    }
}