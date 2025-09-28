package OOP.Programs_extra.AUDIO_PLAYER;

import java.util.Scanner ;
import java.util.Timer ;
import java.util.TimerTask;

public class CountDown {

    static Scanner scanner = new Scanner (System.in);
    static Timer timer = new Timer ();
    static int userInput ;

    public static void main (String [] args){
        
        System.out.print("Enter the time to start countdown : ");
        userInput = scanner.nextInt();

        TimerTask task = new TimerTask() {
            public void run(){
                
                System.out.println(userInput);
                userInput -- ;

                if(userInput<= 0){
                System.out.println("Done");
                timer.cancel();
            }
            }
        };

        timer.schedule(task, 0 , 1000);
        scanner.close();

        // System.out.println("hi");
    }
    
    
}
