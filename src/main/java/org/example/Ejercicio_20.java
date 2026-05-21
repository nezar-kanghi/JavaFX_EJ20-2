package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Ejercicio_20 extends Application {

    @Override
    public void start(Stage stage) {

        Button btnAlerta = new Button("Mostrar alerta");

        btnAlerta.setOnAction(event -> {
            // Alert es el diálogo de JavaFX, INFORMATION es el tipo (también hay WARNING, ERROR, CONFIRMATION)
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Alerta");
            alerta.setHeaderText("Título del mensaje");
            alerta.setContentText("¡Esto es un mensaje de alerta!");

            // showAndWait() bloquea la ventana principal hasta que cierras la alerta
            alerta.showAndWait();
        });

        VBox layout = new VBox(10);
        layout.getChildren().add(btnAlerta);

        Scene scene = new Scene(layout, 250, 100);
        stage.setTitle("Ejercicio 20");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}