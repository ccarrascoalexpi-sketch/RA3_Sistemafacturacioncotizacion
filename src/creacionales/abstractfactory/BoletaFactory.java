package creacionales.abstractfactory;

public class BoletaFactory implements ComprobanteFactory {
    @Override
    public String crearCabecera(String cliente) {
        return "=== BOLETA DE VENTA ===\nCliente: " + cliente;
    }

    @Override
    public String crearPie(double total) {
        return String.format("Total Boleta (Inc. IGV): S/ %.2f", total);
    }
}