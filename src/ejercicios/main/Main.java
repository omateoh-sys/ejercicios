package ejercicios.main;

import java.time.LocalDate;

import com.ejercicios.biologia.Animal;
import com.ejercicios.biologia.Perro;
import com.ejercicios.inventario.ProductoPerecedero;
import com.ejercicios.libreria.LibroDigital;
import com.ejercicios.logistica.Bus;
import com.ejercicios.logistica.Moto;
import com.ejercicios.recursos_humanos.Gerente;

import ejercicios.finanzas.Cliente;
import ejercicios.finanzas.CuentaCorriente;
import ejercicios.finanzas.FacturaContado;
import ejercicios.finanzas.FacturaCredito;
import ejercicios.geometria.Rectangulo;
import ejercicios.usuarios.Docente;
import ejercicios.usuarios.Estudiante;

public class Main {
    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("   RESULTADOS DE TAREA: HERENCIA Y POLIMORFISMO    ");
        System.out.println("====================================================\n");

        // 1. Persona, Docente y Estudiante
        System.out.println("--- 1. Ejercicio Usuarios ---");
        Docente docente = new Docente("Alexis Mateo", 26, "Arquitectura de Software");
        Estudiante estudiante = new Estudiante("Lucía Méndez", 19, "2026-0551");
        docente.mostrar();
        estudiante.mostrar();

        // 2. Cuenta y CuentaCorriente
        System.out.println("\n--- 2. Ejercicio Finanzas (Sobregiro) ---");
        CuentaCorriente cc = new CuentaCorriente(500, 200);
        System.out.println("Saldo inicial: 500 | Límite sobregiro: 200");
        cc.retirar(650); // Debería permitirlo

        // 3. Producto y ProductoPerecedero
        System.out.println("\n--- 3. Ejercicio Inventario ---");
        ProductoPerecedero leche = new ProductoPerecedero("Leche Entera", LocalDate.of(2023, 10, 15));
        System.out.println("Producto: Leche | ¿Está vencido?: " + (leche.estaVencido() ? "SÍ" : "NO"));

        // 4. Transporte y Bus
        System.out.println("\n--- 4. Ejercicio Logística (Transporte) ---");
        Bus miBus = new Bus(45, "Ruta Troncal 10");
        miBus.descripcion();

        // 5. Empleado y Gerente
        System.out.println("\n--- 5. Ejercicio RRHH (Salarios) ---");
        Gerente gerente = new Gerente("Carla Estrada", 4500, 1200);
        System.out.println("Empleado: " + "Carla" + " | Salario con Bono: Q" + gerente.calcularSalario());

        // 6. Animal y Perro
        System.out.println("\n--- 6. Ejercicio Biología (Sonidos) ---");
        Animal miMascota = new Perro(); // Polimorfismo
        miMascota.hacerSonido();

        // 7. Vehiculo y Moto
        System.out.println("\n--- 7. Ejercicio Logística (Vehículos) ---");
        Moto miMoto = new Moto("Kawasaki", 110, 600);
        miMoto.mostrarInfo();

        // 8. Figura y Rectangulo
        System.out.println("\n--- 8. Ejercicio Geometría ---");
        Rectangulo rect = new Rectangulo(12, 5);
        System.out.println("Área del rectángulo (12x5): " + rect.calcularArea());

        // 9. Libro y LibroDigital
        System.out.println("\n--- 9. Ejercicio Librería ---");
        LibroDigital ebook = new LibroDigital("Patrones de Diseño", "Erich Gamma", 12.4);
        ebook.mostrarInfo();

        // 10. EJERCICIO DESAFIANTE: Sistema de Facturación
        System.out.println("\n--- 10. DESAFÍO: Sistema de Facturación ---");
        Cliente cliente = new Cliente("Distribuidora Global", "998234-1");
        
        FacturaContado facContado = new FacturaContado(1001, cliente.nombre, 1500, 150);
        FacturaCredito facCredito = new FacturaCredito(2001, cliente.nombre, 1500, 100, 3);
        
        System.out.println("Factura Contado (Q1500 - Q150 desc): Q" + facContado.calcularTotal());
        System.out.println("Factura Crédito (Q1500 + Q100 recargo): Q" + facCredito.calcularTotal());

        System.out.println("\n====================================================");
        System.out.println("           FIN DE LAS PRUEBAS FUNCIONALES           ");
        System.out.println("====================================================");
        
        /* * RESUMEN TÉCNICO APLICADO:
         * - Encapsulamiento: Atributos privados con acceso controlado.
         * - Herencia: Uso de 'extends' para jerarquías de clases.
         * - Super: Invocación de constructores y métodos de clases padres.
         * - Override: Especialización de comportamiento en métodos mostrar(), 
         * calcularSalario() y calcularTotal().
         */
    }
}