package modelo;

public class Tablero {
    private final Pieza[][] casillas = new Pieza[8][8];

    public Tablero() {
        colocarPiezasIniciales();
    }

    private void colocarPiezasIniciales() {
        colocarFilaPrincipal(0, ColorPieza.NEGRA);
        colocarFilaPrincipal(7, ColorPieza.BLANCA);
        for (int col = 0; col < 8; col++) {
            casillas[1][col] = new Peon(ColorPieza.NEGRA);
            casillas[6][col] = new Peon(ColorPieza.BLANCA);
        }
    }

    private void colocarFilaPrincipal(int fila, ColorPieza color) {
        casillas[fila][0] = new Torre(color);
        casillas[fila][1] = new Caballo(color);
        casillas[fila][2] = new Alfil(color);
        casillas[fila][3] = new Dama(color);
        casillas[fila][4] = new Rey(color);
        casillas[fila][5] = new Alfil(color);
        casillas[fila][6] = new Caballo(color);
        casillas[fila][7] = new Torre(color);
    }

    public Pieza getPieza(int fila, int col) {
        return casillas[fila][col];
    }

    // true si no hay piezas entre el origen y el destino (sin contar esas dos casillas)
    public boolean caminoLibre(int filI, int filD, int colI, int colD) {
        int pasoFil = Integer.signum(filD - filI);
        int pasoCol = Integer.signum(colD - colI);
        int fila = filI + pasoFil;
        int col = colI + pasoCol;

        while (fila != filD || col != colD) {
            if (casillas[fila][col] != null) {
                return false;
            }
            fila += pasoFil;
            col += pasoCol;
        }
        return true;
    }

    // Intenta mover la pieza. Devuelve true si el movimiento se realizó
    public boolean mover(int filI, int filD, int colI, int colD) {
        Pieza pieza = casillas[filI][colI];
        if (pieza == null) {
            return false;
        }

        Pieza destino = casillas[filD][colD];
        if (destino != null && destino.getColor() == pieza.getColor()) {
            return false;
        }

        if (!pieza.isValid(filI, filD, colI, colD, this)) {
            return false;
        }

        casillas[filD][colD] = pieza;
        casillas[filI][colI] = null;
        return true;
    }
}