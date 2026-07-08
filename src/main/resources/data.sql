-- =====================================================
-- MÉTODOS DE CÁLCULO (da tese)
-- =====================================================
INSERT INTO metodo_calculo (nome, versao, descricao, fonte_normativa, ativo) 
SELECT 'Bottom-up', '1.0', 'Cálculo baseado em consumo específico do veículo', 'ISO 14083:2023', true
WHERE NOT EXISTS (SELECT 1 FROM metodo_calculo WHERE nome = 'Bottom-up');

INSERT INTO metodo_calculo (nome, versao, descricao, fonte_normativa, ativo) 
SELECT 'Top-down', '1.0', 'Cálculo baseado em emissões médias por quilómetro', 'IPCC 2006', true
WHERE NOT EXISTS (SELECT 1 FROM metodo_calculo WHERE nome = 'Top-down');

INSERT INTO metodo_calculo (nome, versao, descricao, fonte_normativa, ativo) 
SELECT 'Well-to-Wheel', '1.0', 'Cálculo que considera emissões a montante e a jusante', 'JRC 2020', true
WHERE NOT EXISTS (SELECT 1 FROM metodo_calculo WHERE nome = 'Well-to-Wheel');

-- =====================================================
-- FATORES DE EMISSÃO (baseados na Tabela 3 da tese)
-- =====================================================

-- Veículos ligeiros
INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) 
SELECT 'LIGEIRO_GASOLINA', 'GASOLINA', 2.31, 'kgCO2/L', 'PT', 2025, 'IPCC 2025', true, NOW()
WHERE NOT EXISTS (SELECT 1 FROM fator_emissao WHERE modo_transporte = 'LIGEIRO_GASOLINA');

INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) 
SELECT 'LIGEIRO_GASOLEO', 'GASOLEO', 2.63, 'kgCO2/L', 'PT', 2025, 'IPCC 2025', true, NOW()
WHERE NOT EXISTS (SELECT 1 FROM fator_emissao WHERE modo_transporte = 'LIGEIRO_GASOLEO');

INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) 
SELECT 'LIGEIRO_CNG', 'CNG', 2.60, 'kgCO2/kg', 'PT', 2025, 'IPCC 2025', true, NOW()
WHERE NOT EXISTS (SELECT 1 FROM fator_emissao WHERE modo_transporte = 'LIGEIRO_CNG');

INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) 
SELECT 'LIGEIRO_GPL', 'GPL', 1.66, 'kgCO2/L', 'PT', 2025, 'IPCC 2025', true, NOW()
WHERE NOT EXISTS (SELECT 1 FROM fator_emissao WHERE modo_transporte = 'LIGEIRO_GPL');

INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) 
SELECT 'LIGEIRO_ELETRICO', 'ELETRICIDADE', 0.242, 'kgCO2/kWh', 'PT', 2025, 'EEA 2025', true, NOW()
WHERE NOT EXISTS (SELECT 1 FROM fator_emissao WHERE modo_transporte = 'LIGEIRO_ELETRICO');

-- Autocarros
INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) 
SELECT 'AUTOCARRO_DIESEL', 'GASOLEO', 2.63, 'kgCO2/L', 'PT', 2025, 'EEA 2025', true, NOW()
WHERE NOT EXISTS (SELECT 1 FROM fator_emissao WHERE modo_transporte = 'AUTOCARRO_DIESEL');

INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) 
SELECT 'AUTOCARRO_ELETRICO', 'ELETRICIDADE', 0.242, 'kgCO2/kWh', 'PT', 2025, 'EEA 2025', true, NOW()
WHERE NOT EXISTS (SELECT 1 FROM fator_emissao WHERE modo_transporte = 'AUTOCARRO_ELETRICO');

-- Motociclos
INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) 
SELECT 'MOTOCICLO_50CC', 'GASOLINA', 2.31, 'kgCO2/L', 'PT', 2025, 'IPCC 2025', true, NOW()
WHERE NOT EXISTS (SELECT 1 FROM fator_emissao WHERE modo_transporte = 'MOTOCICLO_50CC');

INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) 
SELECT 'MOTOCICLO_150CC', 'GASOLINA', 2.31, 'kgCO2/L', 'PT', 2025, 'IPCC 2025', true, NOW()
WHERE NOT EXISTS (SELECT 1 FROM fator_emissao WHERE modo_transporte = 'MOTOCICLO_150CC');

INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) 
SELECT 'MOTOCICLO_500CC', 'GASOLINA', 2.31, 'kgCO2/L', 'PT', 2025, 'IPCC 2025', true, NOW()
WHERE NOT EXISTS (SELECT 1 FROM fator_emissao WHERE modo_transporte = 'MOTOCICLO_500CC');

INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) 
SELECT 'MOTOCICLO_1000CC', 'GASOLINA', 2.31, 'kgCO2/L', 'PT', 2025, 'IPCC 2025', true, NOW()
WHERE NOT EXISTS (SELECT 1 FROM fator_emissao WHERE modo_transporte = 'MOTOCICLO_1000CC');

-- Trotinete
INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) 
SELECT 'TROTINETE', 'ELETRICIDADE', 0.242, 'kgCO2/kWh', 'PT', 2025, 'EEA 2025', true, NOW()
WHERE NOT EXISTS (SELECT 1 FROM fator_emissao WHERE modo_transporte = 'TROTINETE');

-- Bicicleta
INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) 
SELECT 'BICICLETA', 'HUMANO', 0, 'kgCO2/km', 'PT', 2025, 'N/A', true, NOW()
WHERE NOT EXISTS (SELECT 1 FROM fator_emissao WHERE modo_transporte = 'BICICLETA');