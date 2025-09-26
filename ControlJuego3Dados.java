package com.example.demo3;

import javafx.scene.control.Label;

public class ControlJuego3Dados {

    private ManejadorJuego manejadorJuego;
    private Tablero tablero;
    private Label ganador;
    public ControlJuego3Dados() {
        manejadorJuego = new ManejadorJuego();
        tablero = new Tablero(
                manejadorJuego.getJugador1(),
                manejadorJuego.getJugador2(),
                manejadorJuego.getJugador3(),
                manejadorJuego.getJugador4(),
                manejadorJuego.getJuego3Dados()
        );

        // Listener del botón "Lanzar" del CentroTablero
        tablero.getCentroTablero().getLanzar().setOnMouseClicked(event -> {
            boolean sigue = manejadorJuego.jugar(); // avanza un jugador
            actualizarUI();

            if (!sigue) {
                tablero.getCentroTablero().mostrarGanador(manejadorJuego.getGanador().getNombre());
                tablero.getCentroTablero().getLanzar().setDisable(true); // desactiva botón

            }

        });
    }

    private void actualizarUI() {
        // Actualiza puntos
        tablero.getJugadorUI1().updatePuntos(manejadorJuego.getJugador1().getPuntos());
        tablero.getJugadorUI2().updatePuntos(manejadorJuego.getJugador2().getPuntos());
        tablero.getJugadorUI3().updatePuntos(manejadorJuego.getJugador3().getPuntos());
        tablero.getJugadorUI4().updatePuntos(manejadorJuego.getJugador4().getPuntos());

        // Actualiza los dados visualmente
        tablero.getCentroTablero().getDadoUI1().cambiarEMOJIS(manejadorJuego.getJuego3Dados().getValorDado1());
        tablero.getCentroTablero().getDadoUI2().cambiarEMOJIS(manejadorJuego.getJuego3Dados().getValorDado2());
        tablero.getCentroTablero().getDadoUI3().cambiarEMOJIS(manejadorJuego.getJuego3Dados().getValorDado3());
    }

    public Tablero getTablero() {
        return tablero;
    }
}
