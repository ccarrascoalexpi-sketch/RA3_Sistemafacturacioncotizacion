package gui;

import creacionales.builder.ItemCotizacionBuilder;
import estructurales.composite.ComboItems;
import estructurales.facade.CotizacionFacade;
import modelo.Cotizacion;
import modelo.ItemCotizacion;
import observer.AuditoriaLogObserver;
import observer.ResumenFinancieroObserver;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Locale;

/** Interfaz gráfica que reutiliza la fachada y los cuatro patrones del proyecto. */
public class VentanaCotizacion extends JFrame {
    final CotizacionFacade facade = new CotizacionFacade();
    final JTextField descripcion = new JTextField(18), cantidad = new JTextField("1", 4), precio = new JTextField(7);
    final JComboBox<String> descuento = new JComboBox<>(new String[]{"REGULAR", "MAYORISTA", "PROMOCIONAL"});
    final JButton agregar = new JButton("Agregar ítem"), clonar = new JButton("Clonar último"), combo = new JButton("Pack Oficina"),
            eliminar = new JButton("Eliminar último"), undo = new JButton("Deshacer"), redo = new JButton("Rehacer"),
            revision = new JButton("Enviar a revisión"), aprobar = new JButton("Aprobar"), rechazar = new JButton("Rechazar");
    final JLabel estado = new JLabel(), subtotal = new JLabel(), rebaja = new JLabel(), igv = new JLabel(), total = new JLabel();
    final JTextArea log = new JTextArea(8, 60);
    final DefaultTableModel modelo = new DefaultTableModel(new String[]{"Descripción", "Cantidad", "Precio unitario", "Subtotal"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };

    public VentanaCotizacion() {
        super("RA3 | Sistema de cotización y facturación");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1040, 710); setLocationRelativeTo(null);
        JPanel base = new JPanel(new BorderLayout(12, 12));
        base.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18)); setContentPane(base);
        JPanel cab = new JPanel(new GridLayout(0, 1, 4, 4));
        JLabel titulo = new JLabel("Gestión de cotizaciones"); titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 25f));
        cab.add(titulo); cab.add(estado);
        JPanel datos = new JPanel(new FlowLayout(FlowLayout.LEFT));
        datos.add(new JLabel("Producto:")); datos.add(descripcion); datos.add(new JLabel("Cantidad:")); datos.add(cantidad);
        datos.add(new JLabel("Precio S/:")); datos.add(precio); datos.add(agregar); cab.add(datos);
        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        for (JButton b : new JButton[]{clonar, combo, eliminar, undo, redo}) acciones.add(b);
        acciones.add(new JLabel("Descuento:")); acciones.add(descuento); cab.add(acciones); base.add(cab, BorderLayout.NORTH);
        JTable tabla = new JTable(modelo); tabla.setRowHeight(26); tabla.getColumnModel().getColumn(0).setPreferredWidth(380);
        base.add(new JScrollPane(tabla), BorderLayout.CENTER);
        JPanel pie = new JPanel(new GridLayout(0, 1, 4, 4));
        JPanel importes = new JPanel(new GridLayout(1, 4, 8, 8));
        for (JLabel l : new JLabel[]{subtotal, rebaja, igv, total}) { l.setFont(l.getFont().deriveFont(Font.BOLD, 15f)); importes.add(l); }
        pie.add(importes); JPanel flujo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        for (JButton b : new JButton[]{revision, aprobar, rechazar}) flujo.add(b); pie.add(flujo);
        log.setEditable(false); log.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane registro = new JScrollPane(log); registro.setBorder(BorderFactory.createTitledBorder("Observer | Registro de eventos"));
        JPanel sur = new JPanel(new BorderLayout(4, 4)); sur.add(pie, BorderLayout.NORTH); sur.add(registro); base.add(sur, BorderLayout.SOUTH);
        // Observer: el modelo notifica y ambos consumidores se actualizan automáticamente.
        facade.registrarObserver(new AuditoriaLogObserver(m -> { log.append(m + "\n"); log.setCaretPosition(log.getDocument().getLength()); }));
        facade.registrarObserver(new ResumenFinancieroObserver(this::actualizarResumen));
        agregar.addActionListener(e -> agregarDesdeFormulario());
        clonar.addActionListener(e -> { var items = facade.getCotizacion().getItems(); if (!items.isEmpty()) { var i = items.get(items.size()-1).clonar(); facade.agregarItem(i.getDescripcion(), i.getCantidad(), i.getPrecioUnitario()); } actualizarControles(); });
        combo.addActionListener(e -> { ComboItems pack = new ComboItems("Pack Oficina"); pack.agregar(new ItemCotizacion("Mouse inalámbrico", 1, 60)); pack.agregar(new ItemCotizacion("Teclado mecánico", 1, 140)); var i = pack.comoItemUnico(); facade.agregarItem(i.getDescripcion(), i.getCantidad(), i.getPrecioUnitario()); actualizarControles(); });
        eliminar.addActionListener(e -> { var items = facade.getCotizacion().getItems(); if (!items.isEmpty()) facade.eliminarItem(items.get(items.size()-1)); actualizarControles(); });
        undo.addActionListener(e -> { facade.deshacer(); actualizarControles(); });
        redo.addActionListener(e -> { facade.rehacer(); actualizarControles(); });
        descuento.addActionListener(e -> { facade.cambiarDescuento((String) descuento.getSelectedItem()); actualizarControles(); });
        revision.addActionListener(e -> { facade.enviarARevision(); actualizarControles(); });
        aprobar.addActionListener(e -> { facade.aprobar(); actualizarControles(); });
        rechazar.addActionListener(e -> { facade.rechazar(); actualizarControles(); });
        actualizarResumen(facade.getCotizacion()); actualizarControles();
    }
    private void agregarDesdeFormulario() {
        try {
            String d = descripcion.getText().trim(); int c = Integer.parseInt(cantidad.getText().trim());
            double p = Double.parseDouble(precio.getText().trim().replace(',', '.'));
            if (d.isEmpty() || c <= 0 || !Double.isFinite(p) || p < 0 || !Double.isFinite(c*p)) throw new IllegalArgumentException();
            ItemCotizacion i = new ItemCotizacionBuilder().descripcion(d).cantidad(c).precioUnitario(p).build();
            facade.agregarItem(i.getDescripcion(), i.getCantidad(), i.getPrecioUnitario());
            descripcion.setText(""); cantidad.setText("1"); precio.setText(""); actualizarControles();
        } catch (IllegalArgumentException ex) { JOptionPane.showMessageDialog(this, "Ingrese una descripción, cantidad positiva y precio válido.", "Datos inválidos", JOptionPane.WARNING_MESSAGE); }
    }
    private String dinero(double n) { return String.format(Locale.US, "S/ %.2f", n); }
    private void actualizarResumen(Cotizacion c) {
        modelo.setRowCount(0);
        for (ItemCotizacion i : c.getItems()) modelo.addRow(new Object[]{i.getDescripcion(), i.getCantidad(), dinero(i.getPrecioUnitario()), dinero(i.getSubtotal())});
        estado.setText("Estado actual: " + c.getEstadoActual().getNombreEstado());
        subtotal.setText("Subtotal: " + dinero(c.getSubtotal())); rebaja.setText("Descuento: " + dinero(c.getDescuento()));
        igv.setText("IGV (18%): " + dinero(c.getIgv())); total.setText("TOTAL: " + dinero(c.getTotal()));
    }
    // Se actualiza después del comando: el Observer se dispara antes de modificar las pilas.
    private void actualizarControles() {
        Cotizacion c = facade.getCotizacion(); String s = c.getEstadoActual().getNombreEstado();
        boolean borrador = s.equals("BORRADOR"), hay = !c.getItems().isEmpty(), revisando = s.equals("EN REVISIÓN");
        for (JComponent x : new JComponent[]{descripcion, cantidad, precio, agregar, combo, descuento}) x.setEnabled(borrador);
        clonar.setEnabled(borrador && hay); eliminar.setEnabled(borrador && hay);
        undo.setEnabled(borrador && facade.puedeDeshacer()); redo.setEnabled(borrador && facade.puedeRehacer());
        revision.setEnabled(borrador && hay); aprobar.setEnabled(revisando); rechazar.setEnabled(borrador || revisando);
    }
    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new VentanaCotizacion().setVisible(true)); }
}
