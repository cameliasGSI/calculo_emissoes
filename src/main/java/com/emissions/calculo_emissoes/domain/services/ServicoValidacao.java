package com.emissions.calculo_emissoes.domain.services;

import com.emissions.calculo_emissoes.domain.model.enums.ModoTransporte;
import com.emissions.calculo_emissoes.domain.model.valueobjects.Distancia;

public class ServicoValidacao {
    
    public void validarModoTransporte(String modo) {
        try {
            ModoTransporte.valueOf(modo);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Modo de transporte inválido: " + modo);
        }
    }
    
    public void validarDistancia(Distancia distancia) {
        if (distancia.emKm() <= 0) {
            throw new IllegalArgumentException("Distância deve ser positiva");
        }
    }
    
    public void validarPais(String pais) {
        if (pais == null || pais.length() != 2) {
            throw new IllegalArgumentException("País deve ser código ISO de 2 letras");
        }
    }
}
