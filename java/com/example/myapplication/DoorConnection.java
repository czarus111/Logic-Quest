package com.example.myapplication;

public class DoorConnection {
    int fromRoom;//skad
    int doorX;//gdzie sa drzwi
    int doorY;
    int toRoom; //dokad
    int spawnX; //gdzie sie pojawimy w kolejnym pokoju
    int spawnY;
    public DoorConnection(int fromRoom, int doorX, int doorY, int toRoom, int spawnX, int spawnY){
        this.fromRoom=fromRoom;
        this.doorX=doorX;
        this.doorY=doorY;
        this.toRoom=toRoom;
        this.spawnX=spawnX;
        this.spawnY=spawnY;

    }
}
