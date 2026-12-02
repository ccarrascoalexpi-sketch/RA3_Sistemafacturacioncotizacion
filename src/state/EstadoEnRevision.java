package state;

import modelo.Cotizacion;
import modelo.ItemCotizacion;

public class EstadoEnRevision implements EstadoCotizacion {
    @Override
    public void agregarItem(Cotizacion c, ItemCotizacion item) {
        c.notificar("Acción bloqueada: No se pueden agregar ítems en revisión.");
    }

    @Override
    public void eliminarItem(Cotizacion c, ItemCotizacion item) {
        c.notificar("Acción bloqueada: No se pueden eliminar ítems en revisión.");
    }

    @Override
    public void enviarARevision(Cotizacion c) {
        c.notificar("La cotización ya está en revisión.");
    }

    @Override
    public void aprobar(Cotizacion c) { c.setEstado(new EstadoAprobada()); }

    @Override
    public void rechazar(Cotizacion c) { c.setEstado(new EstadoRechazada()); }

    @Override
    public String getNombreEstado() { return "EN REVISIÓN"; }
}
