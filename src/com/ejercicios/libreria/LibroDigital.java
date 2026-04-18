package com.ejercicios.libreria;

/**
 * Clase Hija que hereda de Libro y añade características digitales.
 */
public class LibroDigital extends Libro {
    private double tamañoMB;

    public LibroDigital(String titulo, String autor, double tamañoMB) {
        // Uso de super para llamar al constructor de la clase Libro
        super(titulo, autor);
        this.tamañoMB = tamañoMB;
    }

    @Override
    public void mostrarInfo() {
        // Reutilizamos el comportamiento de la clase padre con super.mostrarInfo()
        super.mostrarInfo();
        // Añadimos la información específica de la clase hija
        System.out.println(" | Formato: Digital | Tamaño: " + tamañoMB + " MB");
    }
}