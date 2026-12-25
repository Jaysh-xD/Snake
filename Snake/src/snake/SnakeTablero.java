package snake;

public class SnakeTablero {

    public void dibujar(SnakeJuego juego) {

        int ancho = juego.getAncho();
        int alto = juego.getAlto();

        System.out.println("Puntos: " + juego.getPuntos()
                + " | Nivel: " + juego.getNivel());

        for (int y = 0; y < alto; y++) {

            System.out.print("# ");

            for (int x = 0; x < ancho; x++) {

                char simbolo = ' ';

                if (juego.getCuerpo().getFirst()[0] == x
                        && juego.getCuerpo().getFirst()[1] == y) {
                    simbolo = '@';
                } else {

                    for (int i = 1; i < juego.getCuerpo().size(); i++) {
                        int[] parte = juego.getCuerpo().get(i);

                        if (parte[0] == x && parte[1] == y) {
                            simbolo = 'O';
                            break;
                        }
                    }

                    if (simbolo == ' ') {
                        if (juego.getComida()[0] == x
                                && juego.getComida()[1] == y) {
                            simbolo = '*';
                        }
                    }

                    if (simbolo == ' ') {
                        if (juego.getObstaculos().hayObstaculo(x, y)) {
                            simbolo = 'X';
                        } else if (juego.getObstaculos().hayPico(x, y)) {
                            simbolo = '^';
                        }
                    }
                }

                System.out.print(simbolo + " ");
            }

            System.out.println("#");
        }

        for (int i = 0; i < ancho + 2; i++) {
            System.out.print("# ");
        }

        System.out.println();
    }
}
