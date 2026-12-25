package com.example.myapplication;
import java.util.Random;
public class GrayPuzzle {
    int decimal;
    String correctGray;
    String puzzleText;

    public GrayPuzzle(){
        generateGray();
    }
    void generateGray(){
        Random random = new Random();
        decimal=random.nextInt(16);
        int gray = decimal ^ (decimal >> 1);
        correctGray=String.format("%4s", Integer.toBinaryString(gray)).replace(' ','0');
   puzzleText="Skrzynia wyświetla liczbę "+decimal+". Podaj kod:";
    }

    public boolean checkAnswer(String input){
        if (input==null) return false;
        if (input.equals(correctGray)) return true;
        return false;
    }
}
