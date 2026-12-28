package modelo;

public class Dama extends Pieza {

    public Dama(ColorPieza color) {
        super(color);
    }

    @Override
    public String getSimbolo() {
        return "\u265B";
    }

    @Override
    public boolean isValid(int filI, int filD, int colI, int colD, Tablero tablero) {
        boolean recta = (filI == filD) != (colI == colD);
        boolean diagonal = filI != filD && Math.abs(filD - filI) == Math.abs(colD - colI);
        return (recta || diagonal) && tablero.caminoLibre(filI, filD, colI, colD);
    }
}