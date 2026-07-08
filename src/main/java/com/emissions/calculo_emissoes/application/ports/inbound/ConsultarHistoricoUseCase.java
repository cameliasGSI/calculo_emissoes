package com.emissions.calculo_emissoes.application.ports.inbound;

import com.emissions.calculo_emissoes.application.services.dto.HistoricoResponse;
import java.time.LocalDate;
import java.util.UUID;

public interface ConsultarHistoricoUseCase {
    HistoricoResponse consultar(UUID userPublicId, LocalDate inicio, LocalDate fim, int pagina, int tamanho);
}