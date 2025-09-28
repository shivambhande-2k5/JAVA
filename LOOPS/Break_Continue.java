package LOOPS;

import java.util.Scanner;

public class Break_Continue {
    public static void main(String[] args) {
        
        // break    = loop specific condtion pe stop krta hai !
        // continue = Diye hue value ko loop se skip krta hai !

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number : ");         // input = 15
        int num = scanner.nextInt();

        for (int i = 1 ; i <= num ; i++){
            if (i == 5){                             
                continue;                           // 1 2 3 4 6 7 8 9 10 11 12 13 14 15
            }
            else if (i == 10 + 1){
                break;                              // 1 2 3 4 6 7 8 9 10 
            }
            System.out.print(i + " ");
        }
    }
}
