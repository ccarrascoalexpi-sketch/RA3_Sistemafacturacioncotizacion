package command;

import java.util.Stack;

public class GestorComandos {
    private final Stack<ComandoCotizacion> pilaUndo = new Stack<>();
    private final Stack<ComandoCotizacion> pilaRedo = new Stack<>();

    public void ejecutarComando(ComandoCotizacion comando) {
        comando.ejecutar();
        pilaUndo.push(comando);
        pilaRedo.clear();
    }

    public void deshacer() {
        if (!pilaUndo.isEmpty()) {
            ComandoCotizacion comando = pilaUndo.pop();
            comando.deshacer();
            pilaRedo.push(comando);
        }
    }

    public void rehacer() {
        if (!pilaRedo.isEmpty()) {
            ComandoCotizacion comando = pilaRedo.pop();
            comando.ejecutar();
            pilaUndo.push(comando);
        }
    }

    public boolean puedeDeshacer() { return !pilaUndo.isEmpty(); }
    public boolean puedeRehacer() { return !pilaRedo.isEmpty(); }
}