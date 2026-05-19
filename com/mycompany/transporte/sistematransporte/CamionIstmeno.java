/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.transporte.sistematransporte;

/**
 *
 * @author AJSL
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

    public CamionIstmeno(int numeroUnidad, int capacidad) {

        this.numeroUnidad = numeroUnidad;
        this.capacidad = capacidad;

        totalPasajeros = 0;
        ingresosTotales = 0;
        contadorFolio = 1;
    }

    public void abordar(Pasajero p) {

        // VALIDAR CAPACIDAD
        if (totalPasajeros >= capacidad) {

            System.out.println("ERROR: Camión lleno.");
            return;
        }

        double precio = 0;

        // VALIDAR DESTINO
        if (p.destino.equalsIgnoreCase("Tehuantepec")) {

            precio = precioTehuantepec;
            pasajerosTehuantepec++;

        } else if (p.destino.equalsIgnoreCase("Salina Cruz")) {

            precio = precioSalinaCruz;
            pasajerosSalinaCruz++;

        } else {

            System.out.println("ERROR: Destino inválido.");
            return;
        }

        // COSTO MÍNIMO
        if (precio < 10) {
            precio = 10;
        }

        // GENERAR FOLIO
        p.folio = contadorFolio;
        contadorFolio++;

        // ACTUALIZAR DATOS
        totalPasajeros++;
        ingresosTotales += precio;

        System.out.println("\nPasajero registrado");
        System.out.println("Folio: " + p.folio);
        System.out.println("Nombre: " + p.nombre);
        System.out.println("Destino: " + p.destino);
        System.out.println("Pago: $" + precio);
    }

    public double calcularIngresos() {

        return ingresosTotales;
    }

    public void mostrarResumen() {

        System.out.println("\n===== RESUMEN =====");

        System.out.println("Unidad: " + numeroUnidad);
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Pasajeros registrados: " + totalPasajeros);

        System.out.println("Tehuantepec: " + pasajerosTehuantepec);
        System.out.println("Salina Cruz: " + pasajerosSalinaCruz);

        System.out.println("Ingresos: $" + ingresosTotales);
    }
}