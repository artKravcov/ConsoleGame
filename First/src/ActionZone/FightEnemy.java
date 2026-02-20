package ActionZone;

import MainGame.*;

public class FightEnemy extends Thread{
    static double AS = Game.hero.getHeroAS();
    public void run(){
        try {
            Thread.sleep((long) (AS*1000*10));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    public static void fight(){
        System.out.println("Start of fight");
        Thread enemy = new Thread();
        enemy.run();
    }
}
