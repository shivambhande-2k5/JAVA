package CHAPTER_2;

import java.util.Scanner ;

public class Q1_Shopping_Cart_program {
    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);

        String item ;
        int price ;
        int quantity ;
        double total ; 


        System.out.print(" What item would you like to buy?: ");
        item = sc.nextLine();
        
        System.out.print(" What is the price for the each?: ");
        price = sc.nextInt();

        System.out.print(" How many would you like ?: ");
        quantity = sc.nextInt();

        total = price * quantity ; 

        System.out.println(" You have bought "+ quantity + " " + item + "/s");
        System.out.println(" Your total is: " + total + "Rs");

        sc.close();

    }
    
}
