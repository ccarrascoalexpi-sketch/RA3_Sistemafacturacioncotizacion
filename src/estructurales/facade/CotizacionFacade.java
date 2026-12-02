package estructurales.facade;

import command.AgregarItemCommand;
import command.EliminarItemCommand;
import command.GestorComandos;
import creacionales.factorymethod.DescuentoFactory;
import modelo.Cotizacion;
import modelo.ItemCotizacion;
import observer.CotizacionObserver;
import strategy.EstrategiaDescuento;

public class CotizacionFacade {
    private final Cotizacion cotizacion = new Cotizacion();
    private final GestorComandos gestorComandos = new GestorComandos();

    public void registrarObserver(CotizacionObserver observer) { cotizacion.agregarObserver(observer); }

    public void agregarItem(String descripcion, int cantidad, double precio) {
       ItemCotizacion item = new ItemCotizacion(descripcion, cantidad, precio);
        gestorComandos.ejecutarComando(new AgregarItemCommand(cotizacion, item));
    }

    public void eliminarItem(ItemCotizacion item) {
        if (item != null) gestorComandos.ejecutarComando(new EliminarItemCommand(cotizacion, item));
    }

    public void deshacer() { gestorComandos.deshacer(); }
    public void rehacer() { gestorComandos.rehacer(); }
    public boolean puedeDeshacer() { return gestorComandos.puedeDeshacer(); }
    public boolean puedeRehacer() { return gestorComandos.puedeRehacer(); }

    public void cambiarDescuento(String tipo) {
        EstrategiaDescuento estrategia = DescuentoFactory.crearEstrategia(tipo);
        cotizacion.setEstrategiaDescuento(estrategia);
    }

    public void enviarARevision() { cotizacion.enviarARevision(); }
    public void aprobar() { cotizacion.aprobar(); }
    public void rechazar() { cotizacion.rechazar(); }
    public Cotizacion getCotizacion() { return cotizacion; }
}