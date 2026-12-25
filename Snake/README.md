# Snake

Juego Snake desarrollado en Java como proyecto personal.

## Características

- Movimiento en tiempo real mediante WASD.
- Serpiente que crece al recoger comida.
- Comida generada aleatoriamente.
- Obstáculos (`X`) que terminan la partida al tocarlos.
- Picos (`^`) que eliminan un obstáculo al tocarlos.
- Sistema de puntuación y niveles.
- Cada cinco puntos aumenta el nivel, aparecen dos obstáculos y un pico adicional.

## Controles

| Tecla | Acción |
|---|---|
| W | Arriba |
| A | Izquierda |
| S | Abajo |
| D | Derecha |
| Q | Salir |

## Tecnologías

- Java
- Eclipse IDE
- JNativeHook 2.2.2

## Estructura

```text
Snake/
├── src/snake/
│   ├── SnakePrincipal.java
│   ├── SnakeJuego.java
│   ├── SnakeTablero.java
│   ├── SnakeObstaculos.java
│   └── SnakeTeclado.java
├── lib/
├── .gitignore
└── README.md
```

## Configuración en Eclipse

1. Importa o abre el proyecto Java en Eclipse.
2. Copia `jnativehook-2.2.2.jar` dentro de `lib`.
3. Añade el JAR al Build Path: clic derecho sobre el JAR → **Build Path → Add to Build Path**.
4. Ejecuta `SnakePrincipal.java`.

## Crear un JAR ejecutable

1. En Eclipse, haz clic derecho sobre el proyecto.
2. Selecciona **Export → Java → Runnable JAR file**.
3. Selecciona `SnakePrincipal` como configuración de lanzamiento.
4. Selecciona **Package required libraries into generated JAR**.
5. Elige el destino y exporta el archivo.

Para ejecutarlo desde CMD:

```cmd
java -jar SnakeJava.jar
```

## Nota

JNativeHook captura las pulsaciones del teclado a nivel global mientras el juego está ejecutándose. Para ejecutar el juego es necesario disponer de Java y de una versión compatible de JNativeHook.
