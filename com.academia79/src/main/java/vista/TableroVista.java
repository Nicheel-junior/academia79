package vista;

import modelo.ColorPieza;
import modelo.Pieza;
import modelo.Tablero;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class TableroVista extends GridPane {
    private static final int TAM = 70;

    private final Tablero tablero;
    private int filaSel = -1;   // -1 significa "ninguna casilla seleccionada"
    private int colSel = -1;

    public TableroVista(Tablero tablero) {
        this.tablero = tablero;
        setAlignment(Pos.CENTER);
        dibujar();
    }

    public void dibujar() {
        getChildren().clear();

        for (int f = 0; f < 8; f++) {
            for (int c = 0; c < 8; c++) {
                final int fila = f;
                final int col = c;

                StackPane casilla = new StackPane();

                Rectangle fondo = new Rectangle(TAM, TAM);
                if (fila == filaSel && col == colSel) {
                    fondo.setFill(Color.web("#f7ec6e"));      // casilla seleccionada
                } else if ((fila + col) % 2 == 0) {
                    fondo.setFill(Color.web("#f0d9b5"));      // casilla clara
                } else {
                    fondo.setFill(Color.web("#b58863"));      // casilla oscura
                }
                casilla.getChildren().add(fondo);

                Pieza pieza = tablero.getPieza(fila, col);
                if (pieza != null) {
                    Text simbolo = new Text(pieza.getSimbolo());
                    simbolo.setFont(Font.font(48));
                    if (pieza.getColor() == ColorPieza.BLANCA) {
                        simbolo.setFill(Color.WHITE);
                        simbolo.setStroke(Color.BLACK);
                        simbolo.setStrokeWidth(1);
                    } else {
                        simbolo.setFill(Color.BLACK);
                    }
                    casilla.getChildren().add(simbolo);
                }

                casilla.setOnMouseClicked(e -> clicEnCasilla(fila, col));
                add(casilla, col, fila);   // add(nodo, columna, fila)
            }
        }
    }

    private void clicEnCasilla(int fila, int col) {
        Pieza clicada = tablero.getPieza(fila, col);

        if (filaSel == -1) {
            // Primer clic: solo selecciona si hay una pieza
            if (clicada != null) {
                filaSel = fila;
                colSel = col;
            }
        } else {
            Pieza seleccionada = tablero.getPieza(filaSel, colSel);

            if (clicada != null && clicada.getColor() == seleccionada.getColor()) {
                // Clic en otra pieza del mismo color: cambia la selección
                filaSel = fila;
                colSel = col;
            } else {
                // Segundo clic: intenta mover (origen = selección, destino = clic)
                tablero.mover(filaSel, fila, colSel, col);
                filaSel = -1;
                colSel = -1;
            }
        }
        dibujar();
    }
}