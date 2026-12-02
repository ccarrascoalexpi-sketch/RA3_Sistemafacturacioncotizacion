package gui;
import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.io.File;
import estructurales.facade.CotizacionFacade;
import observer.AuditoriaLogObserver;
import java.util.ArrayList;

public class PruebaRA3 {
    static VentanaCotizacion v;
    static void verificar(boolean ok, String mensaje) { if (!ok) throw new AssertionError(mensaje); System.out.println("OK | " + mensaje); }
    static void monto(double actual, double esperado, String mensaje) { verificar(Math.abs(actual-esperado)<0.00001, mensaje + " = " + actual); }
    static void edt(Runnable r) throws Exception { SwingUtilities.invokeAndWait(r); }
    static void foto(String nombre) throws Exception { Thread.sleep(350); ImageIO.write(new Robot().createScreenCapture(v.getBounds()), "png", new File(nombre+".png")); }
    public static void main(String[] args) throws Exception {
        var f = new CotizacionFacade(); var eventos = new ArrayList<String>(); f.registrarObserver(new AuditoriaLogObserver(eventos::add));
        f.enviarARevision(); verificar(f.getCotizacion().getEstadoActual().getNombreEstado().equals("BORRADOR"), "Revisión vacía bloqueada");
        f.aprobar(); verificar(f.getCotizacion().getEstadoActual().getNombreEstado().equals("BORRADOR"), "Aprobación directa bloqueada");
        f.agregarItem("Prueba",1,499); f.cambiarDescuento("MAYORISTA"); monto(f.getCotizacion().getDescuento(),24.95,"Mayorista debajo del umbral");
        f.enviarARevision(); f.rechazar(); verificar(f.getCotizacion().getEstadoActual().getNombreEstado().equals("RECHAZADA"),"Rechazo desde revisión");
        f.agregarItem("Bloqueado",1,20); verificar(f.getCotizacion().getItems().size()==1,"Edición de rechazada bloqueada");
        verificar(eventos.stream().anyMatch(s->s.contains("Acción bloqueada")),"Auditoría de acciones bloqueadas");
        edt(()->{v=new VentanaCotizacion();v.setVisible(true);});
        edt(()->{v.descripcion.setText("Monitor de oficina");v.cantidad.setText("2");v.precio.setText("300");v.agregar.doClick();});
        verificar(v.modelo.getRowCount()==1 && v.log.getText().contains("Ítem agregado"),"Observer actualiza tabla y auditoría"); monto(v.facade.getCotizacion().getTotal(),708,"Regular"); foto("01_observer");
        edt(()->v.descuento.setSelectedItem("MAYORISTA")); monto(v.facade.getCotizacion().getDescuento(),90,"Mayorista desde 500"); monto(v.facade.getCotizacion().getTotal(),601.8,"Total mayorista"); foto("02_strategy");
        edt(()->v.descuento.setSelectedItem("PROMOCIONAL")); monto(v.facade.getCotizacion().getTotal(),566.4,"Promocional");
        edt(()->v.combo.doClick()); verificar(v.modelo.getRowCount()==2,"Agregar combo");
        edt(()->v.undo.doClick()); verificar(v.modelo.getRowCount()==1 && v.redo.isEnabled(),"Undo agregado"); foto("03_undo");
        edt(()->v.redo.doClick()); verificar(v.modelo.getRowCount()==2,"Redo agregado"); foto("04_redo");
        edt(()->v.eliminar.doClick()); verificar(v.modelo.getRowCount()==1,"Eliminar último");
        edt(()->v.undo.doClick()); verificar(v.modelo.getRowCount()==2,"Undo eliminación");
        edt(()->v.redo.doClick()); verificar(v.modelo.getRowCount()==1,"Redo eliminación");
        edt(()->v.revision.doClick()); verificar(v.facade.getCotizacion().getEstadoActual().getNombreEstado().equals("EN REVISIÓN") && !v.agregar.isEnabled() && !v.descuento.isEnabled(),"Revisión deshabilita edición y descuento en GUI"); foto("05_revision");
        edt(()->v.aprobar.doClick()); verificar(v.facade.getCotizacion().getEstadoActual().getNombreEstado().equals("APROBADA") && !v.undo.isEnabled(),"Aprobada bloquea Undo en GUI"); foto("06_aprobada");
        edt(()->v.dispose()); System.out.println("TODAS LAS VERIFICACIONES PASARON");
    }
}
