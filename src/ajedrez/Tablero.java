package ajedrez;

public class Tablero {
    private Pieza[][] matriz;
    private static final int TAMANIO = 8;

    public Tablero() {
        matriz = new Pieza[TAMANIO][TAMANIO];
        inicializar();
    }

    private void inicializar() {
        // Piezas negras (fila 0 y 1)
        matriz[0][0] = new Pieza("Torre",  'N');
        matriz[0][1] = new Pieza("Caballo",'N');
        matriz[0][2] = new Pieza("Alfil",  'N');
        matriz[0][3] = new Pieza("Reina",  'N');
        matriz[0][4] = new Pieza("Rey",    'N');
        matriz[0][5] = new Pieza("Alfil",  'N');
        matriz[0][6] = new Pieza("Caballo",'N');
        matriz[0][7] = new Pieza("Torre",  'N');
        for (int c = 0; c < TAMANIO; c++) {
            matriz[1][c] = new Pieza("Peon", 'N');
        }

        // Piezas blancas (fila 6 y 7)
        for (int c = 0; c < TAMANIO; c++) {
            matriz[6][c] = new Pieza("Peon", 'B');
        }
        matriz[7][0] = new Pieza("Torre",  'B');
        matriz[7][1] = new Pieza("Caballo",'B');
        matriz[7][2] = new Pieza("Alfil",  'B');
        matriz[7][3] = new Pieza("Reina",  'B');
        matriz[7][4] = new Pieza("Rey",    'B');
        matriz[7][5] = new Pieza("Alfil",  'B');
        matriz[7][6] = new Pieza("Caballo",'B');
        matriz[7][7] = new Pieza("Torre",  'B');
    }

    public boolean mover(int filaOrigen, int colOrigen, int filaDestino, int colDestino) {
        if (!posicionValida(filaOrigen, colOrigen) || !posicionValida(filaDestino, colDestino)) {
            System.out.println("Posicion fuera del tablero.");
            return false;
        }
        Pieza pieza = matriz[filaOrigen][colOrigen];
        if (pieza == null) {
            System.out.println("No hay pieza en la posicion de origen.");
            return false;
        }
        matriz[filaDestino][colDestino] = pieza;
        matriz[filaOrigen][colOrigen] = null;
        System.out.printf("Movimiento: %s %s de (%d,%d) a (%d,%d)%n",
            pieza.getColor() == 'B' ? "Blanco" : "Negro",
            pieza.getTipo(), filaOrigen, colOrigen, filaDestino, colDestino);
        return true;
    }

    private boolean posicionValida(int fila, int col) {
        return fila >= 0 && fila < TAMANIO && col >= 0 && col < TAMANIO;
    }

    public Pieza getPieza(int fila, int col) {
        return matriz[fila][col];
    }

    public void imprimir() {
        System.out.println("\n  A   B   C   D   E   F   G   H");
        System.out.println("  ================================");
        for (int f = 0; f < TAMANIO; f++) {
            System.out.print((8 - f) + "|");
            for (int c = 0; c < TAMANIO; c++) {
                if (matriz[f][c] == null) {
                    System.out.print((f + c) % 2 == 0 ? " . " : "   ");
                } else {
                    System.out.print(" " + matriz[f][c] + " ");
                }
                System.out.print("|");
            }
            System.out.println(" " + (8 - f));
        }
        System.out.println("  ================================");
        System.out.println("  A   B   C   D   E   F   G   H\n");
    }
}
