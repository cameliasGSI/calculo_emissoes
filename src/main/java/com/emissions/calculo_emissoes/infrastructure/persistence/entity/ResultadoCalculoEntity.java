package com.emissions.calculo_emissoes.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "resultado_calculo")
public class ResultadoCalculoEntity {

    @Id
    private UUID id;

    @Column(name = "id_pedido", nullable = false)
    private UUID idPedido;

    @Column(name = "id_metodo")
    private Long idMetodo;

    @Column(name = "id_user", nullable = false)
    private UUID idUser;

    @Column(name = "id_plataforma", nullable = false)
    private UUID idPlataforma;

    @Column(name = "distancia_total", nullable = false)
    private Double distanciaTotal;

    @Column(name = "emissao_baseline", nullable = false)
    private Double emissaoBaseline;

    @Column(name = "emissao_efetiva", nullable = false)
    private Double emissaoEfetiva;

    @Column(name = "emissao_evitada", nullable = false)
    private Double emissaoEvitada;

    @Column(name = "unidade", length = 10)
    private String unidade = "kgCO2e";

    @Column(name = "data_hora_calculo", nullable = false)
    private LocalDateTime dataHoraCalculo;

    @Column(name = "status_token", length = 50)
    private String statusToken = "NAO_PROCESSADO";

    @Column(name = "transaction_id_token", length = 100)
    private String transactionIdToken;

    // Construtor padrão (obrigatório para JPA)
    public ResultadoCalculoEntity() {}

    // Getters e Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getIdPedido() { return idPedido; }
    public void setIdPedido(UUID idPedido) { this.idPedido = idPedido; }

    public Long getIdMetodo() { return idMetodo; }
    public void setIdMetodo(Long idMetodo) { this.idMetodo = idMetodo; }

    public UUID getIdUser() { return idUser; }
    public void setIdUser(UUID idUser) { this.idUser = idUser; }

    public UUID getIdPlataforma() { return idPlataforma; }
    public void setIdPlataforma(UUID idPlataforma) { this.idPlataforma = idPlataforma; }

    public Double getDistanciaTotal() { return distanciaTotal; }
    public void setDistanciaTotal(Double distanciaTotal) { this.distanciaTotal = distanciaTotal; }

    public Double getEmissaoBaseline() { return emissaoBaseline; }
    public void setEmissaoBaseline(Double emissaoBaseline) { this.emissaoBaseline = emissaoBaseline; }

    public Double getEmissaoEfetiva() { return emissaoEfetiva; }
    public void setEmissaoEfetiva(Double emissaoEfetiva) { this.emissaoEfetiva = emissaoEfetiva; }

    public Double getEmissaoEvitada() { return emissaoEvitada; }
    public void setEmissaoEvitada(Double emissaoEvitada) { this.emissaoEvitada = emissaoEvitada; }

    public String getUnidade() { return unidade; }
    public void setUnidade(String unidade) { this.unidade = unidade; }

    public LocalDateTime getDataHoraCalculo() { return dataHoraCalculo; }
    public void setDataHoraCalculo(LocalDateTime dataHoraCalculo) { this.dataHoraCalculo = dataHoraCalculo; }

    public String getStatusToken() { return statusToken; }
    public void setStatusToken(String statusToken) { this.statusToken = statusToken; }

    public String getTransactionIdToken() { return transactionIdToken; }
    public void setTransactionIdToken(String transactionIdToken) { this.transactionIdToken = transactionIdToken; }
}