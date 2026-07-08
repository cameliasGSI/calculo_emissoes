-- Fatores de emissão para testes
INSERT INTO fator_emissao (modo_transporte, tipo_combustivel, valor, unidade, pais, ano, fonte, ativo, created_at) VALUES
('LIGEIRO_GASOLINA', 'GASOLINA', 2.31, 'kgCO2/L', 'PT', 2025, 'IPCC 2025', true, NOW()),
('LIGEIRO_GASOLEO', 'GASOLEO', 2.63, 'kgCO2/L', 'PT', 2025, 'IPCC 2025', true, NOW()),
('LIGEIRO_ELETRICO', 'ELETRICIDADE', 0.242, 'kgCO2/kWh', 'PT', 2025, 'EEA 2025', true, NOW()),
('AUTOCARRO_DIESEL', 'GASOLEO', 2.63, 'kgCO2/L', 'PT', 2025, 'IPCC 2025', true, NOW()),
('AUTOCARRO_ELETRICO', 'ELETRICIDADE', 0.242, 'kgCO2/kWh', 'PT', 2025, 'EEA 2025', true, NOW()),
('MOTOCICLO_50CC', 'GASOLINA', 2.31, 'kgCO2/L', 'PT', 2025, 'IPCC 2025', true, NOW()),
('TROTINETE', 'ELETRICIDADE', 0.242, 'kgCO2/kWh', 'PT', 2025, 'EEA 2025', true, NOW());