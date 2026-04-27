package ajedrez;

public class Pieza {
    private String tipo;
    private char color; // 'B' = Blanco, 'N' = Negro

    public Pieza(String tipo, char color) {
        this.tipo = tipo;
        this.color = color;
    }

    public String getTipo() { return tipo; }
    public char getColor() { return color; }

    @Override
    public String toString() {
        return color + tipo.substring(0, 1);
    }
}
