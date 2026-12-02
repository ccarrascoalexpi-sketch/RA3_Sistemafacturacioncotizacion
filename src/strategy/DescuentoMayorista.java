package strategy;

public class DescuentoMayorista implements EstrategiaDescuento {
    @Override
    public double calcularDescuento(double subtotal) {
        return subtotal >= 500 ? subtotal * 0.15 : subtotal * 0.05;
    }

    @Override
    public String getNombre() {
        return "Cliente Mayorista (5% / 15%)";
    }
}