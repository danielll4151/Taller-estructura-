package ajedrez;

import java.util.Scanner;

public class Juego {
    private Tablero tablero;
    private char turno;
    private Scanner scanner;

    public Juego() {
        tablero = new Tablero();
        turno = 'B';
        scanner = new Scanner(System.in);
    }

    private int[] parsearPosicion(String entrada) {
        if (entrada.length() != 2) return null;
        char col = Character.toUpperCase(entrada.charAt(0));
        char fil = entrada.charAt(1);
        if (col < 'A' || col > 'H' || fil < '1' || fil > '8') return null;
        int c = col - 'A';
        int f = 8 - (fil - '0');
        return new int[]{f, c};
    }

    public void iniciar() {
        System.out.println("=== JUEGO DE AJEDREZ EN JAVA ===");
        System.out.println("Ingrese movimientos como: A2 A4");
        System.out.println("Escriba 'salir' para terminar.\n");

        while (true) {
            tablero.imprimir();
            System.out.println("Turno de: " + (turno == 'B' ? "BLANCAS" : "NEGRAS"));
            System.out.print("Movimiento (ej: E2 E4): ");
            String entrada = scanner.nextLine().trim();

            if (entrada.equalsIgnoreCase("salir")) {
                System.out.println("Juego terminado.");
                break;
            }

            String[] partes = entrada.split("\\s+");
            if (partes.length != 2) {
                System.out.println("Formato invalido. Use: A2 A4");
                continue;
            }

            int[] origen  = parsearPosicion(partes[0]);
            int[] destino = parsearPosicion(partes[1]);
            if (origen == null || destino == null) {
                System.out.println("Posicion invalida.");
                continue;
            }

            Pieza pieza = tablero.getPieza(origen[0], origen[1]);
            if (pieza == null) {
                System.out.println("No hay pieza en la posicion de origen.");
                continue;
            }
            if (pieza.getColor() != turno) {
                System.out.println("No es tu turno.");
                continue;
            }

            if (tablero.mover(origen[0], origen[1], destino[0], destino[1])) {
                turno = (turno == 'B') ? 'N' : 'B';
            }
        }
        scanner.close();
    }
}
