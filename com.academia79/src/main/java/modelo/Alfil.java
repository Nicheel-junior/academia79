package modelo;

public class Alfil extends Pieza {

    public Alfil(ColorPieza color) {
        super(color);
    }

    @Override
    public String getSimbolo() {
        return "\u265D";
    }

    @Override
    public boolean isValid(int filI, int filD, int colI, int colD, Tablero tablero) {
        boolean diagonal = filI != filD && Math.abs(filD - filI) == Math.abs(colD - colI);
        return diagonal && tablero.caminoLibre(filI, filD, colI, colD);
    }
}