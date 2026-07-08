package com.emissions.calculo_emissoes.domain.model.valueobjects;

import java.util.Objects;

public class Distancia {
    private final double valor;
    private final String unidade;

    private Distancia(double valor, String unidade) {
        if (valor < 0) throw new IllegalArgumentException("Distância não pode ser negativa");
        this.valor = valor;
        this.unidade = unidade;
    }

    public static Distancia emKm(double km) {
        return new Distancia(km, "km");
    }

    public double emKm() {
        if ("km".equals(unidade)) return valor;
        if ("m".equals(unidade)) return valor / 1000;
        throw new IllegalStateException("Unidade desconhecida: " + unidade);
    }

    public Distancia somar(Distancia outra) {
        return new Distancia(this.emKm() + outra.emKm(), "km");
    }

    public Distancia multiplicar(double fator) {
        return new Distancia(this.emKm() * fator, "km");
    }

    public double getValor() { return valor; }
    public String getUnidade() { return unidade; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Distancia distancia = (Distancia) o;
        return Double.compare(distancia.valor, valor) == 0 &&
               Objects.equals(unidade, distancia.unidade);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor, unidade);
    }

    @Override
    public String toString() {
        return valor + " " + unidade;
    }
}