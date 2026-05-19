package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        Label etiqueta = new Label("Texto original");
        Button boton   = new Button("Cambiar texto");

        boton.setOnAction(event -> {
            if (etiqueta.getText().equals("Texto original")) {
                etiqueta.setText("Texto cambiado");
            } else {
                etiqueta.setText("Texto original");
            }
        });

        VBox vbox = new VBox(15, etiqueta, boton);
        vbox.setStyle("-fx-padding: 20; -fx-alignment: center;");
        stage.setScene(new Scene(vbox, 300, 150));
        stage.setTitle("Cambiar etiqueta");
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}