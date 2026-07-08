package com.emissions.calculo_emissoes.domain.model;

import com.emissions.calculo_emissoes.domain.model.enums.ModoTransporte;
import com.emissions.calculo_emissoes.domain.model.valueobjects.Coordenadas;
import com.emissions.calculo_emissoes.domain.model.valueobjects.Distancia;

public class Trajeto {
    private final Long id;
    private final int ordem;
    private final String origem;
    private final String destino;
    private Distancia distancia;
    private String fonteDistancia;
    private final ModoTransporte modoTransporte;
    private final String pais;
    private Coordenadas coordenadasOrigem;
    private Coordenadas coordenadasDestino;
    
    public Trajeto(Long id, int ordem, String origem, String destino,
                   ModoTransporte modoTransporte, String pais) {
        this.id = id;
        this.ordem = ordem;
        this.origem = origem;
        this.destino = destino;
        this.modoTransporte = modoTransporte;
        this.pais = pais;
        this.fonteDistancia = "INFORMADA";
    }
    
    public void setDistancia(Distancia distancia) {
        this.distancia = distancia;
    }
    
    public void setCoordenadas(Coordenadas origem, Coordenadas destino) {
        this.coordenadasOrigem = origem;
        this.coordenadasDestino = destino;
    }
    
    public void setFonteDistancia(String fonte) {
        this.fonteDistancia = fonte;
    }
    
    public boolean temCoordenadas() {
        return coordenadasOrigem != null && coordenadasDestino != null;
    }
    
    // Getters
    public Long getId() { return id; }
    public int getOrdem() { return ordem; }
    public String getOrigem() { return origem; }
    public String getDestino() { return destino; }
    public Distancia getDistancia() { return distancia; }
    public String getFonteDistancia() { return fonteDistancia; }
    public ModoTransporte getModoTransporte() { return modoTransporte; }
    public String getPais() { return pais; }
    public Coordenadas getCoordenadasOrigem() { return coordenadasOrigem; }
    public Coordenadas getCoordenadasDestino() { return coordenadasDestino; }
}