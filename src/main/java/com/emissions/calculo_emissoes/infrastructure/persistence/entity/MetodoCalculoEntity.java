package com.emissions.calculo_emissoes.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "metodo_calculo")
public class MetodoCalculoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 20)
    private String versao;

    @Column(length = 1000)
    private String descricao;

    @Column(name = "fonte_normativa", length = 255)
    private String fonteNormativa;

    private Boolean ativo = true;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // Construtor padrão
    public MetodoCalculoEntity() {}

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getVersao() { return versao; }
    public void setVersao(String versao) { this.versao = versao; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getFonteNormativa() { return fonteNormativa; }
    public void setFonteNormativa(String fonteNormativa) { this.fonteNormativa = fonteNormativa; }

    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
