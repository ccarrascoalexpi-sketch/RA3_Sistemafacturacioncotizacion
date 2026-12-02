package observer;

import modelo.Cotizacion;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Consumer;

public class AuditoriaLogObserver implements CotizacionObserver {
    private final Consumer<String> salidaLog;
    private final DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");

    public AuditoriaLogObserver(Consumer<String> salidaLog) {
        this.salidaLog = salidaLog;
    }

    @Override
    public void actualizar(Cotizacion cotizacion, String evento) {
        String hora = LocalTime.now().format(formatoHora);
        String mensaje = String.format("[%s] [%s] %s",
                hora, cotizacion.getEstadoActual().getNombreEstado(), evento);
        salidaLog.accept(mensaje);
    }
}