package vista;

import modelo.Tablero;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;

public class PantallaEtapa extends BorderPane {

    public PantallaEtapa(String etapa, Runnable alVolver) {
        // Arriba: título centrado
        Label titulo = new Label(etapa);
        titulo.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: #3c5a3c;");
        BorderPane.setAlignment(titulo, Pos.CENTER);
        BorderPane.setMargin(titulo, new Insets(20, 0, 10, 0));
        setTop(titulo);

        // Centro: el tablero
        setCenter(new TableroVista(new Tablero()));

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