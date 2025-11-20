package com.daniel.model;

import java.time.LocalDateTime;

import com.daniel.enums.TipoVehiculo;

import com.daniel.model.Vehiculos;

public class Carro extends Vehiculos{
    public Carro (String placa, LocalDateTime horaIngreso, TipoVehiculo tipoVehiculo) {
        super(placa, modelo, horaIngreso, TipoVehiculo.CAMIONETA);
    }
}
