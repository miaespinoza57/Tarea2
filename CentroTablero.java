package com.example.demo3;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CentroTablero extends VBox {

    private Juego3Dados juego3Dados;
    private DadoUI dadoUI1;
    private DadoUI dadoUI2;
    private DadoUI dadoUI3;
    private Button lanzar;
    private Label ganador; // nuevo label para mostrar al ganador

    public CentroTablero(Juego3Dados Juego3Dados){
        HBox main = new HBox();
        VBox footer = new VBox(); // cambiamos a VBox para apilar botón y label

        this.juego3Dados = Juego3Dados;
        dadoUI1 = new DadoUI();
        dadoUI2 = new DadoUI();
        dadoUI3 = new DadoUI();
        lanzar = new Button("Lanzar");

        lanzar.setStyle(
                "-fx-background-color: #660000;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;"
        );

        lanzar.setOnMouseClicked(e -> {
            juego3Dados.lanzar3Dados();
            dadoUI1.cambiarEMOJIS(juego3Dados.getValorDado1());
            dadoUI2.cambiarEMOJIS(juego3Dados.getValorDado2());
            dadoUI3.cambiarEMOJIS(juego3Dados.getValorDado3());
        });

        main.getChildren().addAll(dadoUI1, dadoUI2, dadoUI3);
        main.setAlignment(Pos.CENTER);

        ganador = new Label(); // inicializamos vacío
        footer.setSpacing(30);
        footer.getChildren().addAll(lanzar, ganador);
        footer.setAlignment(Pos.CENTER);

        this.getChildren().addAll(main, footer);
    }

    public Button getLanzar() {
        return lanzar;
    }
    public DadoUI getDadoUI1() { return dadoUI1; }
    public DadoUI getDadoUI2() { return dadoUI2; }
    public DadoUI getDadoUI3() { return dadoUI3; }

    public void mostrarGanador(String nombreGanador) {
        ganador.setText("Ganador: " + nombreGanador);
        ganador.setStyle("-fx-font-size: 20px; -fx-font-weigth : bold; -fx-text-fill: black;");
    }
}
