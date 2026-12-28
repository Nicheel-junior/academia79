package vista;

import modelo.Tablero;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class PantallaEtapa extends BorderPane {

    public PantallaEtapa(String etapa, String posicion, Runnable alVolver) {
        // Arriba: título de la etapa y, debajo, de quién es el turno
        Label titulo = new Label(etapa);
        titulo.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: #3c5a3c;");

        Label etiquetaTurno = new Label();
        etiquetaTurno.setStyle("-fx-font-size: 18px; -fx-text-fill: #444444;");

        VBox cabecera = new VBox(5, titulo, etiquetaTurno);
        cabecera.setAlignment(Pos.CENTER);
        cabecera.setPadding(new Insets(20, 0, 10, 0));
        setTop(cabecera);

        // Centro: el tablero con la posición de esta etapa
        setCenter(new TableroVista(new Tablero(posicion), etiquetaTurno));

        // Abajo: botón Volver
        Button volver = new Button("Volver");
        volver.setStyle("-fx-background-color: #3c5a3c; -fx-text-fill: white;"
                + "-fx-font-size: 16px; -fx-background-radius: 8;");
        volver.setOnAction(e -> alVolver.run());
        BorderPane.setAlignment(volver, Pos.CENTER);
        BorderPane.setMargin(volver, new Insets(10, 0, 20, 0));
        setBottom(volver);

        setStyle("-fx-background-color: #f5f0e6;");
    }
}