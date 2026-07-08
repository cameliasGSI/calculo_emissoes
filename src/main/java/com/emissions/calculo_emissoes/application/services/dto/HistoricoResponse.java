package com.emissions.calculo_emissoes.application.services.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class HistoricoResponse {
    private int pagina;
    private int totalPaginas;
    private long totalRegistos;
    private List<ResultadoHistoricoDTO> resultados;

    public HistoricoResponse(int pagina, int totalPaginas, long totalRegistos, List<ResultadoHistoricoDTO> resultados) {
        this.pagina = pagina;
        this.totalPaginas = totalPaginas;
        this.totalRegistos = totalRegistos;
        this.resultados = resultados;
    }

    // Getters e Setters
    public int getPagina() { return pagina; }
    public void setPagina(int pagina) { this.pagina = pagina; }
    public int getTotalPaginas() { return totalPaginas; }
    public void setTotalPaginas(int totalPaginas) { this.totalPaginas = totalPaginas; }
    public long getTotalRegistos() { return totalRegistos; }
    public void setTotalRegistos(long totalRegistos) { this.totalRegistos = totalRegistos; }
    public List<ResultadoHistoricoDTO> getResultados() { return resultados; }
    public void setResultados(List<ResultadoHistoricoDTO> resultados) { this.resultados = resultados; }

    public static class ResultadoHistoricoDTO {
        private UUID idResultado;
        private LocalDateTime dataHora;
        private double emissaoEvitada;
        private String modoTransporte;
        private Double tokensAtribuidos;

        // Getters e Setters
        public UUID getIdResultado() { return idResultado; }
        public void setIdResultado(UUID idResultado) { this.idResultado = idResultado; }
        public LocalDateTime getDataHora() { return dataHora; }
        public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
        public double getEmissaoEvitada() { return emissaoEvitada; }
        public void setEmissaoEvitada(double emissaoEvitada) { this.emissaoEvitada = emissaoEvitada; }
        public String getModoTransporte() { return modoTransporte; }
        public void setModoTransporte(String modoTransporte) { this.modoTransporte = modoTransporte; }
        public Double getTokensAtribuidos() { return tokensAtribuidos; }
        public void setTokensAtribuidos(Double tokensAtribuidos) { this.tokensAtribuidos = tokensAtribuidos; }
    }
}