
import java.util.Random;
import java.util.Scanner;

public class Q_Number_guessing_Game {

    public static void main (String [] args){

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int Guess = 0 ; 
        int Attempts = 0; 
        int RandomNumber = random.nextInt(1,11) ; 

        System.out.print("WELCOME TO THE NUMBER GUESSING GAME!!\n ");

        while (Guess != RandomNumber){
                Attempts ++ ;

            System.out.print("Enter your guess (1-10):");
            Guess = scanner.nextInt();

            if (Guess< RandomNumber){
                System.out.print(" Guess little Higher !\n");
            }
            else if(Guess > RandomNumber){
                System.out.print(" Guess little Lower !\n");
            }
            else{
                System.out.print(" YOU GOT IT :)\n");
                System.out.printf(" Number of Attempts are: %d ",Attempts);
            }

        }    

    }

    
}
