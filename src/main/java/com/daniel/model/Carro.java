package com.daniel.model;

import java.time.LocalDateTime;

import com.daniel.enums.TipoVehiculo;

public class Carro extends Vehiculos {

    public Carro(String placa, String modelo, LocalDateTime horaIngreso) {
        super(placa, modelo, horaIngreso, TipoVehiculo.CAMIONETA);
    }

}