package com.emissions.calculo_emissoes.application.services;

import com.emissions.calculo_emissoes.application.ports.inbound.ConsultarHistoricoUseCase;
import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioResultadoPort;
import com.emissions.calculo_emissoes.application.services.dto.HistoricoResponse;
import com.emissions.calculo_emissoes.domain.model.ResultadoCalculo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;
import java.util.stream.Collectors;

public class ConsultarHistoricoService implements ConsultarHistoricoUseCase {

    private final RepositorioResultadoPort resultadoPort;

    public ConsultarHistoricoService(RepositorioResultadoPort resultadoPort) {
        this.resultadoPort = resultadoPort;
    }

    @Override
    public HistoricoResponse consultar(UUID userPublicId, LocalDate inicio, LocalDate fim, int pagina, int tamanho) {
        // REMOVER FILTROS DE DATA PARA TESTE - usar valores que garantam incluir todos os registos
        LocalDateTime dataInicio = LocalDateTime.of(1900, 1, 1, 0, 0);
        LocalDateTime dataFim = LocalDateTime.of(2100, 12, 31, 23, 59, 59);
        
        System.out.println(">>> ConsultarHistoricoService - userPublicId: " + userPublicId);
        System.out.println(">>> dataInicio: " + dataInicio);
        System.out.println(">>> dataFim: " + dataFim);
        
        Pageable pageable = PageRequest.of(pagina, tamanho);
        Page<ResultadoCalculo> page = resultadoPort.buscarPorUtilizadorEPeriodo(userPublicId, dataInicio, dataFim, pageable);
        
        System.out.println(">>> Total de registos encontrados: " + page.getTotalElements());
        
        var resultados = page.getContent().stream()
                .map(r -> {
                    HistoricoResponse.ResultadoHistoricoDTO dto = new HistoricoResponse.ResultadoHistoricoDTO();
                    dto.setIdResultado(r.getId());
                    dto.setDataHora(r.getDataHoraCalculo());
                    dto.setEmissaoEvitada(r.getEmissaoEvitada().emKgCO2e());
                    dto.setModoTransporte("N/A");
                    dto.setTokensAtribuidos(null);
                    return dto;
                })
                .collect(Collectors.toList());
        
        return new HistoricoResponse(page.getNumber(), page.getTotalPages(), page.getTotalElements(), resultados);
    }
}