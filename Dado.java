package com.example.demo3;

import java.util.Random;

/**
 * lógica de un dado individual.
 *
 * @author (Mia Espinoza)
 * @version (1.2)
 */
public class Dado
{
    private int caras;
    private String colorDado;
    private String ColorPuntos;
    private int caraActual;

    public Dado(){
        caras=6;
        lanzar();
    }
    public Dado(int cantidadCaras){
        caras=cantidadCaras;
        lanzar();
    }
    public int lanzar(){
        Random rmd=new Random();
        caraActual=rmd.nextInt(6)+1;
        return caraActual;
    }
    public int getCaraActual(){
        return caraActual;
    }
    public String toString(){
        return ("Dado: " + caraActual);
    }
}