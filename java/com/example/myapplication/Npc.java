package com.example.myapplication;

public class Npc {
    String name;
    int roomIndex;
    int x;
    int y;

    boolean isBoss=false;
    boolean canJoinParty=false;
    boolean hasJoined;
    String message1="tekst";
    String message2="-";//jak npc ma dluzsza kwestie jak kot gabrys pg, gra sprawdza czy wiadomosc ma wartosc "-", jezeli nie to sie przeklikuje, a jezeli tak to konczy dialog
    String message3="-";
    String message4="-";
    String message5="-";
    String deathMsg="-"; //po pokonaniu bossa boss cos moze powiedziex
String message6="-";
    public Npc(String name, int roomIndex, int x, int y){
        this.name=name;
        this.roomIndex=roomIndex;
        this.x=x;
        this.y=y;
    }
}
