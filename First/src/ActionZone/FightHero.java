package ActionZone;

import Enemies.Enemy;
import Enemies.Slime;
import MainGame.Game;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FightHero extends KeyAdapter {
    static double AS = Game.hero.getHeroAS();
    public static boolean InGame;
    static boolean enemyAlive = false;
    static int HP;
    static Enemy enemy;

    public static void fight() {
        InGame = true;
        System.out.println("Start of fight");
        while(InGame){
            if(!enemyAlive){
                enemy = new Slime();
                enemyAlive = true;
                HP = enemy.getEnemyHP();
            }
            try {
                Thread.sleep((long) (AS*1000));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            HP -= Game.hero.getHeroDMG();
            System.out.println(HP);
            if(HP <= 0){
                System.out.println("enemy dead");
                enemyAlive = false;
            }
        }
    }
    public void keyPressed(KeyEvent e){
        super.keyPressed(e);
        int key = e.getExtendedKeyCode();
        if(key == KeyEvent.VK_ENTER){
            InGame = false;
        }
    }

}
