package MainGame;

import ActionZone.*;
import Heroes.*;
import java.util.Scanner;
public class Game {
    static Scanner sc = new Scanner(System.in);
    public static Hero hero;
    static void gameStart(){
        boolean inGame = true;
        int choose;
        System.out.println("Choose you character:\n1)Warrior\n2)Berserker\n3)Paladin");
        choose = sc.nextInt();
        switch(choose){
            case 2 -> hero = new Berserker();
            case 3 -> hero = new Paladin();
            default -> hero = new Warrior();
        }
        while(inGame){
            ShopAction.money += 100;
            System.out.println("What do you want\n1)Shop\n2)Fight\n3)Info about hero\n4)Inventory\n5)Exit");
            choose = sc.nextInt();
            switch(choose){
                case 1 -> ShopAction.shop();
                case 2 -> {
                    FightHero.fight();
                }
                case 3 -> System.out.println(hero);
                case 4 -> InventoryAction.inventory();
                default -> inGame = false;
            }
        }
    }
}
