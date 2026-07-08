package com.emissions.calculo_emissoes.domain.services;

import com.emissions.calculo_emissoes.domain.model.Trajeto;
import com.emissions.calculo_emissoes.domain.model.FatorEmissao;
import com.emissions.calculo_emissoes.domain.model.enums.ModoTransporte;
import com.emissions.calculo_emissoes.domain.model.valueobjects.Emissao;

public class ServicoCalculoEmissao {
    
    // ========== CONSUMOS MÉDIOS (Tabela 3 da tese) ==========
    private static final double CONSUMO_GASOLINA = 6.5;      // L/100km
    private static final double CONSUMO_GASOLEO = 5.5;      // L/100km
    private static final double CONSUMO_CNG = 4.3;          // kg/100km
    private static final double CONSUMO_GPL = 8.0;          // L/100km
    private static final double CONSUMO_ELETRICO = 21.0;    // kWh/100km
    private static final double CONSUMO_AUTOCARRO_DIESEL = 40.0; // L/100km
    private static final double CONSUMO_AUTOCARRO_ELETRICO = 150.0; // kWh/100km
    private static final double CONSUMO_TROTINETE = 35.0;   // Wh/km
    
    // ========== CONSUMOS PARA MOTOCICLOS (Tabela 3) ==========
    private static final double CONSUMO_MOTOCICLO_50 = 2.3;   // L/100km
    private static final double CONSUMO_MOTOCICLO_150 = 3.2;  // L/100km
    private static final double CONSUMO_MOTOCICLO_500 = 5.5;  // L/100km
    private static final double CONSUMO_MOTOCICLO_1000 = 7.8; // L/100km
    
    // ========== FATORES DE EMISSÃO (Tabela 3) ==========
    private static final double FATOR_GASOLINA = 2.31;       // kgCO2/L
    private static final double FATOR_GASOLEO = 2.63;        // kgCO2/L
    private static final double FATOR_CNG = 2.60;            // kgCO2/kg
    private static final double FATOR_GPL = 1.66;            // kgCO2/L
    private static final double FATOR_ELETRICIDADE = 0.242;  // kgCO2/kWh
    
    // ========== PARÂMETROS ADICIONAIS ==========
    private static final double EFICIENCIA_CARGA = 0.92;     // η (92%)
    private static final double OCUPACAO_AUTOCARRO = 20.0;   // passageiros
    
    // ========== PARÂMETROS PARA TROTINETE (Hollingsworth et al., 2019) ==========
    private static final double EMISSAO_FABRICO_TROTINETE = 0.02;    // kgCO2/km
    private static final double EMISSAO_LOGISTICA_TROTINETE = 0.015; // kgCO2/km
    
    public Emissao calcularEmissao(Trajeto trajeto, FatorEmissao fator, boolean isBaseline) {
        ModoTransporte modo = trajeto.getModoTransporte();
        double km = trajeto.getDistancia().emKm();
        
        System.out.println("=== CÁLCULO DE EMISSÃO ===");
        System.out.println("Modo: " + modo);
        System.out.println("Distância: " + km + " km");
        
        double emissao = 0;
        
        switch (modo) {
            // ==================== VEÍCULOS LIGEIROS ====================
            case LIGEIRO_GASOLINA:
                // Fórmula: E = d × (consumo/100) × fator
                emissao = km * (CONSUMO_GASOLINA / 100) * FATOR_GASOLINA;
                System.out.println("Tipo: Veículo ligeiro a gasolina");
                System.out.println("Consumo: " + CONSUMO_GASOLINA + " L/100km");
                System.out.println("Fator: " + FATOR_GASOLINA + " kgCO2/L");
                break;
                
            case LIGEIRO_GASOLEO:
                emissao = km * (CONSUMO_GASOLEO / 100) * FATOR_GASOLEO;
                System.out.println("Tipo: Veículo ligeiro a gasóleo");
                System.out.println("Consumo: " + CONSUMO_GASOLEO + " L/100km");
                System.out.println("Fator: " + FATOR_GASOLEO + " kgCO2/L");
                break;
                
            case LIGEIRO_CNG:
                emissao = km * (CONSUMO_CNG / 100) * FATOR_CNG;
                System.out.println("Tipo: Veículo ligeiro a CNG");
                System.out.println("Consumo: " + CONSUMO_CNG + " kg/100km");
                System.out.println("Fator: " + FATOR_CNG + " kgCO2/kg");
                break;
                
            case LIGEIRO_GPL:
                emissao = km * (CONSUMO_GPL / 100) * FATOR_GPL;
                System.out.println("Tipo: Veículo ligeiro a GPL");
                System.out.println("Consumo: " + CONSUMO_GPL + " L/100km");
                System.out.println("Fator: " + FATOR_GPL + " kgCO2/L");
                break;
                
            case LIGEIRO_ELETRICO:
                // Fórmula para veículo elétrico: considera eficiência de carga
                double energiaBateria = km * (CONSUMO_ELETRICO / 100);
                double energiaRede = energiaBateria / EFICIENCIA_CARGA;
                emissao = energiaRede * FATOR_ELETRICIDADE;
                System.out.println("Tipo: Veículo ligeiro elétrico");
                System.out.println("Consumo bateria: " + CONSUMO_ELETRICO + " kWh/100km");
                System.out.println("Energia bateria: " + energiaBateria + " kWh");
                System.out.println("Eficiência carga: " + EFICIENCIA_CARGA);
                System.out.println("Energia rede: " + energiaRede + " kWh");
                System.out.println("Fator: " + FATOR_ELETRICIDADE + " kgCO2/kWh");
                break;
                
            // ==================== AUTOCARROS ====================
            case AUTOCARRO_DIESEL:
                double emissaoTotalDiesel = km * (CONSUMO_AUTOCARRO_DIESEL / 100) * FATOR_GASOLEO;
                emissao = emissaoTotalDiesel / OCUPACAO_AUTOCARRO;
                System.out.println("Tipo: Autocarro urbano diesel");
                System.out.println("Consumo: " + CONSUMO_AUTOCARRO_DIESEL + " L/100km");
                System.out.println("Emissão total: " + emissaoTotalDiesel + " kgCO2e");
                System.out.println("Ocupação média: " + OCUPACAO_AUTOCARRO + " passageiros");
                System.out.println("Emissão por passageiro: " + emissao + " kgCO2e");
                break;
                
            case AUTOCARRO_ELETRICO:
                double energiaBateriaAutocarro = km * (CONSUMO_AUTOCARRO_ELETRICO / 100);
                double energiaRedeAutocarro = energiaBateriaAutocarro / EFICIENCIA_CARGA;
                double emissaoTotalEletrico = energiaRedeAutocarro * FATOR_ELETRICIDADE;
                emissao = emissaoTotalEletrico / OCUPACAO_AUTOCARRO;
                System.out.println("Tipo: Autocarro urbano elétrico");
                System.out.println("Consumo: " + CONSUMO_AUTOCARRO_ELETRICO + " kWh/100km");
                System.out.println("Emissão total: " + emissaoTotalEletrico + " kgCO2e");
                System.out.println("Emissão por passageiro: " + emissao + " kgCO2e");
                break;
                
            // ==================== MOTOCICLOS ====================
            case MOTOCICLO_50CC:
                emissao = km * (CONSUMO_MOTOCICLO_50 / 100) * FATOR_GASOLINA;
                System.out.println("Tipo: Motociclo 50cc");
                System.out.println("Consumo: " + CONSUMO_MOTOCICLO_50 + " L/100km");
                break;
                
            case MOTOCICLO_150CC:
                emissao = km * (CONSUMO_MOTOCICLO_150 / 100) * FATOR_GASOLINA;
                System.out.println("Tipo: Motociclo 150cc");
                System.out.println("Consumo: " + CONSUMO_MOTOCICLO_150 + " L/100km");
                break;
                
            case MOTOCICLO_500CC:
                emissao = km * (CONSUMO_MOTOCICLO_500 / 100) * FATOR_GASOLINA;
                System.out.println("Tipo: Motociclo 500cc");
                System.out.println("Consumo: " + CONSUMO_MOTOCICLO_500 + " L/100km");
                break;
                
            case MOTOCICLO_1000CC:
                emissao = km * (CONSUMO_MOTOCICLO_1000 / 100) * FATOR_GASOLINA;
                System.out.println("Tipo: Motociclo 1000cc");
                System.out.println("Consumo: " + CONSUMO_MOTOCICLO_1000 + " L/100km");
                break;
                
            // ==================== MICROMOBILIDADE ====================
            case TROTINETE:
                // E_total = E_fabrico + E_carregamento + E_logistica
                double emissaoFabrico = EMISSAO_FABRICO_TROTINETE * km;
                double emissaoCarregamento = (CONSUMO_TROTINETE / 1000) * km * FATOR_ELETRICIDADE;
                double emissaoLogistica = EMISSAO_LOGISTICA_TROTINETE * km;
                emissao = emissaoFabrico + emissaoCarregamento + emissaoLogistica;
                System.out.println("Tipo: Trotinete elétrica partilhada");
                System.out.println("Emissão fabrico: " + emissaoFabrico + " kgCO2e");
                System.out.println("Emissão carregamento: " + emissaoCarregamento + " kgCO2e");
                System.out.println("Emissão logística: " + emissaoLogistica + " kgCO2e");
                break;
                
            case BICICLETA:
                emissao = 0;
                System.out.println("Tipo: Bicicleta convencional");
                System.out.println("Emissão zero (apenas indiretas não contabilizadas)");
                break;
                
            default:
                emissao = 0;
                System.out.println("Modo não reconhecido: " + modo);
                break;
        }
        
        System.out.println("Emissão final: " + emissao + " kgCO2e");
        System.out.println("=== FIM DO CÁLCULO ===\n");
        
        return Emissao.emKgCO2e(emissao);
    }
}