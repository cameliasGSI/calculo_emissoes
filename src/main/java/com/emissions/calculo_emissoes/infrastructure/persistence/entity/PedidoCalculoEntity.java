package com.emissions.calculo_emissoes.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "pedido_calculo")
public class PedidoCalculoEntity {

    @Id
    private UUID id;

    @Column(name = "id_user", nullable = false)
    private UUID idUser;

    @Column(name = "id_plataforma", nullable = false)
    private UUID idPlataforma;

    @Column(name = "correlation_id", nullable = false, unique = true, length = 100)
    private String correlationId;

    @Column(name = "hash_payload", nullable = false, length = 64)
    private String hashPayload;

    @Column(name = "data_hora_pedido", nullable = false)
    private LocalDateTime dataHoraPedido;

    @Column(name = "estado", nullable = false, length = 50)
    private String estado;

    @Column(name = "modo_baseline", length = 50)
    private String modoBaseline;

    // Construtor padrão
    public PedidoCalculoEntity() {}

    // Getters e Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getIdUser() { return idUser; }
    public void setIdUser(UUID idUser) { this.idUser = idUser; }

    public UUID getIdPlataforma() { return idPlataforma; }
    public void setIdPlataforma(UUID idPlataforma) { this.idPlataforma = idPlataforma; }

    public String getCorrelationId() { return correlationId; }
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }

    public String getHashPayload() { return hashPayload; }
    public void setHashPayload(String hashPayload) { this.hashPayload = hashPayload; }

    public LocalDateTime getDataHoraPedido() { return dataHoraPedido; }
    public void setDataHoraPedido(LocalDateTime dataHoraPedido) { this.dataHoraPedido = dataHoraPedido; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getModoBaseline() { return modoBaseline; }
    public void setModoBaseline(String modoBaseline) { this.modoBaseline = modoBaseline; }
}