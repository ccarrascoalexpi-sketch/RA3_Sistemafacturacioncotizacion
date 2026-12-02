package observer;

import modelo.Cotizacion;

public interface CotizacionObserver {
    void actualizar(Cotizacion cotizacion, String evento);
}