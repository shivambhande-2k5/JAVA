package ARRAYS;

import java.util.Scanner;  

public class Input_in_array {

    static Scanner scanner = new Scanner (System.in);
    static String[] Foods ;
    static int no_item ;  

    static void INPUT_FOOD (){

        for ( int i = 0; i < no_item ; i ++  ){
            System.out.print("PLEASE ENTER THE NAME OF ITEM: ");
            Foods[i] = scanner.nextLine();
        }
        
    }
    public static void main(String [] agrs){ 
        
        Foods = new String[5];
        
        System.out.println (" ______________________________________");
        System.out.println ("    WELCOME TO OUR STREET FOOD SHOP    ");
        System.out.println ("                                       ");
        System.out.println ("        NORMAL PIZZA : 120 RS          ");
        System.out.println ("        CHESSE PIZZA : 160 RS          ");
        System.out.println ("        BURGER       : 60 RS           ");
        System.out.println ("        COLD COFFEE  : 40 RS           ");
        System.out.println ("        VADA PAO     : 20 RS           ");
        System.out.println (" ______________________________________");
        System.out.println (" ");
        
        System.out.print(" HOW MANY ITEMS YOU WANT? : ");
        no_item = scanner.nextInt();
        scanner . nextLine();
        INPUT_FOOD();
        
        System.out.println ( "ORDER LIST IS BELOW : " );

        for (String food : Foods){

            System.out.println ( food + " ");
            
        }
        
        scanner.close();
    }
}
