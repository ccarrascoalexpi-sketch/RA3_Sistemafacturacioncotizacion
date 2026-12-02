package estructurales.bridge;

public class NotificadorBridge {
    private final CanalNotificacion canal;

    public NotificadorBridge(CanalNotificacion canal) {
        this.canal = canal;
    }

    public String notificarCliente(String detalle) {
        return canal.enviar("Cotización actualizada: " + detalle);
    }
}