package snake;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

public class SnakeObstaculos {

    private ArrayList<int[]> obstaculos;
    private ArrayList<int[]> picos;
    private Random aleatorio;

    public SnakeObstaculos(int ancho, int alto, LinkedList<int[]> cuerpo) {
        obstaculos = new ArrayList<>();
        picos = new ArrayList<>();
        aleatorio = new Random();

        for (int i = 0; i < 5; i++) {
            obstaculos.add(generarPosicionLibre(ancho, alto, cuerpo));
        }
    }

    public int[] generarPosicionLibre(int ancho, int alto, LinkedList<int[]> cuerpo) {
        int x;
        int y;
        int[] posicion;

        do {
            x = aleatorio.nextInt(ancho);
            y = aleatorio.nextInt(alto);
            posicion = new int[]{x, y};

        } while (estaOcupada(posicion, cuerpo));

        return posicion;
    }

    private boolean estaOcupada(int[] posicion, LinkedList<int[]> cuerpo) {

        for (int[] parte : cuerpo) {
            if (parte[0] == posicion[0] && parte[1] == posicion[1]) {
                return true;
            }
        }

        for (int[] obstaculo : obstaculos) {
            if (obstaculo[0] == posicion[0] && obstaculo[1] == posicion[1]) {
                return true;
            }
        }

        for (int[] pico : picos) {
            if (pico[0] == posicion[0] && pico[1] == posicion[1]) {
                return true;
            }
        }

        return false;
    }

    public void agregarObstaculos(int cantidad, int ancho, int alto,
                                  LinkedList<int[]> cuerpo) {

        for (int i = 0; i < cantidad; i++) {
            obstaculos.add(generarPosicionLibre(ancho, alto, cuerpo));
        }
    }

    public void agregarPico(int ancho, int alto, LinkedList<int[]> cuerpo) {
        picos.add(generarPosicionLibre(ancho, alto, cuerpo));
    }

    public boolean hayObstaculo(int x, int y) {

        for (int[] obstaculo : obstaculos) {
            if (obstaculo[0] == x && obstaculo[1] == y) {
                return true;
            }
        }

        return false;
    }

    public boolean hayPico(int x, int y) {

        for (int[] pico : picos) {
            if (pico[0] == x && pico[1] == y) {
                return true;
            }
        }

        return false;
    }

    public void consumirPico(int x, int y) {

        for (int i = 0; i < picos.size(); i++) {
            int[] pico = picos.get(i);

            if (pico[0] == x && pico[1] == y) {
                picos.remove(i);

                if (!obstaculos.isEmpty()) {
                    obstaculos.remove(aleatorio.nextInt(obstaculos.size()));
                }

                break;
            }
        }
    }

    public ArrayList<int[]> getObstaculos() {
        return obstaculos;
    }

    public ArrayList<int[]> getPicos() {
        return picos;
    }
}
