package modelo;

import observer.CotizacionObserver;
import state.EstadoBorrador;
import state.EstadoCotizacion;
import strategy.DescuentoRegular;
import strategy.EstrategiaDescuento;

import java.util.ArrayList;
import java.util.List;

public class Cotizacion {
    private final List<ItemCotizacion> items = new ArrayList<>();
    private final List<CotizacionObserver> observers = new ArrayList<>();
    private EstadoCotizacion estadoActual = new EstadoBorrador();
    private EstrategiaDescuento estrategiaDescuento = new DescuentoRegular();

    public void agregarObserver(CotizacionObserver observer) {
        observers.add(observer);
    }

    public void notificar(String evento) {
        for (CotizacionObserver o : observers) {
            o.actualizar(this, evento);
        }
    }

    // Delegación al patrón State
    public void agregarItem(ItemCotizacion item) { estadoActual.agregarItem(this, item); }
    public void eliminarItem(ItemCotizacion item) { estadoActual.eliminarItem(this, item); }
    public void enviarARevision() { estadoActual.enviarARevision(this); }
    public void aprobar() { estadoActual.aprobar(this); }
    public void rechazar() { estadoActual.rechazar(this); }

    // Métodos internos usados por EstadoBorrador
    public void agregarItemInterno(ItemCotizacion item) {
        items.add(item);
        notificar("Ítem agregado: " + item.getDescripcion());
    }

    public void eliminarItemInterno(ItemCotizacion item) {
        if (items.remove(item)) {
            notificar("Ítem eliminado: " + item.getDescripcion());
        }
    }

    public void setEstado(EstadoCotizacion nuevoEstado) {
        this.estadoActual = nuevoEstado;
        notificar("Estado cambiado a: " + nuevoEstado.getNombreEstado());
    }

    public void setEstrategiaDescuento(EstrategiaDescuento estrategia) {
        this.estrategiaDescuento = estrategia;
        notificar("Estrategia cambiada a: " + estrategia.getNombre());
    }

    // Cálculos financieros
    public double getSubtotal() {
        return items.stream().mapToDouble(ItemCotizacion::getSubtotal).sum();
    }

    public double getDescuento() {
        return estrategiaDescuento.calcularDescuento(getSubtotal());
    }

    public double getIgv() {
        return (getSubtotal() - getDescuento()) * 0.18;
    }

    public double getTotal() {
        return (getSubtotal() - getDescuento()) + getIgv();
    }

    public List<ItemCotizacion> getItems() { return items; }
    public EstadoCotizacion getEstadoActual() { return estadoActual; }
}