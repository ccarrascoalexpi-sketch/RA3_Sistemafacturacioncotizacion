package strategy;

public class DescuentoPromocional implements EstrategiaDescuento {
    @Override
    public double calcularDescuento(double subtotal) {
        return subtotal * 0.20;
    }

    @Override
    public String getNombre() {
        return "Promoción Especial (20%)";
    }
}