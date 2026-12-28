package modelo;

public class Rey extends Pieza {

    public Rey(ColorPieza color) {
        super(color);
    }

    @Override
    public String getSimbolo() {
        return "\u265A";
    }

    @Override
    public boolean isValid(int filI, int filD, int colI, int colD, Tablero tablero) {
        int difFil = Math.abs(filD - filI);
        int difCol = Math.abs(colD - colI);
        return difFil <= 1 && difCol <= 1 && (difFil + difCol) > 0;
    }
}