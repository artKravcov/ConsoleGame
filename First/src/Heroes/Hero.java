package Heroes;

import Items.Armour;
import Items.Axes;
import Items.Shields;

public class Hero {
    int heroLVL = 1;
    int heroXP = 0;
    int heroNeedXP = 100;
    int agility = 0;
    int strength = 0;
    int vitality = 0;
    int intelligence = 0;
    int heroHP = 100;
    int heroDMG = 5;
    int heroArmour = 0;
    double heroAS = 1;
    @Override
    public String toString() {
        return "HP - "+ heroHP + "\n" + "DMG per attack - " + heroDMG + "\n" + "Armour - " + heroArmour;
    }
    public int getHeroLVL() {
        return heroLVL;
    }

    public int getHeroXP() {
        return heroXP;
    }

    public int getHeroNeedXP() {
        return heroNeedXP;
    }

    public int getAgility() {
        return agility;
    }

    public int getStrength() {
        return strength;
    }

    public int getVitality() {
        return vitality;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public int getHeroHP() {
        return heroHP;
    }

    public int getHeroDMG() {
        return heroDMG;
    }

    public int getHeroArmour() {
        return heroArmour;
    }

    public double getHeroAS() {
        return heroAS;
    }
}

