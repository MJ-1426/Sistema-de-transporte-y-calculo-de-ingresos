/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.transporte_istmo;

/**
 *
 * @author Manuel
 */
public class Transporte_Istmo {
     public static void main(String[] args) {
        CamionIstmeno camion = new CamionIstmeno(101, 10);

        camion.precioTehuantepec = 50;
        camion.precioSalinaCruz = 80;

        camion.abordar("Ana", "Tehuantepec");
        camion.abordar("Luis", "Tehuantepec");
        camion.abordar("Carlos", "Tehuantepec");
        camion.abordar("Marta", "Tehuantepec");
        camion.abordar("Pedro", "Tehuantepec");

        camion.abordar("Sofia", "Salina Cruz");
        camion.abordar("Juan", "Salina Cruz");
        camion.abordar("Elena", "Salina Cruz");
        camion.abordar("Diego", "Salina Cruz");
        camion.abordar("Laura", "Salina Cruz");

        camion.mostrarResumen();

        System.out.println("Total recaudado: $" + camion.calcularIngresos());
    }
}
