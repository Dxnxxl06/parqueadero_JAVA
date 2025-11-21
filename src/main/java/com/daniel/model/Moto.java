package com.daniel.model;

import java.time.LocalDateTime;

import com.daniel.enums.TipoVehiculo;

public class Moto extends Vehiculos {

    public Moto(String placa, String modelo, LocalDateTime horaIngreso) {
        super(placa, modelo, horaIngreso, TipoVehiculo.MOTO);
    }

}