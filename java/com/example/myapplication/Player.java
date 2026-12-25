package com.example.myapplication;

public class Player {
    String name;
    int maxHP;
    int currentHP;
    int ATK;
    int lvl;
    int currentExp;
    int to_the_next_level;
    int x;
    int y;
    boolean hasMagicBeer=false;
    int beerCount=0;//ilosc potionow
    boolean hasKey1=false;
    public Player(String name, int startX, int startY,int ATK){
        this.name=name;
        x=startX;
        y=startY;
        maxHP=100;
        currentHP=100;
        lvl=1;
        currentExp=0;
        to_the_next_level=100;
        this.ATK=ATK;
    }

    public int getX(){ return x;}
    public int getY(){ return y;}

    public void setPosition(int newX, int newY){
        x=newX;
        y=newY;
    }

}
