package com.emissions.calculo_emissoes.infrastructure.config;

import com.emissions.calculo_emissoes.application.ports.inbound.ConsultarHistoricoUseCase;
import com.emissions.calculo_emissoes.application.ports.inbound.ConsultarMetodosUseCase;
import com.emissions.calculo_emissoes.application.ports.inbound.GerirMetodosUseCase;
import com.emissions.calculo_emissoes.application.ports.inbound.ProcessarPedidoUseCase;
import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioFatorPort;
import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioMetodoPort;
import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioPedidoPort;
import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioResultadoPort;
import com.emissions.calculo_emissoes.application.services.ConsultarHistoricoService;
import com.emissions.calculo_emissoes.application.services.ConsultarMetodosService;
import com.emissions.calculo_emissoes.application.services.GerirMetodosService;
import com.emissions.calculo_emissoes.application.services.ProcessarPedidoService;
import com.emissions.calculo_emissoes.domain.services.ServicoCalculoEmissao;
import com.emissions.calculo_emissoes.domain.services.ServicoValidacao;
import com.emissions.calculo_emissoes.infrastructure.persistence.adapter.RepositorioResultadoJpaAdapter;
import com.emissions.calculo_emissoes.infrastructure.persistence.repository.MetodoCalculoJpaRepository;
import com.emissions.calculo_emissoes.infrastructure.persistence.repository.ResultadoCalculoJpaRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public ServicoValidacao servicoValidacao() {
        return new ServicoValidacao();
    }

    @Bean
    public ServicoCalculoEmissao servicoCalculoEmissao() {
        return new ServicoCalculoEmissao();
    }

    @Bean
    public ProcessarPedidoUseCase processarPedidoUseCase(
            ServicoValidacao servicoValidacao,
            ServicoCalculoEmissao servicoCalculoEmissao,
            RepositorioFatorPort repositorioFatorPort,
            RepositorioPedidoPort repositorioPedidoPort,
            RepositorioResultadoPort repositorioResultadoPort) {

        return new ProcessarPedidoService(
            servicoValidacao,
            servicoCalculoEmissao,
            repositorioFatorPort,
            repositorioPedidoPort,
            repositorioResultadoPort
        );
    }

    @Bean
    public ConsultarMetodosUseCase consultarMetodosUseCase(MetodoCalculoJpaRepository repository) {
        return new ConsultarMetodosService(repository);
    }

    @Bean
    public GerirMetodosUseCase gerirMetodosUseCase(RepositorioMetodoPort repositorioMetodoPort) {
        return new GerirMetodosService(repositorioMetodoPort);
    }

    @Bean
    public RepositorioResultadoPort repositorioResultadoPort(ResultadoCalculoJpaRepository repository) {
        return new RepositorioResultadoJpaAdapter(repository);
    }

    @Bean
    public ConsultarHistoricoUseCase consultarHistoricoUseCase(RepositorioResultadoPort repositorioResultadoPort) {
        return new ConsultarHistoricoService(repositorioResultadoPort);
    }
}