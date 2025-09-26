package com.example.demo3;

public class Juego3Dados {
    private Dado dado1;
    private Dado dado2;
    private Dado dado3;

    public Juego3Dados() {
        dado1 = new Dado();
        dado2 = new Dado();
        dado3 = new Dado();
    }

    public void lanzar3Dados() {
        dado1.lanzar();
        dado2.lanzar();
        dado3.lanzar();
    }

    public boolean sonLos3Iguales() {
        if (dado1.getCaraActual() == dado2.getCaraActual() && dado1.getCaraActual() == dado3.getCaraActual()) {
            return true;
        } else {
            return false;
        }
    }

    public int[] getValores() {//retorna el valor de cada dado
        return new int[]{dado1.getCaraActual(), dado2.getCaraActual(), dado3.getCaraActual()};
    }

    public int suma3Dados() {
        return dado1.getCaraActual() + dado2.getCaraActual() + dado3.getCaraActual();
    }

    public boolean ganador() {
        return sonLos3Iguales() || suma3Dados() > 14;
    }

    public void jugar() {
        lanzar3Dados();
        System.out.println(dado1);
        System.out.println(dado3);
        System.out.println(dado2);
    }
    public int getValorDado1(){
        return dado1.getCaraActual();
    }
    public int getValorDado2(){
        return dado2.getCaraActual();
    }
    public int getValorDado3(){
        return dado3.getCaraActual();
    }

    public boolean misDados() {
        return sonLos3Iguales();
    }
    public boolean gane() {
        return ganador();
    }
}
