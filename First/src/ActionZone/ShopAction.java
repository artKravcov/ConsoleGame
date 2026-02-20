package ActionZone;

import Items.Armour;

import java.util.Arrays;
import java.util.Scanner;
public class ShopAction extends Shop{
    public static int money = 0;
    static boolean needItemInsert = true;
    public static void shop() {
        if(needItemInsert){
            for (Armour a: armours) armourHashMap.put(a,a.getArmourCost());
        }
        boolean inShop = true;
        Scanner sc = new Scanner(System.in);
        int shopChoose, chooseItem;
        while(inShop){
            System.out.println("You have "+money+" money\n1)Armour, 2) Axes, 3) Swords, 4)Staffs, 5) Shields, 6)Exit");
            shopChoose = sc.nextInt();
            switch(shopChoose){
                case 1 -> {
                    for (Armour a: armours) {
                        System.out.println(a+" - " + armourHashMap.get(a) + " money");
                    }
                    //System.out.println(Arrays.toString(armours));
                    System.out.println("Choose armour");
                    chooseItem = sc.nextInt();
                    for (int i = 0; i < armours.length; i++) {
                        if(i+1 == chooseItem && money >= armourHashMap.get(armours[i])) {
                            money -= armourHashMap.get(armours[i]);
                            Inventory.armours.add(armours[i]);
                        }
                    }
                }
                case 2 -> System.out.println(Arrays.toString(axes));
                case 3 -> System.out.println(Arrays.toString(swords));
                case 4 -> System.out.println(Arrays.toString(staffs));
                case 5 -> System.out.println(Arrays.toString(shields));
                default -> inShop = false;
            }
        }
    }
}
