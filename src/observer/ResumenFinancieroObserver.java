package observer;

import modelo.Cotizacion;
import java.util.function.Consumer;

public class ResumenFinancieroObserver implements CotizacionObserver {
    private final Consumer<Cotizacion> actualizadorUI;

    public ResumenFinancieroObserver(Consumer<Cotizacion> actualizadorUI) {
        this.actualizadorUI = actualizadorUI;
    }

    @Override
    public void actualizar(Cotizacion cotizacion, String evento) {
        actualizadorUI.accept(cotizacion);
    }
}