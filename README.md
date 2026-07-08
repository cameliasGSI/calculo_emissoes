# 🌍 Calculo Emissões API

API para cálculo de emissões de CO₂ com base em diferentes modos de transporte, distâncias e fatores de emissão. Desenvolvida com Spring Boot e seguindo os princípios da Arquitetura Hexagonal.

---

## 📋 Índice

- [Sobre o Projeto](#-sobre-o-projeto)
- [Arquitetura](#-arquitetura)
- [Tecnologias](#-tecnologias)
- [Pré-requisitos](#-pré-requisitos)
- [Instalação e Execução](#-instalação-e-execução)
- [Endpoints da API](#-endpoints-da-api)
- [Estrutura do Projeto](#-estrutura-do-projeto)
- [Variáveis de Ambiente](#-variáveis-de-ambiente)
- [Contribuição](#-contribuição)
- [Licença](#-licença)

---

## 📖 Sobre o Projeto

A **Calculo Emissões API** é uma aplicação que permite calcular as emissões de dióxido de carbono (CO₂) geradas por diferentes meios de transporte. A API suporta:

- ✅ Cálculo de emissões por modo de transporte (elétrico, combustão, etc.)
- ✅ Gestão de fatores de emissão por tipo de veículo
- ✅ Validação de dados de entrada (distâncias, coordenadas, etc.)
- ✅ Histórico de pedidos de cálculo
- ✅ Processamento de pedidos com estados (RECEBIDO, VALIDADO, PROCESSADO, ERRO, CANCELADO)

### Casos de Uso

1. **Processar Pedido de Cálculo**: Recebe um pedido com trajetos e modos de transporte, calcula as emissões e retorna o resultado.
2. **Validar Dados**: Valida coordenadas, distâncias e modos de transporte antes do processamento.
3. **Gestão de Fatores**: Mantém uma base de fatores de emissão para diferentes veículos e países.

---

## 🏗️ Arquitetura

O projeto segue uma **Arquitetura Hexagonal (Ports & Adapters)**, também conhecida como **Clean Architecture**, que separa claramente as camadas:



---

## 🛠️ Tecnologias

| Tecnologia | Versão | Descrição |
|------------|--------|-----------|
| **Java** | 17 | Linguagem de programação |
| **Spring Boot** | 4.0.3 | Framework principal |
| **Spring Web MVC** | 4.0.3 | API REST |
| **Spring Data JPA** | 4.0.3 | Persistência de dados |
| **Spring Security** | 4.0.3 | Autenticação e autorização |
| **Spring Validation** | 4.0.3 | Validação de dados |
| **Spring Boot Actuator** | 4.0.3 | Monitorização |
| **H2 Database** | - | Banco de dados em memória |
| **Lombok** | - | Redução de código boilerplate |
| **Maven** | - | Gestão de dependências |
| **JUnit 5** | 5.10.0 | Testes unitários |

---

## 📋 Pré-requisitos

Antes de começar, certifica-te que tens instalado:

- ✅ **JDK 17** ou superior
- ✅ **Maven 3.6** ou superior (ou usar o wrapper incluído)
- ✅ **Git** (para clonar o repositório)
- ✅ **Postman/Insomnia** (para testar os endpoints - opcional)

---

## 🚀 Instalação e Execução

### 1️⃣ Clonar o Repositório

```bash
git clone https://github.com/cameliasGSI/calculo_emissoes.git
cd calculo-emissoes