/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.transporte_istmo;

/**
 *
 * @author Manuel
 */
public class CamionIstmeno {
    public int numeroUnidad;
    public int capacidad;
    public int totalPasajeros;
    public double ingresosTotales;
    public int contadorFolio;
    public int pasajerosTehuantepec;
    public int pasajerosSalinaCruz;
    public double precioTehuantepec;
    public double precioSalinaCruz;

    public CamionIstmeno(int numeroUnidad, int capacidad) {
        this.numeroUnidad = numeroUnidad;
        this.capacidad = capacidad;
        this.totalPasajeros = 0;
        this.ingresosTotales = 0;
        this.contadorFolio = 0;
        this.pasajerosTehuantepec = 0;
        this.pasajerosSalinaCruz = 0;
        this.precioTehuantepec = 0;
        this.precioSalinaCruz = 0;
    }

    public void abordar(Pasajero p) {
        if (totalPasajeros >= capacidad) {
            System.out.println("No se puede abordar a " + p.nombre + ". Capacidad excedida.");
            return;
        }

        contadorFolio++;
        int folioActual = contadorFolio;

        double precio = 0;
        if (p.destino.equals("Tehuantepec")) {
            precio = precioTehuantepec;
            pasajerosTehuantepec++;
        } else if (p.destino.equals("Salina Cruz")) {
            precio = precioSalinaCruz;
            pasajerosSalinaCruz++;
        } else {
            System.out.println("Destino incorrecto para " + p.nombre + ": " + p.destino);
            return;
        }

        if (precio < 10) {
            precio = 10;
        }

        ingresosTotales += precio;

        totalPasajeros++;

        System.out.println("Pasajero " + p.nombre + " abordó con folio " + folioActual + " a " + p.destino + ". Precio: $" + precio);
    }

    public void abordar(String nombre, String destino) {
        Pasajero p = new Pasajero(nombre, destino);
        this.abordar(p);
    }

    public double calcularIngresos() {
        return ingresosTotales;
    }

    public void mostrarResumen() {
        System.out.println("=== Resumen del Camión Unidad " + numeroUnidad + " ===");
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Total pasajeros: " + totalPasajeros);
        System.out.println("Pasajeros a Tehuantepec: " + pasajerosTehuantepec);
        System.out.println("Pasajeros a Salina Cruz: " + pasajerosSalinaCruz);
        System.out.println("Ingresos totales: $" + ingresosTotales);
    }
}
