package com.ejercicios.logistica;

public class Vehiculo {
    protected String marca;
    protected double velocidad;

    public Vehiculo(String marca, double velocidad) {
        this.marca = marca;
        this.velocidad = velocidad;
    }

    public void mostrarInfo() {
        System.out.println("Vehículo: " + marca + " | Velocidad: " + velocidad + " km/h");
    }
}