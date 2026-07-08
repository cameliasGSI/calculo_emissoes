package com.emissions.calculo_emissoes.application.ports.outbound;

import com.emissions.calculo_emissoes.domain.model.MetodoCalculo;
import java.util.Optional;

public interface RepositorioMetodoPort {
    MetodoCalculo salvar(MetodoCalculo metodo);
    Optional<MetodoCalculo> buscarPorId(Long id);  // ← NOVO MÉTODO
    Optional<MetodoCalculo> buscarAtivo();
}