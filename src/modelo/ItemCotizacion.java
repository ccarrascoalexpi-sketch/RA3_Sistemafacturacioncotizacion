package modelo;

import creacionales.prototype.ItemPrototipo;

public class ItemCotizacion implements ItemPrototipo {
    private final String descripcion;
    private final int cantidad;
    private final double precioUnitario;

    public ItemCotizacion(String descripcion, int cantidad, double precioUnitario) {
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getDescripcion() { return descripcion; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }
    public double getSubtotal() { return cantidad * precioUnitario; }

    @Override
    public ItemCotizacion clonar() {
        return new ItemCotizacion(this.descripcion + " (Copia)", this.cantidad, this.precioUnitario);
    }

    @Override
    public String toString() {
        return String.format("%s (x%d) - S/ %.2f", descripcion, cantidad, getSubtotal());
    }
}