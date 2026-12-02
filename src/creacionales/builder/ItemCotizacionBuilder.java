package creacionales.builder;

import modelo.ItemCotizacion;

public class ItemCotizacionBuilder {
    private String descripcion = "Producto genérico";
    private int cantidad = 1;
    private double precioUnitario = 0.0;

    public ItemCotizacionBuilder descripcion(String descripcion) {
        this.descripcion = descripcion;
        return this;
    }

    public ItemCotizacionBuilder cantidad(int cantidad) {
        this.cantidad = cantidad;
        return this;
    }

    public ItemCotizacionBuilder precioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
        return this;
    }

    public ItemCotizacion build() {
        return new ItemCotizacion(descripcion, cantidad, precioUnitario);
    }
}