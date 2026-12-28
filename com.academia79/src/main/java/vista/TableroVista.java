package vista;

import modelo.ColorPieza;
import modelo.Pieza;
import modelo.Tablero;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class TableroVista extends GridPane {
    private static final int TAM = 70;

    private final Tablero tablero;
    private final Label etiquetaTurno;
    private int filaSel = -1;   // -1 significa "ninguna casilla seleccionada"
    private int colSel = -1;

    public TableroVista(Tablero tablero, Label etiquetaTurno) {
        this.tablero = tablero;
        this.etiquetaTurno = etiquetaTurno;
        setAlignment(Pos.CENTER);
        dibujar();
    }

    private String textoTurno() {
        if (tablero.getTurno() == ColorPieza.BLANCA) {
            return "Turno: Blancas";
        } else {
            return "Turno: Negras";
        }
    }

    public void dibujar() {
        getChildren().clear();
        etiquetaTurno.setText(textoTurno());

        for (int f = 0; f < 8; f++) {
            for (int c = 0; c < 8; c++) {
                final int fila = f;
                final int col = c;

                Pieza pieza = tablero.getPieza(fila, col);
                boolean destinoPosible = filaSel != -1
                        && tablero.movimientoPermitido(filaSel, fila, colSel, col);

                StackPane casilla = new StackPane();

                Rectangle fondo = new Rectangle(TAM, TAM);
                if (fila == filaSel && col == colSel) {
                    fondo.setFill(Color.web("#f7ec6e"));      // casilla seleccionada
                } else if (destinoPosible && pieza != null) {
                    fondo.setFill(Color.web("#e57373"));      // captura posible
                } else if ((fila + col) % 2 == 0) {
                    fondo.setFill(Color.web("#f0d9b5"));      // casilla clara
                } else {
                    fondo.setFill(Color.web("#b58863"));      // casilla oscura
                }
                casilla.getChildren().add(fondo);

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

                if (destinoPosible && pieza == null) {
                    Circle punto = new Circle(12);
                    punto.setFill(Color.web("#3c5a3c", 0.6));   // punto verde semitransparente
                    casilla.getChildren().add(punto);
                }

                casilla.setOnMouseClicked(e -> clicEnCasilla(fila, col));
                add(casilla, col, fila);   // add(nodo, columna, fila)
            }
        }
    }

    private void clicEnCasilla(int fila, int col) {
        Pieza clicada = tablero.getPieza(fila, col);
        boolean esPiezaDelTurno = clicada != null && clicada.getColor() == tablero.getTurno();

        // Sin selección: solo se puede seleccionar una pieza del color que tiene el turno
        if (filaSel == -1) {
            if (esPiezaDelTurno) {
                filaSel = fila;
                colSel = col;
            }
            dibujar();
            return;
        }

        // Clic en la misma casilla: quita la selección
        if (fila == filaSel && col == colSel) {
            filaSel = -1;
            colSel = -1;
            dibujar();
            return;
        }

        // Clic en otra pieza propia: cambia la selección
        if (esPiezaDelTurno) {
            filaSel = fila;
            colSel = col;
            dibujar();
            return;
        }

        // En cualquier otro caso: intenta mover
        boolean movio = tablero.mover(filaSel, fila, colSel, col);
        filaSel = -1;
        colSel = -1;
        dibujar();
        if (!movio) {
            etiquetaTurno.setText("Movimiento no válido. " + textoTurno());
        }
    }
}