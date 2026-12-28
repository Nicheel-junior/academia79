package modelo;

public class Torre extends Pieza {

    public Torre(ColorPieza color) {
        super(color);
    }

    @Override
    public String getSimbolo() {
        return "\u265C";
    }

    @Override
    public boolean isValid(int filI, int filD, int colI, int colD, Tablero tablero) {
        boolean recta = (filI == filD) != (colI == colD);
        return recta && tablero.caminoLibre(filI, filD, colI, colD);
    }
}