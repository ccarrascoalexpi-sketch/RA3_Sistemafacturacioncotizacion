package command;

import modelo.Cotizacion;
import modelo.ItemCotizacion;

public class AgregarItemCommand implements ComandoCotizacion {
    private final Cotizacion cotizacion;
    private final ItemCotizacion item;

    public AgregarItemCommand(Cotizacion cotizacion, ItemCotizacion item) {
        this.cotizacion = cotizacion;
        this.item = item;
    }

    @Override
    public void ejecutar() {
        cotizacion.agregarItem(item);
    }

    @Override
    public void deshacer() {
        cotizacion.eliminarItem(item);
    }

    @Override
    public String getDescripcion() {
        return "Agregar " + item.getDescripcion();
    }
}