package com.emissions.calculo_emissoes.application.ports.outbound;

import com.emissions.calculo_emissoes.domain.model.ResultadoCalculo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.UUID;

public interface RepositorioResultadoPort {
    ResultadoCalculo salvar(ResultadoCalculo resultado);
    Page<ResultadoCalculo> buscarPorUtilizadorEPeriodo(UUID userPublicId, LocalDateTime inicio, LocalDateTime fim, Pageable pageable);
}