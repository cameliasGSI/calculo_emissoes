package com.emissions.calculo_emissoes.domain.model;

import com.emissions.calculo_emissoes.domain.model.enums.EstadoPedido;
import com.emissions.calculo_emissoes.domain.model.enums.ModoTransporte;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PedidoCalculo {
    private final UUID id;
    private final UUID idUser;
    private final UUID idPlataforma;
    private final String correlationId;
    private final String hashPayload;
    private final LocalDateTime dataHoraPedido;
    private EstadoPedido estado;
    private ModoTransporte modoBaseline;
    private final List<Trajeto> trajetos;
    private final List<ResultadoCalculo> resultados;
    
    public PedidoCalculo(UUID id, UUID idUser, UUID idPlataforma, String correlationId,
                         String hashPayload, LocalDateTime dataHoraPedido,
                         ModoTransporte modoBaseline) {
        this.id = id;
        this.idUser = idUser;
        this.idPlataforma = idPlataforma;
        this.correlationId = correlationId;
        this.hashPayload = hashPayload;
        this.dataHoraPedido = dataHoraPedido;
        this.modoBaseline = modoBaseline;
        this.estado = EstadoPedido.RECEBIDO;
        this.trajetos = new ArrayList<>();
        this.resultados = new ArrayList<>();
    }
    
    public static PedidoCalculo criar(UUID idUser, UUID idPlataforma,
                                      String correlationId, String hashPayload,
                                      ModoTransporte modoBaseline) {
        return new PedidoCalculo(
            UUID.randomUUID(),
            idUser,
            idPlataforma,
            correlationId,
            hashPayload,
            LocalDateTime.now(),
            modoBaseline
        );
    }
    
    public void adicionarTrajeto(Trajeto trajeto) {
        this.trajetos.add(trajeto);
    }
    
    public boolean isValid() {
        return !trajetos.isEmpty();
    }
    
    public void processar() {
        if (isValid()) {
            this.estado = EstadoPedido.PROCESSADO;
        } else {
            this.estado = EstadoPedido.ERRO;
        }
    }
    
    public void adicionarResultado(ResultadoCalculo resultado) {
        this.resultados.add(resultado);
    }
    
    // Getters
    public UUID getId() { return id; }
    public UUID getIdUser() { return idUser; }
    public UUID getIdPlataforma() { return idPlataforma; }
    public String getCorrelationId() { return correlationId; }
    public String getHashPayload() { return hashPayload; }
    public LocalDateTime getDataHoraPedido() { return dataHoraPedido; }
    public EstadoPedido getEstado() { return estado; }
    public ModoTransporte getModoBaseline() { return modoBaseline; }
    public List<Trajeto> getTrajetos() { return trajetos; }
    public List<ResultadoCalculo> getResultados() { return resultados; }
}