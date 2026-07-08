package com.emissions.calculo_emissoes.application.services.dto;

import java.util.List;
import java.util.UUID;

public class PedidoCalculoRequest {
    private UUID userId;
    private Long metodoId;
    private List<TrajetoRequest> trajetos;
    private String veiculoUtilizado;
    private String veiculoBaseline;

    // Getters e Setters
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public Long getMetodoId() { return metodoId; }
    public void setMetodoId(Long metodoId) { this.metodoId = metodoId; }

    public List<TrajetoRequest> getTrajetos() { return trajetos; }
    public void setTrajetos(List<TrajetoRequest> trajetos) { this.trajetos = trajetos; }

    public String getVeiculoUtilizado() { return veiculoUtilizado; }
    public void setVeiculoUtilizado(String veiculoUtilizado) { this.veiculoUtilizado = veiculoUtilizado; }

    public String getVeiculoBaseline() { return veiculoBaseline; }
    public void setVeiculoBaseline(String veiculoBaseline) { this.veiculoBaseline = veiculoBaseline; }

    // Classe interna TrajetoRequest
    public static class TrajetoRequest {
        private String origem;
        private String destino;
        private Double distancia;
        private String modoTransporte;
        private String pais;

        // Getters e Setters
        public String getOrigem() { return origem; }
        public void setOrigem(String origem) { this.origem = origem; }

        public String getDestino() { return destino; }
        public void setDestino(String destino) { this.destino = destino; }

        public Double getDistancia() { return distancia; }
        public void setDistancia(Double distancia) { this.distancia = distancia; }

        public String getModoTransporte() { return modoTransporte; }
        public void setModoTransporte(String modoTransporte) { this.modoTransporte = modoTransporte; }

        public String getPais() { return pais; }
        public void setPais(String pais) { this.pais = pais; }
    }
}