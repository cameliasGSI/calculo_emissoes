package com.emissions.calculo_emissoes.domain.model;

import com.emissions.calculo_emissoes.domain.model.enums.EstadoToken;
import com.emissions.calculo_emissoes.domain.model.valueobjects.Distancia;
import com.emissions.calculo_emissoes.domain.model.valueobjects.Emissao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ResultadoCalculo {
    private final UUID id;
    private final Emissao emissaoBaseline;
    private final Emissao emissaoEfetiva;
    private final Emissao emissaoEvitada;
    private final Distancia distanciaTotal;
    private final LocalDateTime dataHoraCalculo;
    private EstadoToken statusToken;
    private String transactionIdToken;
    private final Long idMetodo;
    private final List<FatorUsado> fatoresUsados;
    
    // NOVOS CAMPOS
    private UUID idPedido;
    private UUID idUser;

    public ResultadoCalculo(Emissao baseline, Emissao efetiva, Distancia distanciaTotal, Long idMetodo) {
        this.id = UUID.randomUUID();
        this.emissaoBaseline = baseline;
        this.emissaoEfetiva = efetiva;
        this.emissaoEvitada = baseline.subtrair(efetiva);
        this.distanciaTotal = distanciaTotal;
        this.dataHoraCalculo = LocalDateTime.now();
        this.statusToken = EstadoToken.NAO_PROCESSADO;
        this.idMetodo = idMetodo;
        this.fatoresUsados = new ArrayList<>();
    }
    
    // NOVOS MÉTODOS
    public void associarPedido(UUID idPedido) {
        this.idPedido = idPedido;
    }
    
    public void associarUser(UUID idUser) {
        this.idUser = idUser;
    }
    
    public void adicionarFatorUsado(FatorEmissao fator, String papel) {
        this.fatoresUsados.add(new FatorUsado(this.id, fator.getId(), papel,
                                              fator.getValor(), fator.getUnidade()));
    }
    
    public void registarToken(String transactionId, double quantidade) {
        this.statusToken = EstadoToken.PROCESSADO;
        this.transactionIdToken = transactionId;
    }
    
    public boolean temEmissoesEvitadas() {
        return emissaoEvitada.emKgCO2e() > 0;
    }
    
    // Getters
    public UUID getId() { return id; }
    public Emissao getEmissaoBaseline() { return emissaoBaseline; }
    public Emissao getEmissaoEfetiva() { return emissaoEfetiva; }
    public Emissao getEmissaoEvitada() { return emissaoEvitada; }
    public Distancia getDistanciaTotal() { return distanciaTotal; }
    public LocalDateTime getDataHoraCalculo() { return dataHoraCalculo; }
    public EstadoToken getStatusToken() { return statusToken; }
    public String getTransactionIdToken() { return transactionIdToken; }
    public Long getIdMetodo() { return idMetodo; }
    public List<FatorUsado> getFatoresUsados() { return fatoresUsados; }
    
    // NOVOS GETTERS
    public UUID getIdPedido() { return idPedido; }
    public UUID getIdUser() { return idUser; }
}