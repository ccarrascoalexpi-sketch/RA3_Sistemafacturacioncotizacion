package strategy;

public class DescuentoRegular implements EstrategiaDescuento {
    @Override
    public double calcularDescuento(double subtotal) {
        return 0.0;
    }

    @Override
    public String getNombre() {
        return "Cliente Regular (0%)";
    }
}