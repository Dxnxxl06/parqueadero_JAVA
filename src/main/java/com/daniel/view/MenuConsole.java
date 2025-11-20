package com.daniel.view;
import java.time.LocalDateTime;
import java.util.Scanner;

import com.daniel.service.GestorIngreso;
import com.daniel.model.Carro;
import com.daniel.model.Vehiculos;
import com.daniel.repository.ParqueaderoDatos;

public class MenuConsole {
    Scanner scan;
    GestorIngreso gIngreso;
    ParqueaderoDatos pDatos;

    public MenuConsole(){
        scan = new Scanner(System.in);
        gIngreso = new GestorIngreso();
        pDatos = new ParqueaderoDatos();
    }

    public void iniciar(){
        int opcion = -1;
        do{
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opción: ");
        } while (opcion != 0);
    }

    private void procesarOpcion(int opcionMenu){
        switch (opcionMenu) {
            case 1 -> opcionIngresarVehiculo();
            case 2 -> opcionRegistrarSalida();
            case 3 -> opcionConsultarVehiculo();
            case 0 -> System.out.println("Saliendo del sistema...");
            default -> System.out.println("Opción no válida.");
        }
    }

    private int leerEntero(String msg){
        System.out.println(msg);
        try {
            String valorIngresado = scan.nextLine();
            return Integer.parseInt(valorIngresado);
        } catch (NumberFormatException e) {
            System.out.println("Pofavo ingrese un número válido.");
            System.out.println(e.getMessage());
            System.out.println(e.getLocalizedMessage());
            return -1;
        }
    }

    private void mostrarMenuPrincipal(){
        System.out.println("--- SISTEMA DE PARQUEADERO ---");
        System.out.println("\t1. Ingresar Vehículo");
        System.out.println("\t2. Registrar Salida y pagar");
        System.out.println("\t3. Consultar vehiculo");
        System.out.println("\t0. Salir");
        System.out.println("------------------------------");
    }

    private void opcionConsultarVehiculo(){

    }

    private void opcionIngresarVehiculo(){
        System.out.println("---NUEVO INGRESO ---");
        String placa = leerTexto("Ingrese La Placa:");

        if(gIngreso.registrarIngreso(placa)){
            //Valida si existe en el sistema
            if(pDatos.existePlaca(placa)){
                System.out.println("La placa ya se encuentra registrada.");
                Vehiculos vehiculo = pDatos.buscar(placa);
                vehiculo.registrarIngreso();
            }
            
        } else {
            // NO -> Registra
            Carro carrito = new Carro(placa, LocalDateTime.now(), "x");
            pDatos.guardar(carrito);
            System.out.println("Su carro ha sido guardado correctamente.");
        }
    }



    private void opcionRegistrarSalida(){
         
    }

    //Utilidades

    private String leerTexto(String msg){
        System.out.println(msg);
        return scan.nextLine().trim().toLowerCase();
    }

    

}
