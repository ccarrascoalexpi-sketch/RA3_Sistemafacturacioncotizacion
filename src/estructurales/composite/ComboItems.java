package estructurales.composite;

import modelo.ItemCotizacion;

import java.util.ArrayList;
import java.util.List;

public class ComboItems {
    private final String nombreCombo;
    private final List<ItemCotizacion> elementos = new ArrayList<>();

    public ComboItems(String nombreCombo) {
        this.nombreCombo = nombreCombo;
    }

    public void agregar(ItemCotizacion item) { elementos.add(item); }

    public double getPrecioTotal() {
        return elementos.stream().mapToDouble(ItemCotizacion::getSubtotal).sum();
    }

    public ItemCotizacion comoItemUnico() {
        return new ItemCotizacion("Combo: " + nombreCombo, 1, getPrecioTotal());
    }
}