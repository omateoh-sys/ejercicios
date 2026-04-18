package ejercicios.finanzas;

public class FacturaContado extends Factura {
    private double descuento;

    public FacturaContado(int numero, String cliente, double totalBase, double descuento) {
        super(numero, cliente, totalBase);
        this.descuento = descuento;
    }

    @Override
    public double calcularTotal() {
        return Math.max(0, super.calcularTotal() - descuento);
    }
}