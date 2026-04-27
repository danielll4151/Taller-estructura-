package chess;

/**
 * Clase Tablero.
 * Usa una matriz Pieza[8][8] para representar el tablero de ajedrez.
 * null = casilla vacía
 */
public class Tablero {

    private Pieza[][] casillas;  // Matriz 8x8: [fila][columna]

    public Tablero() {
        casillas = new Pieza[8][8];
        inicializar();
    }

    /** Coloca las piezas en su posicion inicial */
    private void inicializar() {
        String[] orden = {
            "torre","caballo","alfil","reina",
            "rey","alfil","caballo","torre"
        };

        // Fila 0: piezas negras
        for (int col = 0; col < 8; col++) {
            casillas[0][col] = new Pieza(orden[col], "negro");
        }
        // Fila 1: peones negros
        for (int col = 0; col < 8; col++) {
            casillas[1][col] = new Pieza("peon", "negro");
        }
        // Filas 2-5: vacías (null por defecto)

        // Fila 6: peones blancos
        for (int col = 0; col < 8; col++) {
            casillas[6][col] = new Pieza("peon", "blanco");
        }
        // Fila 7: piezas blancas
        for (int col = 0; col < 8; col++) {
            casillas[7][col] = new Pieza(orden[col], "blanco");
        }
    }

    /**
     * Mueve una pieza de (filaOrigen, colOrigen) a (filaDestino, colDestino).
     * @return true si el movimiento fue válido
     */
    public boolean moverPieza(int filaOrigen, int colOrigen,
                               int filaDestino, int colDestino) {
        if (!dentroDelTablero(filaOrigen, colOrigen) ||
            !dentroDelTablero(filaDestino, colDestino)) {
            System.out.println("[ERROR] Posicion fuera del tablero.");
            return false;
        }
        Pieza pieza = casillas[filaOrigen][colOrigen];
        if (pieza == null) {
            System.out.println("[ERROR] No hay pieza en (" + filaOrigen + "," + colOrigen + ").");
            return false;
        }
        casillas[filaDestino][colDestino] = pieza;
        casillas[filaOrigen][colOrigen]   = null;
        System.out.println("  Movimiento: " + pieza + " de ("
            + filaOrigen + "," + colOrigen + ") a ("
            + filaDestino + "," + colDestino + ")");
        return true;
    }

    private boolean dentroDelTablero(int fila, int col) {
        return fila >= 0 && fila < 8 && col >= 0 && col < 8;
    }

    /** Imprime el tablero en consola con borde y coordenadas */
    public void imprimir() {
        System.out.println();
        System.out.println("     a    b    c    d    e    f    g    h");
        System.out.println("   +----+----+----+----+----+----+----+----+");
        for (int fila = 0; fila < 8; fila++) {
            System.out.print((8 - fila) + "  |");
            for (int col = 0; col < 8; col++) {
                Pieza p = casillas[fila][col];
                boolean casillaOscura = (fila + col) % 2 != 0;
                if (p == null) {
                    System.out.print(casillaOscura ? "####" : "    ");
                } else {
                    // Centrar la representacion de 2 chars en 4 espacios
                    System.out.print(" " + p.getRepresentacion() + " ");
                }
                System.out.print("|");
            }
            System.out.println("  " + (8 - fila));
            System.out.println("   +----+----+----+----+----+----+----+----+");
        }
        System.out.println("     a    b    c    d    e    f    g    h");
        System.out.println();
        System.out.println("  Leyenda: WK=Rey blanco  BK=Rey negro");
        System.out.println("           WQ=Reina blanca BQ=Reina negra");
        System.out.println("           WR=Torre W  BR=Torre N");
        System.out.println("           WB=Alfil W  BB=Alfil N");
        System.out.println("           WN=Caballo W BN=Caballo N");
        System.out.println("           WP=Peon W   BP=Peon N");
        System.out.println("           ####=casilla oscura  (vacía)");
        System.out.println();
    }

    /** Muestra la matriz interna con índices para propósitos didácticos */
    public void imprimirMatriz() {
        System.out.println("\n--- Representacion interna de la matriz Pieza[8][8] ---");
        System.out.printf("%-6s", "");
        for (int col = 0; col < 8; col++) {
            System.out.printf(" [%d]  ", col);
        }
        System.out.println();
        for (int fila = 0; fila < 8; fila++) {
            System.out.printf("[%d]  ", fila);
            for (int col = 0; col < 8; col++) {
                Pieza p = casillas[fila][col];
                System.out.printf(" %-4s ", p == null ? "null" : p.getRepresentacion());
            }
            System.out.println();
        }
        System.out.println("-------------------------------------------------------\n");
    }
}
