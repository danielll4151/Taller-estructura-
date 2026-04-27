package chess;

/**
 * Clase que representa una pieza de ajedrez.
 * Almacena tipo, color y representacion ASCII.
 */
public class Pieza {
    private String tipo;
    private String color;

    public Pieza(String tipo, String color) {
        this.tipo = tipo;
        this.color = color;
    }

    /**
     * Retorna representacion de 2 caracteres para la pieza.
     * Mayuscula = blanca, minuscula = negra.
     */
    public String getRepresentacion() {
        char inicial = switch (tipo) {
            case "rey"     -> 'K';
            case "reina"   -> 'Q';
            case "torre"   -> 'R';
            case "alfil"   -> 'B';
            case "caballo" -> 'N';
            case "peon"    -> 'P';
            default        -> '?';
        };
        if (color.equals("negro")) {
            inicial = Character.toLowerCase(inicial);
        }
        return color.equals("blanco") ? "W" + inicial : "B" + inicial;
    }

    public String getTipo()  { return tipo; }
    public String getColor() { return color; }

    @Override
    public String toString() { return getRepresentacion(); }
}
