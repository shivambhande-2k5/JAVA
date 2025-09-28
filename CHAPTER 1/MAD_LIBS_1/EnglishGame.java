package MAD_LIBS_1;

import java.util.Scanner;


public class EnglishGame{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String adjective1 ;
        String noun1 ;
        String adjective2 ; 
        String verb ;
        String adjective3 ; 

        System.out.print(" Enter an adjective (description): ");
        adjective1 = sc.nextLine();

        System.out.print(" Enter a Noun (Animal / Person): ");
        noun1 = sc.nextLine();

        System.out.print(" Enter an adjective (description): ");
        adjective2 = sc.nextLine();

        System.out.print(" Enter a verb with ing : ");
        verb = sc.nextLine();
        
        System.out.print(" Enter an adjective (description): "); 
        adjective3 = sc.nextLine();

        System.out.println("Today I went to a "+ adjective1 +" zoo.");
        System.out.println("In an exhibit i saw a "+ noun1 + ".");
        System.out.println(noun1 + " was " + adjective2 + " and " + verb);
        System.out.println("I was "+ adjective3 + "!");

        sc.close();

        
    }
}
