package ejercicios.finanzas;

public class FacturaCredito extends Factura {
    private double recargo;
    private int cuotas;

    public FacturaCredito(int numero, String cliente, double totalBase, double recargo, int cuotas) {
        super(numero, cliente, totalBase);
        this.recargo = recargo;
        this.cuotas = cuotas;
    }

    @Override
    public double calcularTotal() {
        return super.calcularTotal() + recargo;
    }
}