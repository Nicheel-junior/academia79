package modelo;

public class Caballo extends Pieza {

    public Caballo(ColorPieza color) {
        super(color);
    }

    @Override
    public String getSimbolo() {
        return "\u265E";
    }

    @Override
    public boolean isValid(int filI, int filD, int colI, int colD, Tablero tablero) {
        int difFil = Math.abs(filD - filI);
        int difCol = Math.abs(colD - colI);
        return (difFil == 1 && difCol == 2) || (difFil == 2 && difCol == 1);
    }
}