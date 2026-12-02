package state;

import modelo.Cotizacion;
import modelo.ItemCotizacion;

public class EstadoAprobada implements EstadoCotizacion {
    @Override
    public void agregarItem(Cotizacion c, ItemCotizacion item) {
        c.notificar("Acción bloqueada: Cotización aprobada (solo lectura).");
    }

    @Override
    public void eliminarItem(Cotizacion c, ItemCotizacion item) {
        c.notificar("Acción bloqueada: Cotización aprobada (solo lectura).");
    }

    @Override
    public void enviarARevision(Cotizacion c) { c.notificar("Ya fue aprobada."); }

    @Override
    public void aprobar(Cotizacion c) { c.notificar("Ya fue aprobada."); }

    @Override
    public void rechazar(Cotizacion c) {
        c.notificar("Acción bloqueada: No se puede rechazar una cotización aprobada.");
    }

    @Override
    public String getNombreEstado() { return "APROBADA"; }
}
