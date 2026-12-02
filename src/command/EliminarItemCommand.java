package command;

import modelo.Cotizacion;
import modelo.ItemCotizacion;

public class EliminarItemCommand implements ComandoCotizacion {
    private final Cotizacion cotizacion;
    private final ItemCotizacion item;

    public EliminarItemCommand(Cotizacion cotizacion, ItemCotizacion item) {
        this.cotizacion = cotizacion;
        this.item = item;
    }

    @Override
    public void ejecutar() {
        cotizacion.eliminarItem(item);
    }

    @Override
    public void deshacer() {
        cotizacion.agregarItem(item);
    }

    @Override
    public String getDescripcion() {
        return "Eliminar " + item.getDescripcion();
    }
}
