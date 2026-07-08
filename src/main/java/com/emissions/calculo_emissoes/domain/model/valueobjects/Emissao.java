package com.emissions.calculo_emissoes.domain.model.valueobjects;

import java.util.Objects;

public class Emissao {
    private final double valor;
    private final String unidade;

    private Emissao(double valor, String unidade) {
        if (valor < 0) throw new IllegalArgumentException("Emissão não pode ser negativa");
        this.valor = valor;
        this.unidade = unidade;
    }

    public static Emissao emKgCO2e(double kg) {
        return new Emissao(kg, "kgCO2e");
    }

    public double emKgCO2e() {
        if ("kgCO2e".equals(unidade)) return valor;
        if ("gCO2e".equals(unidade)) return valor / 1000;
        throw new IllegalStateException("Unidade desconhecida: " + unidade);
    }

    public Emissao somar(Emissao outra) {
        return new Emissao(this.emKgCO2e() + outra.emKgCO2e(), "kgCO2e");
    }

    public Emissao subtrair(Emissao outra) {
        double resultado = this.emKgCO2e() - outra.emKgCO2e();
        return new Emissao(Math.max(0, resultado), "kgCO2e");
    }

    public boolean maiorQue(Emissao outra) {
        return this.emKgCO2e() > outra.emKgCO2e();
    }

    public double getValor() { return valor; }
    public String getUnidade() { return unidade; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Emissao emissao = (Emissao) o;
        return Double.compare(emissao.valor, valor) == 0 &&
               Objects.equals(unidade, emissao.unidade);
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