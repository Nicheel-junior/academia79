package modelo;

public abstract class Pieza {
    private final ColorPieza color;

    public Pieza(ColorPieza color) {
        this.color = color;
    }

    public ColorPieza getColor() {
        return color;
    }

    public abstract String getSimbolo();

    public abstract boolean isValid(int filI, int filD, int colI, int colD, Tablero tablero);
}