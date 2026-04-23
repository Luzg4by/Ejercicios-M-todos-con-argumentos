/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package transporte.istmenos;

/**
 *
 * @author lcarr
 */
public class CamionIstmeno {

    int numeroUnidad;
    int capacidad;
    int totalPasajeros;
    double ingresosTotales;
    int contadorFolio;
    int pasajerosTehuantepec;
    int pasajerosSalinaCruz;
    double precioTehuantepec;
    double precioSalinaCruz;

    // Constructor
    public CamionIstmeno(int numeroUnidad, int capacidad) {
        this.numeroUnidad = numeroUnidad;
        this.capacidad = capacidad;
        this.totalPasajeros = 0;
        this.ingresosTotales = 0;
        this.contadorFolio = 0;
        this.pasajerosTehuantepec = 0;
        this.pasajerosSalinaCruz = 0;
    }

    // Método abordar principal
    public void abordar(Pasajero p) {

        // Validar capacidad
        if (totalPasajeros >= capacidad) {
            System.out.println("No hay espacio para " + p.nombre);
            return;
        }

        contadorFolio++;

        double precio = 0;

        // Determinar precio según destino
        if (p.destino.equalsIgnoreCase("Tehuantepec")) {
            precio = precioTehuantepec;
            pasajerosTehuantepec++;
        } else if (p.destino.equalsIgnoreCase("Salina Cruz")) {
            precio = precioSalinaCruz;
            pasajerosSalinaCruz++;
        } else {
            System.out.println("Destino inválido para " + p.nombre);
            return;
        }

        // Aplicar costo mínimo
        if (precio < 10) {
            precio = 10;
        }

        ingresosTotales += precio;
        totalPasajeros++;

        System.out.println("Pasajero: " + p.nombre +
                " | Destino: " + p.destino +
                " | Folio: " + contadorFolio +
                " | Pago: $" + precio);
    }

    // Sobrecarga
    public void abordar(String nombre, String destino) {
        Pasajero p = new Pasajero(nombre, destino);
        abordar(p);
    }

    // Método ingresos
    public double calcularIngresos() {
        return ingresosTotales;
    }

    // Mostrar resumen
    public void mostrarResumen() {
        System.out.println("\n--- RESUMEN DEL VIAJE ---");
        System.out.println("Unidad: " + numeroUnidad);
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Total pasajeros: " + totalPasajeros);
        System.out.println("Pasajeros a Tehuantepec: " + pasajerosTehuantepec);
        System.out.println("Pasajeros a Salina Cruz: " + pasajerosSalinaCruz);
        System.out.println("Ingresos totales: $" + ingresosTotales);
    }
}