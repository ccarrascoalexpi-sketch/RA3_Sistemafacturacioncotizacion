import creacionales.builder.ItemCotizacionBuilder;
import estructurales.composite.ComboItems;
import estructurales.facade.CotizacionFacade;
import modelo.Cotizacion;
import modelo.ItemCotizacion;
import observer.AuditoriaLogObserver;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CotizacionFacade facade = new CotizacionFacade();

        // Observer: imprime automáticamente cada evento en consola
        facade.registrarObserver(new AuditoriaLogObserver(System.out::println));

        int opcion;
        do {
            System.out.println("\n=== SISTEMA DE COTIZACIÓN Y FACTURACIÓN ===");
            System.out.println("Estado actual: " + facade.getCotizacion().getEstadoActual().getNombreEstado());
            System.out.println("1. Agregar ítem (Builder + Command)");
            System.out.println("2. Clonar último ítem (Prototype)");
            System.out.println("3. Agregar combo promocional (Composite)");
            System.out.println("4. Eliminar último ítem (Command)");
            System.out.println("5. Deshacer última acción (Undo)");
            System.out.println("6. Rehacer acción (Redo)");
            System.out.println("7. Cambiar tipo de descuento (Strategy + Factory)");
            System.out.println("8. Enviar a revisión (State)");
            System.out.println("9. Aprobar cotización (State)");
            System.out.println("10. Rechazar cotización (State)");
            System.out.println("11. Ver resumen financiero");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            while (!sc.hasNextInt()) {
                System.out.print("Ingresa un número válido: ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> {
                    System.out.print("Descripción del producto: ");
                    String desc = sc.nextLine();
                    System.out.print("Cantidad: ");
                    int cant = sc.nextInt();
                    System.out.print("Precio unitario (S/): ");
                    double precio = sc.nextDouble();
                    sc.nextLine();

                    ItemCotizacion nuevo = new ItemCotizacionBuilder()
                            .descripcion(desc)
                            .cantidad(cant)
                            .precioUnitario(precio)
                            .build();

                    facade.agregarItem(nuevo.getDescripcion(), nuevo.getCantidad(), nuevo.getPrecioUnitario());
                }
                case 2 -> {
                    List<ItemCotizacion> items = facade.getCotizacion().getItems();
                    if (items.isEmpty()) {
                        System.out.println("No hay ítems para clonar.");
                    } else {
                        ItemCotizacion copia = items.get(items.size() - 1).clonar();
                        facade.agregarItem(copia.getDescripcion(), copia.getCantidad(), copia.getPrecioUnitario());
                    }
                }
                case 3 -> {
                    ComboItems combo = new ComboItems("Pack Oficina");
                    combo.agregar(new ItemCotizacion("Mouse inalámbrico", 1, 60.0));
                    combo.agregar(new ItemCotizacion("Teclado mecánico", 1, 140.0));
                    ItemCotizacion itemCombo = combo.comoItemUnico();
                    facade.agregarItem(itemCombo.getDescripcion(), itemCombo.getCantidad(), itemCombo.getPrecioUnitario());
                }
                case 4 -> {
                    List<ItemCotizacion> items = facade.getCotizacion().getItems();
                    if (items.isEmpty()) {
                        System.out.println("No hay ítems para eliminar.");
                    } else {
                        facade.eliminarItem(items.get(items.size() - 1));
                    }
                }
                case 5 -> {
                    if (facade.puedeDeshacer()) facade.deshacer();
                    else System.out.println("No hay acciones para deshacer.");
                }
                case 6 -> {
                    if (facade.puedeRehacer()) facade.rehacer();
                    else System.out.println("No hay acciones para rehacer.");
                }
                case 7 -> {
                    System.out.println("Tipos: 1. REGULAR | 2. MAYORISTA | 3. PROMOCIONAL");
                    System.out.print("Elige: ");
                    int tipo = sc.nextInt();
                    sc.nextLine();
                    String estrategia = switch (tipo) {
                        case 2 -> "MAYORISTA";
                        case 3 -> "PROMOCIONAL";
                        default -> "REGULAR";
                    };
                    facade.cambiarDescuento(estrategia);
                }
                case 8 -> facade.enviarARevision();
                case 9 -> facade.aprobar();
                case 10 -> facade.rechazar();
                case 11 -> mostrarResumen(facade.getCotizacion());
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static void mostrarResumen(Cotizacion c) {
        System.out.println("\n--- RESUMEN DE COTIZACIÓN ---");
        System.out.println("Estado: " + c.getEstadoActual().getNombreEstado());
        if (c.getItems().isEmpty()) {
            System.out.println("(Sin ítems)");
        } else {
            for (int i = 0; i < c.getItems().size(); i++) {
                System.out.println((i + 1) + ". " + c.getItems().get(i));
            }
        }
        System.out.printf("Subtotal:  S/ %.2f%n", c.getSubtotal());
        System.out.printf("Descuento: S/ %.2f%n", c.getDescuento());
        System.out.printf("IGV (18%%): S/ %.2f%n", c.getIgv());
        System.out.printf("TOTAL:     S/ %.2f%n", c.getTotal());
    }
}