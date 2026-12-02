package state;

import modelo.Cotizacion;
import modelo.ItemCotizacion;

public class EstadoRechazada implements EstadoCotizacion {
    @Override
    public void agregarItem(Cotizacion c, ItemCotizacion item) {
        c.notificar("Acción bloqueada: Cotización rechazada.");
    }

    @Override
    public void eliminarItem(Cotizacion c, ItemCotizacion item) {
        c.notificar("Acción bloqueada: Cotización rechazada.");
    }

    @Override
    public void enviarARevision(Cotizacion c) {
        c.notificar("Acción bloqueada: Cotización rechazada.");
    }

    @Override
    public void aprobar(Cotizacion c) {
        c.notificar("Acción bloqueada: Cotización rechazada.");
    }

    @Override
    public void rechazar(Cotizacion c) { c.notificar("Ya fue rechazada."); }

    @Override
    public String getNombreEstado() { return "RECHAZADA"; }
}
