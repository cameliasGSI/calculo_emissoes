package com.emissions.calculo_emissoes.application.ports.outbound;

import com.emissions.calculo_emissoes.domain.model.FatorEmissao;
import com.emissions.calculo_emissoes.domain.model.enums.ModoTransporte;

import java.util.Optional;

public interface RepositorioFatorPort {
    Optional<FatorEmissao> obterFator(ModoTransporte modo, String pais);
}