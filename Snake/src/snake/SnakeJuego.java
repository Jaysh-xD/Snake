package snake;

import java.util.LinkedList;

public class SnakeJuego {

    private final int ancho = 30;
    private final int alto = 15;

    private LinkedList<int[]> cuerpo;
    private SnakeObstaculos obstaculos;

    private int[] comida;

    private int direccionX = 1;
    private int direccionY = 0;

    private int puntos = 0;
    private int nivel = 1;

    private boolean terminado = false;

    public SnakeJuego() {

        cuerpo = new LinkedList<>();

        cuerpo.add(new int[]{15, 7});
        cuerpo.add(new int[]{14, 7});
        cuerpo.add(new int[]{13, 7});

        obstaculos = new SnakeObstaculos(ancho, alto, cuerpo);

        generarComida();
    }

    public void cambiarDireccion(char tecla) {

        switch (tecla) {
            case 'w':
                if (direccionY != 1) {
                    direccionX = 0;
                    direccionY = -1;
                }
                break;

            case 's':
                if (direccionY != -1) {
                    direccionX = 0;
                    direccionY = 1;
                }
                break;

            case 'a':
                if (direccionX != 1) {
                    direccionX = -1;
                    direccionY = 0;
                }
                break;

            case 'd':
                if (direccionX != -1) {
                    direccionX = 1;
                    direccionY = 0;
                }
                break;
        }
    }

    public void mover() {

        int[] cabeza = cuerpo.getFirst();

        int nuevoX = cabeza[0] + direccionX;
        int nuevoY = cabeza[1] + direccionY;

        if (nuevoX < 0 || nuevoX >= ancho || nuevoY < 0 || nuevoY >= alto) {
            terminado = true;
            return;
        }

        if (obstaculos.hayObstaculo(nuevoX, nuevoY)) {
            terminado = true;
            return;
        }

        boolean come = nuevoX == comida[0] && nuevoY == comida[1];

        if (!come) {
            cuerpo.removeLast();
        }

        for (int[] parte : cuerpo) {
            if (parte[0] == nuevoX && parte[1] == nuevoY) {
                terminado = true;
                return;
            }
        }

        cuerpo.addFirst(new int[]{nuevoX, nuevoY});

        if (obstaculos.hayPico(nuevoX, nuevoY)) {
            obstaculos.consumirPico(nuevoX, nuevoY);
        }

        if (come) {
            puntos++;
            generarComida();

            if (puntos % 5 == 0) {
                subirNivel();
            }
        }
    }

    private void generarComida() {
        comida = obstaculos.generarPosicionLibre(ancho, alto, cuerpo);
    }

    private void subirNivel() {
        nivel++;

        obstaculos.agregarObstaculos(2, ancho, alto, cuerpo);
        obstaculos.agregarPico(ancho, alto, cuerpo);
    }

    public LinkedList<int[]> getCuerpo() {
        return cuerpo;
    }

    public SnakeObstaculos getObstaculos() {
        return obstaculos;
    }

    public int[] getComida() {
        return comida;
    }

    public int getAncho() {
        return ancho;
    }

    public int getAlto() {
        return alto;
    }

    public int getPuntos() {
        return puntos;
    }

    public int getNivel() {
        return nivel;
    }

    public boolean isTerminado() {
        return terminado;
    }
}
