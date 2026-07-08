# Vai para a pasta base
cd src\main\java\com\emissions\calculo_emissoes

# Criar Enums
@"
package com.emissions.calculoemissoes.domain.model.enums;

public enum ModoTransporte {
    LIGEIRO_GASOLINA,
    LIGEIRO_GASOLEO,
    LIGEIRO_ELETRICO,
    LIGEIRO_CNG,
    LIGEIRO_GPL,
    AUTOCARRO_DIESEL,
    AUTOCARRO_ELETRICO,
    MOTOCICLO_50CC,
    MOTOCICLO_150CC,
    MOTOCICLO_500CC,
    MOTOCICLO_1000CC,
    TROTINETE,
    BICICLETA;
    
    public boolean isEletrico() {
        return this == LIGEIRO_ELETRICO || this == AUTOCARRO_ELETRICO || this == TROTINETE;
    }
    
    public boolean isCombustao() {
        return this == LIGEIRO_GASOLINA || this == LIGEIRO_GASOLEO || 
               this == LIGEIRO_CNG || this == LIGEIRO_GPL ||
               this == AUTOCARRO_DIESEL ||
               this == MOTOCICLO_50CC || this == MOTOCICLO_150CC ||
               this == MOTOCICLO_500CC || this == MOTOCICLO_1000CC;
    }
}
"@ | Out-File -FilePath domain\model\enums\ModoTransporte.java -Encoding utf8

@"
package com.emissions.calculoemissoes.domain.model.enums;

public enum EstadoPedido {
    RECEBIDO,
    VALIDADO,
    PROCESSADO,
    ERRO,
    CANCELADO
}
"@ | Out-File -FilePath domain\model\enums\EstadoPedido.java -Encoding utf8

@"
package com.emissions.calculoemissoes.domain.model.enums;

public enum EstadoToken {
    NAO_PROCESSADO,
    PROCESSADO,
    ERRO,
    REJEITADO
}
"@ | Out-File -FilePath domain\model\enums\EstadoToken.java -Encoding utf8

# Criar Value Objects
@"
package com.emissions.calculoemissoes.domain.model.valueobjects;

import java.util.Objects;

public class Distancia {
    private final double valor;
    private final String unidade;
    
    private Distancia(double valor, String unidade) {
        if (valor < 0) {
            throw new IllegalArgumentException("Distância não pode ser negativa");
        }
        this.valor = valor;
        this.unidade = unidade;
    }
    
    public static Distancia emKm(double km) {
        return new Distancia(km, "km");
    }
    
    public double emKm() {
        if ("km".equals(unidade)) return valor;
        if ("m".equals(unidade)) return valor / 1000;
        throw new IllegalStateException("Unidade desconhecida: " + unidade);
    }
    
    public Distancia somar(Distancia outra) {
        return new Distancia(this.emKm() + outra.emKm(), "km");
    }
    
    public Distancia multiplicar(double fator) {
        return new Distancia(this.emKm() * fator, "km");
    }
    
    public double getValor() { return valor; }
    public String getUnidade() { return unidade; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Distancia distancia = (Distancia) o;
        return Double.compare(distancia.valor, valor) == 0 && 
               Objects.equals(unidade, distancia.unidade);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor, unidade);
    }
    
    @Override
    public String toString() {
        return valor + " " + unidade;
    }
}
"@ | Out-File -FilePath domain\model\valueobjects\Distancia.java -Encoding utf8

@"
package com.emissions.calculoemissoes.domain.model.valueobjects;

import java.util.Objects;

public class Emissao {
    private final double valor;
    private final String unidade;
    
    private Emissao(double valor, String unidade) {
        if (valor < 0) {
            throw new IllegalArgumentException("Emissão não pode ser negativa");
        }
        this.valor = valor;
        this.unidade = unidade;
    }
    
    public static Emissao emKgCO2e(double kg) {
        return new Emissao(kg, "kgCO2e");
    }
    
    public double emKgCO2e() {
        if ("kgCO2e".equals(unidade)) return valor;
        if ("gCO2e".equals(unidade)) return valor / 1000;
        throw new IllegalStateException("Unidade desconhecida: " + unidade);
    }
    
    public Emissao somar(Emissao outra) {
        return new Emissao(this.emKgCO2e() + outra.emKgCO2e(), "kgCO2e");
    }
    
    public Emissao subtrair(Emissao outra) {
        double resultado = this.emKgCO2e() - outra.emKgCO2e();
        return new Emissao(Math.max(0, resultado), "kgCO2e");
    }
    
    public boolean maiorQue(Emissao outra) {
        return this.emKgCO2e() > outra.emKgCO2e();
    }
    
    public double getValor() { return valor; }
    public String getUnidade() { return unidade; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Emissao emissao = (Emissao) o;
        return Double.compare(emissao.valor, valor) == 0 && 
               Objects.equals(unidade, emissao.unidade);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor, unidade);
    }
    
    @Override
    public String toString() {
        return valor + " " + unidade;
    }
}
"@ | Out-File -FilePath domain\model\valueobjects\Emissao.java -Encoding utf8

@"
package com.emissions.calculoemissoes.domain.model.valueobjects;

import java.util.Objects;

public class Coordenadas {
    private final double latitude;
    private final double longitude;
    
    public Coordenadas(double latitude, double longitude) {
        if (latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("Latitude inválida: " + latitude);
        }
        if (longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("Longitude inválida: " + longitude);
        }
        this.latitude = latitude;
        this.longitude = longitude;
    }
    
    public Distancia distanciaAte(Coordenadas outra) {
        double R = 6371;
        double lat1 = Math.toRadians(this.latitude);
        double lat2 = Math.toRadians(outra.latitude);
        double deltaLat = Math.toRadians(outra.latitude - this.latitude);
        double deltaLon = Math.toRadians(outra.longitude - this.longitude);
        
        double a = Math.sin(deltaLat/2) * Math.sin(deltaLat/2) +
                   Math.cos(lat1) * Math.cos(lat2) *
                   Math.sin(deltaLon/2) * Math.sin(deltaLon/2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        
        return Distancia.emKm(R * c);
    }
    
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coordenadas that = (Coordenadas) o;
        return Double.compare(that.latitude, latitude) == 0 && 
               Double.compare(that.longitude, longitude) == 0;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(latitude, longitude);
    }
    
    @Override
    public String toString() {
        return latitude + ", " + longitude;
    }
}
"@ | Out-File -FilePath domain\model\valueobjects\Coordenadas.java -Encoding utf8

Write-Host "Ficheiros criados com sucesso!" -ForegroundColor Green