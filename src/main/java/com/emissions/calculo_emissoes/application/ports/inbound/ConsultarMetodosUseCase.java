package com.emissions.calculo_emissoes.application.ports.inbound;

import java.util.List;
import java.util.Map;

public interface ConsultarMetodosUseCase {
    List<Map<String, Object>> listarMetodos();
    List<Map<String, Object>> listarFatores();
}