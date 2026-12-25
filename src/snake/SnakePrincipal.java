package snake;

import java.util.logging.Level;
import java.util.logging.Logger;

import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.NativeHookException;

public class SnakePrincipal {

    public static void main(String[] args) {

        Logger logger = Logger.getLogger(GlobalScreen.class.getPackage().getName());
        logger.setLevel(Level.OFF);
        logger.setUseParentHandlers(false);

        SnakeJuego juego = new SnakeJuego();
        SnakeTablero tablero = new SnakeTablero();
        SnakeTeclado teclado = new SnakeTeclado();

        boolean tecladoIniciado = false;

        try {

            teclado.iniciar();
            tecladoIniciado = true;

            while (!juego.isTerminado()) {

                char tecla = teclado.leerTecla();

                if (tecla == 'q') {
                    break;
                }

                juego.cambiarDireccion(tecla);
                juego.mover();

                System.out.print("\033[H\033[2J");
                System.out.flush();

                tablero.dibujar(juego);

                Thread.sleep(150);
            }

            System.out.println("\nFIN DE LA PARTIDA");
            System.out.println("Puntuacion: " + juego.getPuntos());
            System.out.println("Nivel alcanzado: " + juego.getNivel());

        } catch (NativeHookException e) {
            System.out.println("Error al iniciar el teclado.");
            e.printStackTrace();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

        } finally {
            if (tecladoIniciado) {
                try {
                    teclado.cerrar();
                } catch (NativeHookException e) {
                    System.out.println("Error al cerrar el teclado.");
                }
            }
        }
    }
}
