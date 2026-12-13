package Libreria;
public class DatosVentas {
    private double[] ventasMensuales;

    public DatosVentas(double[] ventasMensuales) {
        this.ventasMensuales = ventasMensuales;
    }

    public double calcularTotal() {
        double total = 0;
        for (double v : ventasMensuales) {
            total += v;
        }
        return total;
    }
}
