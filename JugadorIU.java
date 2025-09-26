package com.example.demo3;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class JugadorIU extends VBox {
    private Jugador jugador;
    private Label nombreLabel;
    private Label puntosLabel;

    public JugadorIU(Jugador jugador){
        this.jugador=jugador;
        nombreLabel=new Label();
        puntosLabel=new Label();

        nombreLabel.setText(jugador.getNombre());
        puntosLabel.setText(jugador.getPuntos()+"");

        this.setSpacing(10);
        this.setStyle("-fx-alignment: center; -fx-padding:10; -fx-border-color: light gray; -fx-border-width:1; -fx-background-color: #430804;");
        nombreLabel.setStyle("-fx-font-size: 20px; -fx-font-weigth : bold; -fx-text-fill: white;");
        puntosLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: white ");
        this.getChildren().addAll(nombreLabel,puntosLabel);
    }
    public void addPuntos(int puntos){
        int suma=jugador.getPuntos()+puntos;
        jugador.setPuntos(suma);
        puntosLabel.setText(suma+"");
    }
    public void updatePuntos(int puntos){
        puntosLabel.setText(puntos +"");
    }
}
