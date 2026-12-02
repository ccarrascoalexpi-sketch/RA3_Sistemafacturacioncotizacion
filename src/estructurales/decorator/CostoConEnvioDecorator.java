package estructurales.decorator;

public class CostoConEnvioDecorator implements CostoCotizacion {
    private final CostoCotizacion base;
    private final double costoEnvio;

    public CostoConEnvioDecorator(CostoCotizacion base, double costoEnvio) {
        this.base = base;
        this.costoEnvio = costoEnvio;
    }

    @Override
    public double calcular() { return base.calcular() + costoEnvio; }

    @Override
    public String getDetalle() { return base.getDetalle() + " + Envío (S/ " + costoEnvio + ")"; }
}
