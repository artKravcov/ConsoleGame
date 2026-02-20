package ActionZone;

import java.util.Scanner;
public class InventoryAction extends Inventory{
    public static void inventory(){
        boolean inInventory = true;
        Scanner sc = new Scanner(System.in);
        int choose;
        while(inInventory){
            System.out.println("1)Armour, 2) Axes, 3) Swords, 4)Staffs, 5) Shields, 6)Exit");
            choose = sc.nextInt();
            switch(choose){
                case 1 -> System.out.println(armours);
                case 2 -> System.out.println(axes);
                case 3 -> System.out.println(swords);
                case 4 -> System.out.println(staffs);
                case 5 -> System.out.println(shields);
                default -> inInventory = false;
            }
        }
    }
}
