package academia79;

import vista.PantallaEtapa;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import modelo.Posiciones;

public class App extends Application {
    private Scene escena;
    private BorderPane pantallaPrincipal;

    @Override
    public void start(Stage stage) {
        pantallaPrincipal = crearPantallaPrincipal();
        escena = new Scene(pantallaPrincipal, 700, 780);
        stage.setTitle("Academia79");
        stage.setScene(escena);
        stage.show();
    }

    private BorderPane crearPantallaPrincipal() {
        // Título arriba y centrado
        Label titulo = new Label("Academia79");
        titulo.setStyle("-fx-font-size: 44px; -fx-font-weight: bold; -fx-text-fill: #3c5a3c;");
        BorderPane.setAlignment(titulo, Pos.CENTER);
        BorderPane.setMargin(titulo, new Insets(40, 0, 0, 0));

        // Un botón por etapa
     // Un botón por etapa
        Button btnApertura = crearBoton("Apertura");
        Button btnMedioJuego = crearBoton("Medio juego");
        Button btnFinal = crearBoton("Final");

        btnApertura.setOnAction(e -> abrirEtapa("Apertura", Posiciones.APERTURA));
        btnMedioJuego.setOnAction(e -> abrirEtapa("Medio juego", Posiciones.MEDIO_JUEGO));
        btnFinal.setOnAction(e -> abrirEtapa("Final", Posiciones.FINAL));

        VBox botones = new VBox(25, btnApertura, btnMedioJuego, btnFinal);
        botones.setAlignment(Pos.CENTER);

        BorderPane root = new BorderPane();
        root.setTop(titulo);
        root.setCenter(botones);
        root.setStyle("-fx-background-color: #f5f0e6;");
        return root;
    }

    // Cambia la pantalla actual por la de la etapa elegida
    private void abrirEtapa(String nombre, String posicion) {
        escena.setRoot(new PantallaEtapa(nombre, posicion, () -> escena.setRoot(pantallaPrincipal)));
    }

    private Button crearBoton(String texto) {
        Button boton = new Button(texto);
        boton.setPrefWidth(280);
        boton.setPrefHeight(70);
        boton.setStyle("-fx-background-color: #3c5a3c; -fx-text-fill: white;"
                + "-fx-font-size: 22px; -fx-font-weight: bold; -fx-background-radius: 12;");
        return boton;
    }

    public static void main(String[] args) {
        launch(args);
    }
}