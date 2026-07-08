package com.emissions.calculo_emissoes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.emissions.calculo_emissoes")
public class CalculoEmissoesApplication {

    public static void main(String[] args) {
        SpringApplication.run(CalculoEmissoesApplication.class, args);
    }
}