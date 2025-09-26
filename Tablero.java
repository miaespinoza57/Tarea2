package com.example.demo3;

import javafx.scene.layout.BorderPane;

public class Tablero extends BorderPane {
    private JugadorIU ui1;
    private JugadorIU ui2;
    private JugadorIU ui3;
    private JugadorIU ui4;
    Juego3Dados Juego3Dados;
    private CentroTablero centroTablero;

    public Tablero(Jugador j1,Jugador j2,Jugador j3,Jugador j4, Juego3Dados juego){
        this.Juego3Dados = juego;
        centroTablero=new CentroTablero(juego);
        ui1 = new JugadorIU(j1);
        ui2 = new JugadorIU(j2);
        ui3 = new JugadorIU(j3);
        ui4 = new JugadorIU(j4);

        this.setCenter(centroTablero);

        this.setTop(ui1);
        this.setBottom(ui2);
        this.setLeft(ui3);
        this.setRight(ui4);
        this.setCenter(centroTablero);

    }
    public JugadorIU getJugadorUI1() {
        return ui1;
    }
    public JugadorIU getJugadorUI2() {
        return ui2;
    }
    public JugadorIU getJugadorUI3() {
        return ui3;
    }
    public JugadorIU getJugadorUI4() {
        return ui4;
    }
    public CentroTablero getCentroTablero(){
        return centroTablero;
    }
}
