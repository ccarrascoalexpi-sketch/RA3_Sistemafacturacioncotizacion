package state;

import modelo.Cotizacion;
import modelo.ItemCotizacion;

public class EstadoBorrador implements EstadoCotizacion {
    @Override
    public void agregarItem(Cotizacion c, ItemCotizacion item) { c.agregarItemInterno(item); }

    @Override
    public void eliminarItem(Cotizacion c, ItemCotizacion item) { c.eliminarItemInterno(item); }

    @Override
    public void enviarARevision(Cotizacion c) {
        if (c.getItems().isEmpty()) {
            c.notificar("Error: No se puede enviar a revisión una cotización vacía.");
            return;
        }
        c.setEstado(new EstadoEnRevision());
    }

    @Override
    public void aprobar(Cotizacion c) {
        c.notificar("Acción bloqueada: Primero debe enviarse a revisión.");
    }

    @Override
    public void rechazar(Cotizacion c) { c.setEstado(new EstadoRechazada()); }

    @Override
    public String getNombreEstado() { return "BORRADOR"; }
}