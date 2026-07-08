package com.emissions.calculo_emissoes.domain.model.valueobjects;

import java.util.Objects;

public class Coordenadas {
    private final double latitude;
    private final double longitude;

    public Coordenadas(double latitude, double longitude) {
        if (latitude < -90 || latitude > 90) throw new IllegalArgumentException("Latitude inválida");
        if (longitude < -180 || longitude > 180) throw new IllegalArgumentException("Longitude inválida");
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public Distancia distanciaAte(Coordenadas outra) {
        double R = 6371;
        double lat1 = Math.toRadians(this.latitude);
        double lat2 = Math.toRadians(outra.latitude);
        double dLat = Math.toRadians(outra.latitude - this.latitude);
        double dLon = Math.toRadians(outra.longitude - this.longitude);

        double a = Math.sin(dLat/2) * Math.sin(dLat/2) +
                   Math.cos(lat1) * Math.cos(lat2) *
                   Math.sin(dLon/2) * Math.sin(dLon/2);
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
