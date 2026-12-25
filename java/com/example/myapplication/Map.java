package com.example.myapplication;

import java.util.ArrayList;
import java.util.List;

public class Map {
    List<DoorConnection> doors = new ArrayList<>();
    List<Npc> npcs= new ArrayList<>();
    List<Chest> chests= new ArrayList<>();
    List<RestSpot> restSpots= new ArrayList<>();
    //1 - sciana, 0 - podloga, 2-drzwi otwarte, 3- skrzynka, 4 - drzwi na klucz,5 -npc,6- rest spot (free heal!1)
    int start [][]= new int[][]{
            {1, 1, 1, 1, 1, 2, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 3, 0, 0, 0, 5, 0, 0, 0, 3, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
    };
    int cross_key [][]= new int[][]{ //pokoj typu krzyz
            {1, 1, 1, 1, 1, 4, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2},
            {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 2, 1, 1, 1, 1, 1}
    };
    int left [][]= new int[][]{
            {1, 1, 1, 2, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 2},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
    };
    int right [][]= new int[][]{
            {1, 1, 1, 2, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {2, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
    };
    int top_chest [][]=new int[][]{
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 3, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 2, 1, 1, 1}
    };
    int top_npc [][]=new int[][]{
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 5, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 2, 1, 1, 1}
    };

    int corridor [][]=new int[][]{
            {1, 1, 2, 1, 1},
            {1, 0, 0, 0, 1},
            {1, 0, 0, 0, 1},
            {1, 0, 0, 0, 1},
            {1, 0, 0, 0, 1},
            {1, 0, 0, 0, 1},
            {1, 1, 2, 1, 1}
    };
    int boss_room1 [][]=new int[][]{ //naklpeanie bossa daje klucz
            {1,1,1,1,4,1,1,1,1},
            {1,0,0,0,5,0,0,0,1},
            {1,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,1},
            {1,1,1,1,2,1,1,1,1}
    };
    int boss_room2[][]=new int[][]{ //naklepanie bossa daje klucz
            {1,1,1,1,4,1,1,1,1},
            {1,0,0,0,5,0,0,0,1},
            {1,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,1},
            {1,2,1,1,1,1,1,2,1}
    };
    int two_out[][]= new int[][]{ //pokoj typu 2 wyjscia
            {1,2,1,1,1,1,1,2,1},
            {1,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,1},
            {1,1,1,1,2,1,1,1,1}
    };
    int corridor_chest[][]=new int[][]{
            {1,1,1,2,1,1,1},
            {1,0,0,0,0,0,1},
            {1,0,0,0,0,0,1},
            {1,0,0,3,0,0,1},
            {1,0,0,0,0,0,1},
            {1,0,0,0,0,0,1},
            {1,1,1,2,1,1,1}
    };
    int corridor_npc[][]=new int[][]{
            {1,1,1,2,1,1,1},
            {1,0,0,0,0,0,1},
            {1,0,0,0,0,0,1},
            {1,0,0,5,0,0,1},
            {1,0,0,0,0,0,1},
            {1,0,0,0,0,0,1},
            {1,1,1,2,1,1,1}
    };
    int sanctum [][]=new int[][]{ //jedno z ostatnich pomieszczen tuff przeciwnicy rest spot sklep i piwko w skrzynce
            {1,1,1,1,1,1,1,1,1,1,2,1,1,1,1,1,1,1,1,1,1},
            {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,0,5,6,3,0,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
            {1,1,1,1,1,1,1,1,1,1,2,1,1,1,1,1,1,1,1,1,1}
    };
    int finalboss [][]= new int[][]{
            {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
            {1,0,0,0,0,0,0,0,0,5,0,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
            {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1},
            {1,1,1,1,1,1,1,1,1,2,1,1,1,1,1,1,1,1,1}
    };
    int worldMap[][][] = {//mapa numery pomieszczen
            start,//0
            corridor,//1
            cross_key,//2
            left,//3
            top_npc,//4
            right,//5
            top_chest, //6
            boss_room1,//7
            two_out, //8
            corridor_npc, //9
            corridor_chest, //10
            boss_room2, //11
            sanctum, //12
            finalboss //13
    };
    int currentRoomIndex=0;
    public boolean isWalkable(int x, int y){
        int[][] currentRoom= worldMap[currentRoomIndex];
        if (y<0 || y>=currentRoom.length || x<0 || x>=currentRoom[0].length){
            return false;
        }
        int tile= currentRoom[y][x];
        return tile != 1 && tile != 3 && tile != 4 && tile != 5;
    }
    public int getTileType(int x, int y) {
        return worldMap[currentRoomIndex][y][x];
    }

    public void setTileType(int x, int y, int newType) {
        worldMap[currentRoomIndex][y][x] = newType;
    }

    public void setCurrentRoom(int roomIndex) {
        if (roomIndex >= 0 && roomIndex < worldMap.length) {
            currentRoomIndex = roomIndex;
        }
    }
    public int getCurrentRoomIndex() {
        return currentRoomIndex;
    }

    public int getCurrentRoomWidth() {
        return worldMap[currentRoomIndex][0].length;
    }

    public int getCurrentRoomHeight() {
        return worldMap[currentRoomIndex].length;
    }

    public DoorConnection getDoorAt(int roomIndex, int x, int y) {
        for (DoorConnection door : doors) {
            if (door.fromRoom == roomIndex && door.doorX == x && door.doorY == y) {
                return door;
            }
        }
        return null;
    }
    public Npc getNpcAt(int roomIndex, int x, int y) {
        for (Npc npc : npcs) {
            if (npc.roomIndex == roomIndex && npc.x == x && npc.y == y) {
                return npc;
            }
        }
            return null;
        }

        public Chest getChestAt(int roomIndex, int x, int y) {
        for (Chest chest : chests) {
            if (chest.roomIndex == roomIndex && chest.x == x && chest.y == y) {
                return chest;
            }
        }
            return null;
        }

        public RestSpot getRestSpotAt(int roomIndex, int x, int y) {
        for (RestSpot restSpot : restSpots) {
            if (restSpot.roomIndex == roomIndex && restSpot.x == x && restSpot.y == y) {
                return restSpot;
            }
        }
            return null;
        }

    public Map() {
        // 0 (start) <-> 1 (corridor)
        doors.add(new DoorConnection(0, 5, 0, 1, 2, 5));
        doors.add(new DoorConnection(1, 2, 6, 0, 5, 1));

        // 1 (corridor) <-> 2 (cross_key)
        doors.add(new DoorConnection(1, 2, 0, 2, 5, 3));
        doors.add(new DoorConnection(2, 5, 4, 1, 2, 1));

        // 2 (cross_key) <-> 3 (left)
        doors.add(new DoorConnection(2, 0, 2, 3, 5, 2));
        doors.add(new DoorConnection(3, 6, 2, 2, 1, 2));

        // 3 (left) <-> 4 (top_npc)
        doors.add(new DoorConnection(3, 3, 0, 4, 3, 5));
        doors.add(new DoorConnection(4, 3, 6, 3, 3, 1));

        // 2 (cross_key) <-> 5 (right) - drzwi po lewej w right sa na y=3
        doors.add(new DoorConnection(2, 10, 2, 5, 1, 3));
        doors.add(new DoorConnection(5, 0, 3, 2, 9, 2));

        // 5 (right) <-> 6 (top_chest)
        doors.add(new DoorConnection(5, 3, 0, 6, 3, 5));
        doors.add(new DoorConnection(6, 3, 6, 5, 3, 1));

        // 2 (cross_key, drzwi na klucz 4) <-> 7 (boss_room1)
        doors.add(new DoorConnection(2, 5, 0, 7, 4, 5));
        doors.add(new DoorConnection(7, 4, 6, 2, 5, 1));

        // 7 (boss_room1, drzwi na klucz 4) <-> 8 (two_out)
        doors.add(new DoorConnection(7, 4, 0, 8, 4, 5));
        doors.add(new DoorConnection(8, 4, 6, 7, 4, 1));

        // 8 (two_out, lewe wyjscie) <-> 9 (corridor_npc)
        doors.add(new DoorConnection(8, 1, 0, 9, 3, 5));
        doors.add(new DoorConnection(9, 3, 6, 8, 1, 1));

        // 8 (two_out, prawe wyjscie) <-> 10 (corridor_chest)
        doors.add(new DoorConnection(8, 7, 0, 10, 3, 5));
        doors.add(new DoorConnection(10, 3, 6, 8, 7, 1));

        // 9 (corridor_npc) <-> 11 (boss_room2, lewe wejscie)
        doors.add(new DoorConnection(9, 3, 0, 11, 1, 5));
        doors.add(new DoorConnection(11, 1, 6, 9, 3, 1));

        // 10 (corridor_chest) <-> 11 (boss_room2, prawe wejscie)
        doors.add(new DoorConnection(10, 3, 0, 11, 7, 5));
        doors.add(new DoorConnection(11, 7, 6, 10, 3, 1));

        // 11 (boss_room2, drzwi na klucz 4) <-> 12 (sanctum)
        doors.add(new DoorConnection(11, 4, 0, 12, 10, 7));
        doors.add(new DoorConnection(12, 10, 8, 11, 4, 1));

        // 12 (sanctum) <-> 13 (finalboss)
        doors.add(new DoorConnection(12, 10, 0, 13, 9, 6));
        doors.add(new DoorConnection(13, 9, 7, 12, 10, 1));

        chests.add(new Chest(0, 1, 3, new GrayPuzzle(), "piwo"));
        chests.add(new Chest(0, 9, 3, new GrayPuzzle(), "piwo"));
        chests.add(new Chest(6, 3, 1, new GrayPuzzle(),"magiczne piwo"));
        chests.add(new Chest(10, 3, 3, new GrayPuzzle(),"piwo"));
        chests.add(new Chest(12, 11, 2, new GrayPuzzle(),"piwo"));

        restSpots.add(new RestSpot(12, 10, 2)); // sanctum

        npcs.add(new Npc("kot Gabrys pg", 0, 5, 3));  // 0: start
        npcs.add(new Npc("student Libed", 4, 3, 3));  // 1: top_npc
        npcs.add(new Npc("boss1", 7, 4, 1));         // 2: boss_room1
        npcs.add(new Npc("NPC Korytarz", 9, 3, 3));   // 3: corridor_npc
        npcs.add(new Npc("boss2", 11, 4, 1));        // 4: boss_room2
        npcs.add(new Npc("Sklepikarz", 12, 9, 2));    // 5: sanctum
        npcs.add(new Npc("Final Boss", 13, 9, 1));    // 6: finalboss

        npcs.get(0).canJoinParty = true;
        npcs.get(0).message1 = "Witaj, nazywam się kot gabrys pg (pełna ksywka) i jestem kierownikiem tej uczelni. Niestety ETI, które pamiętasz już nie jest tym samym miejscem... 5 minut temu wybuchła epidemia ulogozy spowodowana wynikami z pierwszego kolokwium z układów logicznych. Wyniki były tak złe, aż los postanowił pokarać cały wydział! ";
        npcs.get(0).message2 = "Ale jest jeden sposób żeby to zakończyć - na końcu wydziału czeka na ciebie boss, a po drodze jego dwóch przydupasów - pokonaj ich, a przywrócisz pokój tej uczelni. Po drodze z pewnością się również napatoczysz na inne stwory. Skąd to wiem? Przecież jestem tutaj szefem, wiem wszystko! Podobno, aby otworzyć skrzynię należy podać wyświetlaną liczbę w kodzie Graya. Czytałem też w jakimś radzieckim podręczniku, że piwo to tak naprawdę lekarstwo i picie go jest WSKAZANE, kiedy jesteśmy chorzy albo ranni.";
        npcs.get(0).message3 = "Przjedźmy do rzeczy - musisz wypełnić przepowiednię - zgodnie z pierwszym sekretnym wydrukiem podręcznika do techniki cyfrowej wydawnictwa PG pojawi się wybraniec, który wyzwoli uczelnię od epidemii ulogozy. Nie wyglądasz na wybrańca, ale nie mamy żadnego innego wyboru, więc też się nadasz.";
        npcs.get(0).message4 = "Ale przed wyruszeniem w drogę należy zebrać drużynę. Co? Nie masz drużyny? xdddd co za obciach... W takim razie dołączę do ciebie i razem uratujemy świat.";
        npcs.get(0).message5="Po co ja ci jestem potrzebny? Każdy nowy członek zespołu zwiększa maksymalne HP oraz DMG. Swoją drogą nie da się przejść gry bez zebrania kompletnej drużyny. ";

        npcs.get(1).canJoinParty = true;
        npcs.get(1).message1 = "Podobno bez jedzenia człowiek może przetrwać tydzień, a bez picia tylko 1 dzień...";
        npcs.get(1).message2 = "Jeżeli dzisiaj się nie napiję alkoholu to UMRĘ!";
        npcs.get(1).message3 = "Błagam, zlituj się! Przynieś mi piwo!! Powinna się gdzieś w okolicy znajdować butelka MAGICZNEGO piwa... Obiecuję, zrobię cokolwiek zechcesz!!11";
        npcs.get(1).message4 = "O, dołączę do twojej drużyny i razem zwalczymy ulogozę! To właśnie od momentu wybuchu tej @#%$*! epidemii zniknął alkohol z całej uczelni!";

        npcs.get(2).message1 = "Państwo na konsultacje? Oglądanie prac?";
        npcs.get(3).message1 = "W obuwiu sportowym nie przejdziecie!";
        npcs.get(3).message1 = "...UJEMNE!!! GIŃ!";
        npcs.get(2).isBoss = true;
        npcs.get(4).isBoss = true;
        npcs.get(6).isBoss = true;
    }
}