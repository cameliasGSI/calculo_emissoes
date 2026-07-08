package com.emissions.calculo_emissoes.domain.model.enums;

public enum ModoTransporte {
    LIGEIRO_GASOLINA,
    LIGEIRO_GASOLEO,
    LIGEIRO_ELETRICO,
    LIGEIRO_CNG,
    LIGEIRO_GPL,
    AUTOCARRO_DIESEL,
    AUTOCARRO_ELETRICO,
    MOTOCICLO_50CC,
    MOTOCICLO_150CC,
    MOTOCICLO_500CC,
    MOTOCICLO_1000CC,
    TROTINETE,
    BICICLETA;

    public boolean isEletrico() {
        return this == LIGEIRO_ELETRICO || this == AUTOCARRO_ELETRICO || this == TROTINETE;
    }

    public boolean isCombustao() {
        return this == LIGEIRO_GASOLINA || this == LIGEIRO_GASOLEO ||
               this == LIGEIRO_CNG || this == LIGEIRO_GPL ||
               this == AUTOCARRO_DIESEL ||
               this == MOTOCICLO_50CC || this == MOTOCICLO_150CC ||
               this == MOTOCICLO_500CC || this == MOTOCICLO_1000CC;
    }
}