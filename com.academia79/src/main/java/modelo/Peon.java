package modelo;

public class Peon extends Pieza {

    public Peon(ColorPieza color) {
        super(color);
    }

    @Override
    public String getSimbolo() {
        return "\u265F";
    }

    @Override
    public boolean isValid(int filI, int filD, int colI, int colD, Tablero tablero) {
        int direccion;
        int filaInicial;
        if (getColor() == ColorPieza.BLANCA) {
            direccion = -1;      // las blancas suben (de la fila 6 hacia la 0)
            filaInicial = 6;
        } else {
            direccion = 1;       // las negras bajan (de la fila 1 hacia la 7)
            filaInicial = 1;
        }

        int difFil = filD - filI;
        int difCol = Math.abs(colD - colI);
        Pieza destino = tablero.getPieza(filD, colD);

        // Avanzar recto: el destino debe estar vacío
        if (difCol == 0 && destino == null) {
            if (difFil == direccion) {
                return true;
            }
            if (difFil == 2 * direccion && filI == filaInicial
                    && tablero.getPieza(filI + direccion, colI) == null) {
                return true;
            }
        }

        // Capturar en diagonal: debe haber una pieza en el destino
        if (difCol == 1 && difFil == direccion && destino != null) {
            return true;
        }

        return false;
    }
}