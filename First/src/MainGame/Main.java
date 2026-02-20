package MainGame;

import MainGame.Game;

import java.util.Scanner;
public class Main extends Game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1) Start, 2) exit");
        int choose = sc.nextInt();
        if(choose == 1){
            gameStart();
        }else System.out.print("exiting");
    }
}