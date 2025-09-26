package com.example.demo3;

public class Jugador {
    private String nombre;
    private int puntos;
    private int rondasGanadas;

    public Jugador(String nombre){
        this.nombre = nombre;

    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public String getNombre(){
        return nombre;
    }
    public int getPuntos(){
        return puntos;
    }
    public void setPuntos(int puntos){
        this.puntos=puntos;
    }
    public int getRondasGanadas(){
        return rondasGanadas;
    }
    public void setRondasGanadas(int rondasGanadas){
        this.rondasGanadas=rondasGanadas;
    }

    public void incrementarRondasGanadas() {
        this.rondasGanadas++;
    }
}
