package com.emissions.calculo_emissoes.domain.model;

import java.time.LocalDate;

public class MetodoCalculo {
    private final Long id;
    private final String nome;
    private final String versao;
    private final String descricao;
    private final String fonteNormativa;
    private final boolean ativo;
    private final LocalDate dataAtivacao;
    private final LocalDate dataDesativacao;
    
    public MetodoCalculo(Long id, String nome, String versao, String descricao,
                         String fonteNormativa, boolean ativo,
                         LocalDate dataAtivacao, LocalDate dataDesativacao) {
        this.id = id;
        this.nome = nome;
        this.versao = versao;
        this.descricao = descricao;
        this.fonteNormativa = fonteNormativa;
        this.ativo = ativo;
        this.dataAtivacao = dataAtivacao;
        this.dataDesativacao = dataDesativacao;
    }
    
    public String getVersaoCompleta() {
        return nome + " v" + versao;
    }
    
    // Getters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getVersao() { return versao; }
    public String getDescricao() { return descricao; }
    public String getFonteNormativa() { return fonteNormativa; }
    public boolean isAtivo() { return ativo; }
    public LocalDate getDataAtivacao() { return dataAtivacao; }
    public LocalDate getDataDesativacao() { return dataDesativacao; }
}
