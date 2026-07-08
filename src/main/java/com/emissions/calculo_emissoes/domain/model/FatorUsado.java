package com.emissions.calculo_emissoes.domain.model;

import java.util.UUID;

public class FatorUsado {
    private final UUID idResultado;
    private final Long idFator;
    private final String papel;
    private final double valorUsado;
    private final String unidadeUsada;
    
    public FatorUsado(UUID idResultado, Long idFator, String papel,
                      double valorUsado, String unidadeUsada) {
        this.idResultado = idResultado;
        this.idFator = idFator;
        this.papel = papel;
        this.valorUsado = valorUsado;
        this.unidadeUsada = unidadeUsada;
    }
    
    // Getters
    public UUID getIdResultado() { return idResultado; }
    public Long getIdFator() { return idFator; }
    public String getPapel() { return papel; }
    public double getValorUsado() { return valorUsado; }
    public String getUnidadeUsada() { return unidadeUsada; }
}