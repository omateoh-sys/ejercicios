package com.ejercicios.libreria;

/**
 * Clase Padre que representa un libro físico básico.
 */
public class Libro {
    // Atributos protegidos para que la clase hija pueda acceder a ellos directamente
    protected String titulo;
    protected String autor;

    // Constructor para inicializar los datos base
    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    // Método que será sobreescrito por la clase hija
    public void mostrarInfo() {
        System.out.print("Título: " + titulo + " | Autor: " + autor);
    }
}