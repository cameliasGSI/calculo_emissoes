package com.emissions.calculo_emissoes.application.services.dto;

public class MetodoRequest {
    private String nome;
    private String versao;
    private String descricao;
    private String fonteNormativa;
    
    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getVersao() { return versao; }
    public void setVersao(String versao) { this.versao = versao; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getFonteNormativa() { return fonteNormativa; }
    public void setFonteNormativa(String fonteNormativa) { this.fonteNormativa = fonteNormativa; }
}