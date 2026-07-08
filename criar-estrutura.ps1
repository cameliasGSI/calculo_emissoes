# Vai para a pasta correta
cd src\main\java\com\emissions\calculo_emissoes

# Criar estrutura de pastas
mkdir domain\model\valueobjects, domain\model\enums, domain\services -Force
mkdir application\ports\inbound, application\ports\outbound, application\services\dto -Force
mkdir infrastructure\web\controllers, infrastructure\web\dto -Force
mkdir infrastructure\persistence\entity, infrastructure\persistence\repository, infrastructure\persistence\adapter -Force
mkdir infrastructure\clients\geocoding\dto, infrastructure\clients\token\dto, infrastructure\clients\emissionfactors\dto -Force
mkdir shared\exceptions, shared\utils -Force

Write-Host "Estrutura de pastas criada com sucesso!" -ForegroundColor Green