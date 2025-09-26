package com.example.demo3;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    private ControlJuego3Dados controlJuego3Dados;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Juego 3 Dados");

        BorderPane root = createSceneStageTableto();
        Scene scene = new Scene(root, 800, 500);

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Usamos solo el tablero que ya maneja ControlJuego3Dados
    private BorderPane createSceneStageTableto() {
        controlJuego3Dados = new ControlJuego3Dados();
        return controlJuego3Dados.getTablero();
    }
}
