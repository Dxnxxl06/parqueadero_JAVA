package com.daniel.service;

import com.daniel.model.Vehiculos;

import java.time.Duration;
import java.time.LocalDateTime;

public class GestorSalida {
    
    private IValidator vIValidator;

    public GestorSalida(IValidator vIValidator) {
        this.vIValidator = vIValidator;
        }


    public void procesarSalida(String placa) {

    }

    public boolean validarSalida(String placa) {
        return vIValidator.exitePlaca(placa);
    }

    public double calcularCosto(Vehiculos vehiculos) throws Exception {
        var hIngreso = vehiculos getHoraIngreso();
        var hSalida = LocalDateTime.now();
        
        if(hSalida.isBefore(hIngreso)) {
            System.out.println("Hay un problemita");
            throw new Exception("Error: La hora de salida es anterior a la de ingreso");
        }

        Duration duracion = Duration.between(hIngreso, hSalida);

        long minutos = duracion.toMinutes(); // Toda la duracion en minutos

        long horasACobrar = Math.ceil(minutos / 60.0);
        
        if(horasACobrar == 0) {
            horasACobrar = 0;
        }

        double totalAPagar = vehiculos.getTipoVehiculo().gettarifaPorTIempo() * horasACobrar;

        mostrarRecibo(vehiculos, duracion, vehiculos.getTipoVehiculo().gettarifaPorTIempo(), totalAPagar );

            return totalAPagar;
    }

    private void mostrarRecibo(Vehiculos vehiculos, Duration duracion, double tarifa, double total){
        System.out.println("---Resumen Salida---");
        System.out.println("Vehiculo" + vehiculos.getPlaca() + "(" + vehiculos.getTipoVehiculo() + ")");
        System.out.println("Tiempo total:" + formatDuration(duracion));\
        System.out.println("Horas Cobradas: " + horasACobrar);
        System.out.println("Tarifa por hora: " + tarifaHora);
        System.out.println("Total a pagar: " + totalAPagar );
        System.out.println("--------------------");
    }

    private String formatDuration(Duration duration){
        long hours = duration.toHours();
        long minutes =duration.toMinutesPart();
        

    }

}
