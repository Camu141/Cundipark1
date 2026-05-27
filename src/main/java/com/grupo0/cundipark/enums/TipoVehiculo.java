package com.grupo0.cundipark.enums;

public enum TipoVehiculo {
    AUTO("Carro"),
    MOTO("Moto"),
    CAMION("Camión"),
    BICICLETA("Bicicleta"),
    OTRO("Otro (Maquinaria/etc)");

    private final String descripcion;

    TipoVehiculo(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}