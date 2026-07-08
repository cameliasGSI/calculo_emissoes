package com.emissions.calculo_emissoes.domain.model;
import com.emissions.calculo_emissoes.domain.model.enums.ModoTransporte;

public class FatorEmissao {
    private final Long id;
    private final ModoTransporte modoTransporte;
    private final String tipoCombustivel;
    private final double valor;
    private final String unidade;
    private final String pais;
    private final int ano;
    private final String fonte;
    private final boolean ativo;
    
    public FatorEmissao(Long id, ModoTransporte modoTransporte, String tipoCombustivel,
                        double valor, String unidade, String pais, int ano,
                        String fonte, boolean ativo) {
        this.id = id;
        this.modoTransporte = modoTransporte;
        this.tipoCombustivel = tipoCombustivel;
        this.valor = valor;
        this.unidade = unidade;
        this.pais = pais;
        this.ano = ano;
        this.fonte = fonte;
        this.ativo = ativo;
    }
    
    public double getValorEmKgCO2ePorKm() {
        if ("kgCO2/L".equals(unidade)) {
            return valor / 100; // Simplificação: 1km consome 0.01L
        }
        if ("kgCO2/kWh".equals(unidade)) {
            return valor * 0.21; // Simplificação: 0.21 kWh/km
        }
        return valor;
    }
    
    // Getters
    public Long getId() { return id; }
    public ModoTransporte getModoTransporte() { return modoTransporte; }
    public String getTipoCombustivel() { return tipoCombustivel; }
    public double getValor() { return valor; }
    public String getUnidade() { return unidade; }
    public String getPais() { return pais; }
    public int getAno() { return ano; }
    public String getFonte() { return fonte; }
    public boolean isAtivo() { return ativo; }
}