package com.emissions.calculo_emissoes.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "fator_emissao")
public class FatorEmissaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "modo_transporte", nullable = false, length = 50)
    private String modoTransporte;

    @Column(name = "tipo_combustivel", length = 50)
    private String tipoCombustivel;

    @Column(name = "valor", nullable = false)
    private Double valor;

    @Column(name = "unidade", nullable = false, length = 20)
    private String unidade;

    @Column(name = "pais", length = 10)
    private String pais;

    @Column(name = "ano")
    private Integer ano;

    @Column(name = "fonte", length = 255)
    private String fonte;

    @Column(name = "ativo")
    private Boolean ativo = true;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // Construtor padrão
    public FatorEmissaoEntity() {}

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getModoTransporte() { return modoTransporte; }
    public void setModoTransporte(String modoTransporte) { this.modoTransporte = modoTransporte; }

    public String getTipoCombustivel() { return tipoCombustivel; }
    public void setTipoCombustivel(String tipoCombustivel) { this.tipoCombustivel = tipoCombustivel; }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }

    public String getUnidade() { return unidade; }
    public void setUnidade(String unidade) { this.unidade = unidade; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }

    public String getFonte() { return fonte; }
    public void setFonte(String fonte) { this.fonte = fonte; }

    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}