package com.emissions.calculo_emissoes.application.services.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class PedidoCalculoResponse {
    private UUID idResultado;
    private double emissaoEfetiva;
    private double emissaoBaseline;
    private double emissaoEvitada;
    private String unidade;
    private String metodo;
    private LocalDateTime timestamp;
    private Double tokens;
    
    // Construtor, Getters e Setters
    public PedidoCalculoResponse(UUID idResultado, double emissaoEfetiva, double emissaoBaseline,
                                  double emissaoEvitada, String unidade, String metodo,
                                  LocalDateTime timestamp, Double tokens) {
        this.idResultado = idResultado;
        this.emissaoEfetiva = emissaoEfetiva;
        this.emissaoBaseline = emissaoBaseline;
        this.emissaoEvitada = emissaoEvitada;
        this.unidade = unidade;
        this.metodo = metodo;
        this.timestamp = timestamp;
        this.tokens = tokens;
    }
    
    // Getters
    public UUID getIdResultado() { return idResultado; }
    public double getEmissaoEfetiva() { return emissaoEfetiva; }
    public double getEmissaoBaseline() { return emissaoBaseline; }
    public double getEmissaoEvitada() { return emissaoEvitada; }
    public String getUnidade() { return unidade; }
    public String getMetodo() { return metodo; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public Double getTokens() { return tokens; }
}