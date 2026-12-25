package com.example.myapplication;
import java.util.Random;

public class Controls {
    public boolean RET = false;
    boolean REON = false; // random encounter on
    Player player;
    Map map;
    Random random = new Random();

    public Controls(Player player, Map map) {
        this.player = player;
        this.map = map;
    }

    public boolean move(int dx, int dy) {
        RET = false; // random encounter triggered
        int targetX = player.getX() + dx;
        int targetY = player.getY() + dy;
        if (targetY >= 0 && targetY < map.getCurrentRoomHeight() && targetX >= 0 && targetX < map.getCurrentRoomWidth()) {
            if (map.getTileType(targetX, targetY) == 4 && player.hasKey1) {
                map.setTileType(targetX, targetY, 2);
            }
}
        if (map.isWalkable(targetX, targetY)) {
            player.setPosition(targetX, targetY);

            if (map.getTileType(targetX, targetY) == 2) {
                DoorConnection door = map.getDoorAt(map.getCurrentRoomIndex(), targetX, targetY);
                if (door != null) {
                    map.setCurrentRoom(door.toRoom);
                    player.setPosition(door.spawnX, door.spawnY);
                }
            } else if (REON && map.getTileType(targetX, targetY) == 0) {
                RET = checkForRE();
            }
            return true;
        }
        return false;
    }

    private boolean checkForRE() {
        int chance = random.nextInt(100);
        return chance < 20;
    }

    public boolean moveUp()    { return move(0, -1); }
    public boolean moveDown()  { return move(0, 1);  }
    public boolean moveLeft()  { return move(-1, 0); }
    public boolean moveRight() { return move(1, 0);  }

    public Player getPlayer() { return player; }
    public Map getMap() { return map; }
}