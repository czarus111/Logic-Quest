package com.example.myapplication;

public class Chest {
    int roomIndex;
    boolean isLocked=true;
    int x;
    int y;
    GrayPuzzle puzzle=new GrayPuzzle();
    String reward ="piwo";
    public Chest(int roomIndex, int x, int y, GrayPuzzle puzzle, String reward){
        this.roomIndex=roomIndex;
        this.x=x;
        this.y=y;
        this.puzzle=puzzle;
        this.reward=reward;
    }
}
