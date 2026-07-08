package com.emissions.calculo_emissoes.application.services;

import com.emissions.calculo_emissoes.application.ports.inbound.ProcessarPedidoUseCase;
import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioFatorPort;
import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioPedidoPort;
import com.emissions.calculo_emissoes.application.ports.outbound.RepositorioResultadoPort;
import com.emissions.calculo_emissoes.application.services.dto.PedidoCalculoRequest;
import com.emissions.calculo_emissoes.application.services.dto.PedidoCalculoResponse;
import com.emissions.calculo_emissoes.domain.model.*;
import com.emissions.calculo_emissoes.domain.model.enums.ModoTransporte;
import com.emissions.calculo_emissoes.domain.model.valueobjects.Distancia;
import com.emissions.calculo_emissoes.domain.model.valueobjects.Emissao;
import com.emissions.calculo_emissoes.domain.services.ServicoCalculoEmissao;
import com.emissions.calculo_emissoes.domain.services.ServicoValidacao;

import java.time.LocalDateTime;
import java.util.UUID;

public class ProcessarPedidoService implements ProcessarPedidoUseCase {

    private final ServicoValidacao validador;
    private final ServicoCalculoEmissao calculoEmissao;
    private final RepositorioFatorPort fatorPort;
    private final RepositorioPedidoPort pedidoPort;
    private final RepositorioResultadoPort resultadoPort;

    public ProcessarPedidoService(ServicoValidacao validador,
                                  ServicoCalculoEmissao calculoEmissao,
                                  RepositorioFatorPort fatorPort,
                                  RepositorioPedidoPort pedidoPort,
                                  RepositorioResultadoPort resultadoPort) {
        this.validador = validador;
        this.calculoEmissao = calculoEmissao;
        this.fatorPort = fatorPort;
        this.pedidoPort = pedidoPort;
        this.resultadoPort = resultadoPort;
    }

    @Override
    public PedidoCalculoResponse processar(PedidoCalculoRequest request, String apiKey) {
        
        System.out.println("=== PEDIDO RECEBIDO ===");
        System.out.println("veiculoUtilizado: " + request.getVeiculoUtilizado());
        System.out.println("veiculoBaseline: " + request.getVeiculoBaseline());
        
        // Validações básicas
        for (var trajetoReq : request.getTrajetos()) {
            validador.validarModoTransporte(trajetoReq.getModoTransporte());
            if (trajetoReq.getPais() != null) {
                validador.validarPais(trajetoReq.getPais());
            }
        }

        // Criar pedido
        String correlationId = UUID.randomUUID().toString();
        String hashPayload = "hash-" + request.hashCode();
        ModoTransporte modoBaseline = ModoTransporte.valueOf(request.getVeiculoBaseline());
        System.out.println("MODO BASELINE: " + modoBaseline);
        
        UUID idPlataforma = UUID.fromString("11111111-1111-1111-1111-111111111111");

        PedidoCalculo pedido = PedidoCalculo.criar(
            request.getUserId(),
            idPlataforma,
            correlationId,
            hashPayload,
            modoBaseline
        );

        // Processar trajetos
        double distanciaTotal = 0;
        double emissaoEfetivaTotal = 0;
        double emissaoBaselineTotal = 0;

        for (var trajetoReq : request.getTrajetos()) {
            ModoTransporte modo = ModoTransporte.valueOf(trajetoReq.getModoTransporte());
            
            // Trajeto para o veículo efetivo
            Trajeto trajeto = new Trajeto(null, 0, trajetoReq.getOrigem(), trajetoReq.getDestino(),
                                          modo, trajetoReq.getPais());

            Distancia distancia = Distancia.emKm(trajetoReq.getDistancia());
            trajeto.setDistancia(distancia);
            distanciaTotal += distancia.emKm();

            // Trajeto para o veículo baseline
            Trajeto trajetoBaseline = new Trajeto(null, 0, trajetoReq.getOrigem(), trajetoReq.getDestino(),
                                                  modoBaseline, trajetoReq.getPais());
            trajetoBaseline.setDistancia(distancia);

            System.out.println("=== BUSCANDO FATORES ===");
            System.out.println("Buscando fator para modo EFETIVO: " + modo);
            System.out.println("Buscando fator para modo BASELINE: " + modoBaseline);
            
            // Obter fatores
            var fatorEfetivo = fatorPort.obterFator(modo, trajetoReq.getPais())
                .orElseThrow(() -> new RuntimeException("Fator não encontrado para " + modo));
            var fatorBaseline = fatorPort.obterFator(modoBaseline, trajetoReq.getPais())
                .orElseThrow(() -> new RuntimeException("Fator baseline não encontrado para " + modoBaseline));

            System.out.println("Fator EFETIVO: " + fatorEfetivo.getValor() + " " + fatorEfetivo.getUnidade());
            System.out.println("Fator BASELINE: " + fatorBaseline.getValor() + " " + fatorBaseline.getUnidade());

            // Calcular emissões
            Emissao emissaoEfetiva = calculoEmissao.calcularEmissao(trajeto, fatorEfetivo, false);
            Emissao emissaoBaseline = calculoEmissao.calcularEmissao(trajetoBaseline, fatorBaseline, true);

            System.out.println("Emissão efetiva: " + emissaoEfetiva.emKgCO2e() + " kgCO2e");
            System.out.println("Emissão baseline: " + emissaoBaseline.emKgCO2e() + " kgCO2e");

            emissaoEfetivaTotal += emissaoEfetiva.emKgCO2e();
            emissaoBaselineTotal += emissaoBaseline.emKgCO2e();

            pedido.adicionarTrajeto(trajeto);
        }

        double emissaoEvitadaTotal = Math.max(0, emissaoBaselineTotal - emissaoEfetivaTotal);

        // Salvar pedido PRIMEIRO para obter o ID
        PedidoCalculo pedidoSalvo = pedidoPort.salvar(pedido);
        
        // Criar resultado
        ResultadoCalculo resultado = new ResultadoCalculo(
            Emissao.emKgCO2e(emissaoBaselineTotal),
            Emissao.emKgCO2e(emissaoEfetivaTotal),
            Distancia.emKm(distanciaTotal),
            1L
        );
        
        // Associar o ID do pedido e o ID do user ao resultado
        resultado.associarPedido(pedidoSalvo.getId());
        resultado.associarUser(request.getUserId());  // ← NOVO

        pedido.adicionarResultado(resultado);
        pedido.processar();

        // Persistir resultado (agora com idPedido e idUser preenchidos)
        resultadoPort.salvar(resultado);

        System.out.println("=== RESULTADO FINAL ===");
        System.out.println("Emissão efetiva total: " + emissaoEfetivaTotal);
        System.out.println("Emissão baseline total: " + emissaoBaselineTotal);
        System.out.println("Emissão evitada: " + emissaoEvitadaTotal);
        
        return new PedidoCalculoResponse(
            resultado.getId(),
            resultado.getEmissaoEfetiva().emKgCO2e(),
            resultado.getEmissaoBaseline().emKgCO2e(),
            resultado.getEmissaoEvitada().emKgCO2e(),
            "kgCO2e",
            "Bottom-up v1.0",
            resultado.getDataHoraCalculo(),
            null
        );
    }
}