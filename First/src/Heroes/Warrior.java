package Heroes;
import Items.*;
public class Warrior extends Hero {
    Swords heroWeapon = Swords.WOODEN_SWORD;
    Armour heroArmourSet = Armour.NONE;
    Shields heroShield = Shields.WOODEN_SHIELD;
    int heroLVL = 1;
    int heroXP = 0;
    int heroNeedXP = 100;
    int agility = 0;
    int strength = 0;
    int vitality = 0;
    int intelligence = 0;
    int heroHP = 100 + heroArmourSet.getHP() + vitality*10;
    int heroDMG = 5 + heroWeapon.getDamage() + strength;
    int heroArmour = heroShield.getArmour();
    double heroAS = 1 - agility;
    @Override
    public String toString() {
        return "HP - "+ heroHP + "\n" + "DMG per attack - " + heroDMG + "\n" + "Armour - " + heroArmour;
    }

    public Swords getHeroWeapon() {
        return heroWeapon;
    }

    public Armour getHeroArmourSet() {
        return heroArmourSet;
    }

    public Shields getHeroShield() {
        return heroShield;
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
