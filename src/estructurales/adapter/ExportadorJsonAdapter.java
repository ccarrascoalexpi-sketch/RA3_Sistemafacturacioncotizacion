package estructurales.adapter;

import modelo.Cotizacion;

public class ExportadorJsonAdapter {
    public String exportar(Cotizacion c) {
        return String.format(
                "{\"estado\":\"%s\",\"items\":%d,\"subtotal\":%.2f,\"total\":%.2f}",
                c.getEstadoActual().getNombreEstado(),
                c.getItems().size(),
                c.getSubtotal(),
                c.getTotal()
        );
    }
}