package snake;

import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.NativeHookException;
import com.github.kwhat.jnativehook.keyboard.NativeKeyEvent;
import com.github.kwhat.jnativehook.keyboard.NativeKeyListener;

public class SnakeTeclado implements NativeKeyListener {

    private volatile char tecla = '\0';

    public void iniciar() throws NativeHookException {
        GlobalScreen.registerNativeHook();
        GlobalScreen.addNativeKeyListener(this);
    }

    public char leerTecla() {
        char teclaActual = tecla;
        tecla = '\0';
        return teclaActual;
    }

    @Override
    public void nativeKeyPressed(NativeKeyEvent evento) {
        switch (evento.getKeyCode()) {
            case NativeKeyEvent.VC_W:
                tecla = 'w';
                break;
            case NativeKeyEvent.VC_A:
                tecla = 'a';
                break;
            case NativeKeyEvent.VC_S:
                tecla = 's';
                break;
            case NativeKeyEvent.VC_D:
                tecla = 'd';
                break;
            case NativeKeyEvent.VC_Q:
                tecla = 'q';
                break;
        }
    }

    @Override
    public void nativeKeyReleased(NativeKeyEvent evento) {
    }

    @Override
    public void nativeKeyTyped(NativeKeyEvent evento) {
    }

    public void cerrar() throws NativeHookException {
        GlobalScreen.removeNativeKeyListener(this);
        GlobalScreen.unregisterNativeHook();
    }
}
