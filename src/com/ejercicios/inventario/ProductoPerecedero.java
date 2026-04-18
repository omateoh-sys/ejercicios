package com.ejercicios.inventario;
import java.time.LocalDate;

public class ProductoPerecedero extends Producto {
    private LocalDate fechaVencimiento;

    public ProductoPerecedero(String nombre, LocalDate fechaVencimiento) {
        super(nombre);
        this.fechaVencimiento = fechaVencimiento;
    }

    public boolean estaVencido() {
        return LocalDate.now().isAfter(fechaVencimiento);
    }
}