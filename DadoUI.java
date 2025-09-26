package com.example.demo3;

import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class DadoUI extends Label{
    public final int EMOJI_DADO=9855;
    public DadoUI(){
        Font font =new Font ("Arial",150);
        String emoji=new String(Character.toChars(EMOJI_DADO + 1));
        setText(emoji);
        setFont(font);
        setTextFill(Color.DARKRED);
    }
    public void cambiarEMOJIS(int valor){
        String emoji =new String(Character.toChars(EMOJI_DADO + valor));
        setText(emoji);
    }

}
