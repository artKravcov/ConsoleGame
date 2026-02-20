package Enemies;

public class Slime implements Enemy {
    int slimeHP = 50;
    int slimeDMG = 4;
    @Override
    public void attack() {

    }

    public int getEnemyHP() {
        return slimeHP;
    }

    public int getEnemyDMG() {
        return slimeDMG;
    }
}
