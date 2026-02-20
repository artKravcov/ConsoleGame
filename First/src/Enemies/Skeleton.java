package Enemies;

public class Skeleton implements Enemy {
    int skeletonHP = 150;
    int skeletonDMG = 10;
    @Override
    public void attack() {

    }

    @Override
    public int getEnemyHP() {
        return skeletonHP;
    }

    @Override
    public int getEnemyDMG() {
        return skeletonDMG;
    }
}
