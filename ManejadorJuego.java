package com.example.demo3;

public class ManejadorJuego {

    private Juego3Dados juego3Dados;
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador jugador3;
    private Jugador jugador4;
    private int numeroDeRondas;   // total de rondas
    private int turnoJugador;      // turno global (0 a 11 para 3 rondas x 4 jugadores)

    public ManejadorJuego() {
        numeroDeRondas = 3; // por defecto 3 rondas
        turnoJugador = 0;

        juego3Dados = new Juego3Dados();
        jugador1 = new Jugador("Mia");
        jugador2 = new Jugador("Wil");
        jugador3 = new Jugador("Diego");
        jugador4 = new Jugador("David");
    }

    public ManejadorJuego(int numeroDeRondas) {

        this.numeroDeRondas = numeroDeRondas;
        turnoJugador = 0;

        juego3Dados = new Juego3Dados();
        jugador1 = new Jugador("Mia");
        jugador2 = new Jugador("Wil");
        jugador3 = new Jugador("Diego");
        jugador4 = new Jugador("David");
    }

    // Juega un turno y retorna false si ya terminaron todas las rondas
    public boolean jugar() {
        if (turnoJugador / 4 >= numeroDeRondas) {
            return false; // todas las rondas completadas
        }

        int jugadorIndex = turnoJugador % 4;
        Jugador jugadorActual = obtenerJugadorPorIndex(jugadorIndex);

        juego3Dados.lanzar3Dados();
        jugadorActual.setPuntos(jugadorActual.getPuntos() + juego3Dados.suma3Dados());

        if (juego3Dados.gane()) {
            jugadorActual.incrementarRondasGanadas();
        }

        turnoJugador++;
        return true;
    }

    private Jugador obtenerJugadorPorIndex(int index) {
        switch (index) {
            case 0: return jugador1;
            case 1: return jugador2;
            case 2: return jugador3;
            case 3: return jugador4;
            default: return null;
        }
    }

    public int getRondaActual() {

        return turnoJugador / 4;
    }

    public void resetearRonda() {

        turnoJugador = 0;
    }

    public Jugador getGanador() {
        Jugador ganador = jugador1;

        // Primero comparar por puntos
        if (jugador2.getPuntos() > ganador.getPuntos()) {
            ganador = jugador2;
        } else if (jugador2.getPuntos() == ganador.getPuntos()) {
            // Desempate: quien tenga más rondas ganadas
            if (jugador2.getRondasGanadas() > ganador.getRondasGanadas()) {
                ganador = jugador2;
            }
        }

        if (jugador3.getPuntos() > ganador.getPuntos()) {
            ganador = jugador3;
        } else if (jugador3.getPuntos() == ganador.getPuntos()) {
            if (jugador3.getRondasGanadas() > ganador.getRondasGanadas()) {
                ganador = jugador3;
            }
        }

        if (jugador4.getPuntos() > ganador.getPuntos()) {
            ganador = jugador4;
        } else if (jugador4.getPuntos() == ganador.getPuntos()) {
            if (jugador4.getRondasGanadas() > ganador.getRondasGanadas()) {
                ganador = jugador4;
            }
        }

        return ganador;
    }

    // Getters
    public Juego3Dados getJuego3Dados() { return juego3Dados; }
    public Jugador getJugador1() { return jugador1; }
    public Jugador getJugador2() { return jugador2; }
    public Jugador getJugador3() { return jugador3; }
    public Jugador getJugador4() { return jugador4; }
}