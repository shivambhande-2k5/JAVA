package ARRAYS.Programs;

import java.util.Random;
import java.util.Scanner;

public class Rock_paper_scissor {

    static Scanner scanner = new Scanner(System.in); 
    static Random random = new Random();
    static String move ;
    static String ComputerMove ;
    static boolean playAgain = true ;  
    
    // 3. make a random move for oppponent
    static void randomMove(){                               // method 1

        String[] choice = {"ROCK", "PAPER" , "SCISSORS"};
        ComputerMove = choice[random.nextInt(0,3)];
        System.out.println(" COMPUTERS MOVE :" + ComputerMove);
        
         
    }
    static void result (){

        if (ComputerMove .equals(move)){
            System.out.println(" ");
            System.out.println("ITS TIE !! ");
            System.out.println(" ");
        }
        else if(ComputerMove .equals("")){



    }
    public static void main(String [] args ){ 

        // 1. Welcome msg

        {System.out.println("_______________________________________");
        System.out.println("");
        System.out.println(" WLECOME IN ROCK PAPER SCISSORS GAME 😍 ");
        System.out.println("");
        System.out.println("_______________________________________");


        // 2. input for move
        System.out.println("");
        System.out.print(" ENTER YOUR MOVE (ROCK /PAPER /SCISSORS): ");
        move = scanner.nextLine() ;

        if (!move.equals("ROCK") && !move.equals("PAPER") && !move.equals("SCISSORS") ){

            System.out.println("INVALID MOVE CHOICE !!  ");
            
        }
        else {

            randomMove();
            result ( ); 

        }

    
        // 4. display result
        // 5 . ask to play again 

        }}}

