package modelo;

public class Tablero {
    private final Pieza[][] casillas = new Pieza[8][8];
    private ColorPieza turno = ColorPieza.BLANCA;

    // Tablero con la posición inicial
    public Tablero() {
        this(Posiciones.APERTURA);
    }

    // Tablero con la posición que le indiques
    public Tablero(String posicion) {
        cargarPosicion(posicion);
    }

    private void cargarPosicion(String posicion) {
        String[] filas = posicion.split("/");
        for (int fila = 0; fila < 8; fila++) {
            int col = 0;
            for (int i = 0; i < filas[fila].length(); i++) {
                char letra = filas[fila].charAt(i);
                if (Character.isDigit(letra)) {
                    col += Character.getNumericValue(letra);   // casillas vacías
                } else {
                    casillas[fila][col] = crearPieza(letra);
                    col++;
                }
            }
        }
    }

    private Pieza crearPieza(char letra) {
        ColorPieza color;
        if (Character.isUpperCase(letra)) {
            color = ColorPieza.BLANCA;
        } else {
            color = ColorPieza.NEGRA;
        }

        switch (Character.toLowerCase(letra)) {
            case 'p': return new Peon(color);
            case 'r': return new Torre(color);
            case 'n': return new Caballo(color);
            case 'b': return new Alfil(color);
            case 'q': return new Dama(color);
            case 'k': return new Rey(color);
            default:  return null;
        }
    }

    public Pieza getPieza(int fila, int col) {
        return casillas[fila][col];
    }

    public ColorPieza getTurno() {
        return turno;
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

    // Revisa si el movimiento se puede hacer, pero SIN moverlo
    public boolean movimientoPermitido(int filI, int filD, int colI, int colD) {
        Pieza pieza = casillas[filI][colI];
        if (pieza == null) {
            return false;
        }
        if (pieza.getColor() != turno) {
            return false;
        }

        Pieza destino = casillas[filD][colD];
        if (destino != null && destino.getColor() == pieza.getColor()) {
            return false;
        }

        return pieza.isValid(filI, filD, colI, colD, this);
    }

    // Mueve la pieza si es permitido y cambia el turno. Devuelve true si se movió
    public boolean mover(int filI, int filD, int colI, int colD) {
        if (!movimientoPermitido(filI, filD, colI, colD)) {
            return false;
        }

        casillas[filD][colD] = casillas[filI][colI];
        casillas[filI][colI] = null;

        if (turno == ColorPieza.BLANCA) {
            turno = ColorPieza.NEGRA;
        } else {
            turno = ColorPieza.BLANCA;
        }
        return true;
    }
}