package creacionales.factorymethod;

import strategy.DescuentoMayorista;
import strategy.DescuentoPromocional;
import strategy.DescuentoRegular;
import strategy.EstrategiaDescuento;

public class DescuentoFactory {
    public static EstrategiaDescuento crearEstrategia(String tipo) {
        return switch (tipo) {
            case "MAYORISTA" -> new DescuentoMayorista();
            case "PROMOCIONAL" -> new DescuentoPromocional();
            default -> new DescuentoRegular();
        };
    }
}