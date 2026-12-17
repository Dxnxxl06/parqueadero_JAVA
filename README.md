# Sistema de Parqueadero

Aplicación de consola en Java para controlar el ingreso y la salida de vehículos de un parqueadero, con cálculo automático del valor a pagar y recibo.

## Funcionalidades

1. **Ingresar vehículo:** registra la placa, el tipo y la hora de entrada. Rechaza placas que ya están dentro del parqueadero.
2. **Registrar salida y pagar:** calcula el tiempo de permanencia y genera el recibo.
3. **Consultar vehículo:** muestra los datos de un vehículo por su placa.

### Regla de cobro

Se cobra **por hora o fracción**: 125 minutos se cobran como 3 horas, y el mínimo es 1 hora. La tarifa depende del tipo de vehículo:

| Tipo | Tarifa por hora |
|---|---|
| Monopatín | $500 |
| Bicicleta | $2.500 |
| Moto | $3.500 |
| Tricimoto, cuatrimoto, sedán, SUV, camioneta | $4.500 |

Si la hora de salida es anterior a la de ingreso, el sistema lo rechaza con un error.

## Diseño

```
src/main/java/com/daniel/
├── model/        Vehiculo (clase base), Carro y Moto
├── enums/        TipoVehiculo con sus tarifas
├── service/      GestorIngreso, GestorSalida e interfaz IValidator
├── repository/   ParqueaderoDatos (almacenamiento en memoria)
└── view/         MenuConsole (interacción con el usuario)
```

Aplica herencia, enums con datos, interfaces y separación de responsabilidades por capas.

## Cómo ejecutarlo

Requisitos: **JDK 17+** y **Maven**.

```bash
mvn compile exec:java -Dexec.mainClass=com.daniel.Main
```

Al iniciar hay tres carros de ejemplo (`ABC123`, `ABC124`, `ABC125`) con distintos tiempos de permanencia, para probar la salida sin tener que esperar.

## Limitaciones

Los datos viven **solo en memoria**: al cerrar el programa se pierden. Un siguiente paso natural es persistirlos en una base de datos.

## Tecnologías

Java 17 · Maven · POO
