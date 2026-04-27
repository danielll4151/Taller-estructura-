package chess;

/**
 * Clase principal del proyecto Tablero de Ajedrez.
 *
 * Estructura del proyecto:
 *   Pieza.java   -> Modelo de una pieza (tipo, color, representacion)
 *   Tablero.java -> Logica del tablero usando matriz Pieza[8][8]
 *   Main.java    -> Punto de entrada y demostracion de movimientos
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("===========================================");
        System.out.println("   TABLERO DE AJEDREZ - JAVA CON MATRICES");
        System.out.println("===========================================");

        Tablero tablero = new Tablero();

        System.out.println("\n>>> Posicion inicial del tablero:");
        tablero.imprimir();

        System.out.println(">>> Estructura interna (matriz):");
        tablero.imprimirMatriz();

        System.out.println("=== Simulando apertura Italiana ===");

        // 1. e4
        System.out.println("\nJugada 1: Peon blanco e2->e4  (fila 6, col 4) -> (fila 4, col 4)");
        tablero.moverPieza(6, 4, 4, 4);
        tablero.imprimir();

        // 1... e5
        System.out.println("Jugada 1: Peon negro e7->e5  (fila 1, col 4) -> (fila 3, col 4)");
        tablero.moverPieza(1, 4, 3, 4);
        tablero.imprimir();

        // 2. Nf3
        System.out.println("Jugada 2: Caballo blanco g1->f3  (fila 7, col 6) -> (fila 5, col 5)");
        tablero.moverPieza(7, 6, 5, 5);
        tablero.imprimir();

        System.out.println(">>> Estructura interna tras movimientos:");
        tablero.imprimirMatriz();

        System.out.println("===========================================");
        System.out.println("   Proyecto finalizado correctamente.");
        System.out.println("===========================================");
    }
}
