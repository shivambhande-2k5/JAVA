package OOP.Programs_extra.AUDIO_PLAYER;

import java.util.ArrayList;
import java.util.Scanner  ;


public class Hangman_game {

    static Scanner scanner = new Scanner(System.in) ;
    static int WrongGuesses = 0; 

    public static void main(String [] args){

        String word = "banana";
        char guess ;

        ArrayList<String> Spaces = new ArrayList<>();

        for (int i = 0 ; i < word.length() ; i++){
            Spaces.add(" _ ") ;
        }

        System.out.println(" ************************************ ");
        System.out.println("");
        System.out.println("     WELCOME TO THE HANGMAN GAME      ");
        System.out.println("");
        System.out.println(" ************************************ ");

        System.out.print("Word : " );
        for (String space: Spaces){
            System.out.print(space);
        }

        System.out.print("\nGuess any character : ");
        guess = scanner.next().toLowerCase().charAt(0);

        System.out.println(guess);

        if (word.indexOf(guess) >= 0){
            System.out.println("correct");
        }
        else{
            System.out.println("wrong");
        }


    }

    static String HangmanArt (int WrongGuesses){

        return switch(WrongGuesses){

            case 0 -> """
                       


                      """;
            case 1 -> """
                       o
                                          

                      """;
            case 2 -> """
                       o
                       |                                          

                      """;          
            case 3 -> """
                       o
                      /|                                          
                      
                      """;
            case 4 -> """
                       o
                      /|\\                                                                
                       
                      """;                  
            case 5 -> """
                       o
                      /|\\                                                                
                      / 
                      """;
            case 6 -> """
                       o
                      /|\\                                                                  
                      / \\
                      """;
            default -> """
                      Invalid number of wrong guesses.
                      """;
        };
    }
}
    

