package com.daniel.enums;

public enum TipoVehiculo {
    MONOPATIN(500,40000),
    BICICLETA(2500, 90000),
    MOTO(3500, 125000),
    TRICIMOTO(4500,250000),
    CUATRIMOTO(4500,250000),
    CARRO(4500, 250000),
    CAMIONETA(4500,250000);

    private final double tarifaPorTiempo;
    private final double tarifaPorMensualidad;
    
    private TipoVehiculo(double tarifaPorTiempo, double tarifaPorMensualidad){
        this.tarifaPorTiempo = tarifaPorTiempo;
        this.tarifaPorMensualidad = tarifaPorMensualidad;
    }

    public double gettarifaPorTIempo(){
        return tarifaPorTiempo;
    }

    public double getTarifaPorMensualidad(){
        return tarifaPorMensualidad;
    }
}
