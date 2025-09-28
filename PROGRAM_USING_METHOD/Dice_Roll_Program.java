package PROGRAM_USING_METHOD;

import java.util.Random ;
import java.util.Scanner;

public class Dice_Roll_Program {
    
    static Scanner scanner = new Scanner (System.in);
    static Random random =new Random();
    static int num_dice ;
    static int roll = random.nextInt(1,7) ;
    

    static void random (){

        for (int i = 1 ;i <= num_dice; i++){

            roll = random.nextInt(1,7) ;
            System.out.println(roll);

        if (roll == 1){
            System.out.println("""
                 ---------
                |         | 
                |    ●    | 
                |         | 
                 ---------
                        """);}
        else if (roll == 2){
            System.out.println("""
                 ---------
                |  ●      | 
                |         | 
                |      ●  | 
                 ---------
                        """);

        }
        else if (roll == 3){
            System.out.println("""
                 ---------
                |  ●      | 
                |    ●    | 
                |      ●  | 
                 ---------
                        """);

        }
        else if (roll == 4){
            System.out.println("""
                 ---------
                |  ●   ●  | 
                |         | 
                |  ●   ●  | 
                 ---------
                        """);

        }
        else if (roll == 5){
            System.out.println("""
                 ---------
                |  ●   ●  | 
                |    ●    | 
                |  ●   ●  | 
                 ---------
                        """);

        }
        else if (roll == 6){
            System.out.println("""
                 ---------
                | ●  ●  ● | 
                |         | 
                | ●  ●  ● | 
                 ---------
                        """);

        }

        }
        }
    
    public static void main(String [] args){
        

            // take input for number of dice 
            //take 6 cases 
            // print addition 


        System.out.print(" HOW MANY DICE YOU WANT TO ROLL? : ");
        num_dice = scanner.nextInt();
        random();
           
    }

}

