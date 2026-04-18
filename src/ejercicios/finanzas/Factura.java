package ejercicios.finanzas;

public class Factura {
    protected int numero;
    protected String cliente;
    protected double totalBase;

    public Factura(int numero, String cliente, double totalBase) {
        this.numero = numero;
        this.cliente = cliente;
        this.totalBase = Math.max(0, totalBase);
    }

    public double calcularTotal() {
        return totalBase;
    }
}