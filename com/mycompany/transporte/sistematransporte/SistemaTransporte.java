/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.transporte.sistematransporte;
import java.util.Scanner;

/**
 *
 * @author AJSL
 */
public class SistemaTransporte {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        CamionIstmeno camion = new CamionIstmeno(101, 5);

        camion.precioTehuantepec = 50;
        camion.precioSalinaCruz = 80;

        int opcion;

        do {

            System.out.println("\n===== SISTEMA DE TRANSPORTE =====");
            System.out.println("1. Registrar pasajero");
            System.out.println("2. Mostrar resumen");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Nombre del pasajero: ");
                    String nombre = entrada.nextLine();

                    System.out.print("Destino (Tehuantepec / Salina Cruz): ");
                    String destino = entrada.nextLine();

                    Pasajero pasajero = new Pasajero(nombre, destino);

                    camion.abordar(pasajero);

                    break;

                case 2:

                    camion.mostrarResumen();

                    System.out.println("Total recaudado: $"
                            + camion.calcularIngresos());

                    break;

                case 3:

                    System.out.println("Saliendo del sistema...");
                    break;

                default:

                    System.out.println("Opción inválida.");
            }

        } while (opcion != 3);

        entrada.close();
    }
}