package com.daniel.model;

import java.time.LocalDateTime;

import com.daniel.enums.TipoVehiculo;

public class Moto {
    public Moto (String placa, LocalDateTime horaIngreso, TipoVehiculo tipoVehiculo) {
        super(placa, modelo, horaIngreso, TipoVehiculo.MOTO);
    }
}
