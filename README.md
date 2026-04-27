# Ajedrez en Java con Matrices

## Descripcion
Proyecto de ajedrez implementado en Java usando matrices bidimensionales (8x8).

## Estructura del proyecto
```
chess/
  src/
    ajedrez/
      Main.java      - Punto de entrada
      Juego.java     - Logica del juego y turnos
      Tablero.java   - Matriz 8x8 y movimientos
      Pieza.java     - Modelo de pieza
  README.md
```

## Como compilar y ejecutar
```bash
cd chess/src
javac ajedrez/*.java
java ajedrez.Main
```

## Como jugar
- Use notacion algebraica: columna (A-H) + fila (1-8)
- Ejemplo: `E2 E4` mueve el peon de E2 a E4
- El juego alterna turnos entre Blancas (B) y Negras (N)
- Escriba `salir` para terminar

## Representacion en consola
- `BT` = Blanca Torre, `NR` = Negra Reina, etc.
- `.` = casilla blanca vacia, ` ` = casilla negra vacia
