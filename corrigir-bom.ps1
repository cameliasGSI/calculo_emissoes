# Vai para a pasta dos ficheiros com problema
cd src\main\java\com\emissions\calculo_emissoes\domain\model\enums

# Corrigir ficheiros
$ficheiros = @("EstadoPedido.java", "EstadoToken.java", "ModoTransporte.java")
foreach ($ficheiro in $ficheiros) {
    $conteudo = Get-Content $ficheiro -Raw
    # Remove BOM se existir
    if ($conteudo[0] -eq 0xFEFF) {
        $conteudo = $conteudo.Substring(1)
    }
    [System.IO.File]::WriteAllText($ficheiro, $conteudo)
}

cd ..\valueobjects

$ficheirosVO = @("Coordenadas.java", "Distancia.java", "Emissao.java")
foreach ($ficheiro in $ficheirosVO) {
    $conteudo = Get-Content $ficheiro -Raw
    if ($conteudo[0] -eq 0xFEFF) {
        $conteudo = $conteudo.Substring(1)
    }
    [System.IO.File]::WriteAllText($ficheiro, $conteudo)
}

Write-Host "Ficheiros corrigidos!" -ForegroundColor Green