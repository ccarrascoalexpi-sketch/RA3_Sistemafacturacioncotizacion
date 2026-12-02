package estructurales.singleton;

public class ConfiguracionSistema {
    private static ConfiguracionSistema instancia;
    private final double igv = 0.18;
    private final String moneda = "S/";
    private final String empresa = "Soluciones Tech Perú S.A.C.";

    private ConfiguracionSistema() {}

    public static ConfiguracionSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionSistema();
        }
        return instancia;
    }

    public double getIgv() { return igv; }
    public String getMoneda() { return moneda; }
    public String getEmpresa() { return empresa; }
}