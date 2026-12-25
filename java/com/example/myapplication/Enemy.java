package com.example.myapplication;
import java.util.Random;
public class Enemy {
   static Random random=new Random();
    String name;
    int maxHp;
    int currentHp;
    int ATK;
    int expReward;
    public Enemy(String name,int maxHp, int currentHp, int ATK, int expReward){
        this.name=name;
        this.maxHp=maxHp;
        this.currentHp=currentHp;
        this.ATK=ATK;
        this.expReward=expReward;
    }
    public static Enemy getEnemy(){
        int enemyType=random.nextInt(3);
        if (enemyType==0) {
            return new Enemy("Przerzutnik D-upy",30,30,10,20);
        }
        else if(enemyType==1){
            return new Enemy("Zadanie z windą w czterokondygnacyjnym budynku", 20, 20, 15, 15);
        }
        else//enemyType==2
            return new Enemy("Opętany licznik", 20, 20, 15, 15);
    }
}
