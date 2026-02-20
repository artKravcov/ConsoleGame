package Enemies;

public class Zombie implements Enemy {
    int zombieHP = 100;
    int zombieDMG = 6;
    @Override
    public void attack() {

    }
    public int getEnemyHP() {
        return zombieHP;
    }

    public int getEnemyDMG() {
        return zombieDMG;
    }
}
