package state;

import modelo.Cotizacion;
import modelo.ItemCotizacion;

public interface EstadoCotizacion {
    void agregarItem(Cotizacion cotizacion, ItemCotizacion item);
    void eliminarItem(Cotizacion cotizacion, ItemCotizacion item);
    void enviarARevision(Cotizacion cotizacion);
    void aprobar(Cotizacion cotizacion);
    void rechazar(Cotizacion cotizacion);
    String getNombreEstado();
}