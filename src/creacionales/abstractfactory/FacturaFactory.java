package creacionales.abstractfactory;

public class FacturaFactory implements ComprobanteFactory {
    @Override
    public String crearCabecera(String cliente) {
        return "=== FACTURA ELECTRÓNICA ===\nRazón Social: " + cliente;
    }

    @Override
    public String crearPie(double total) {
        return String.format("Total Factura (IGV desglosado): S/ %.2f", total);
    }
}