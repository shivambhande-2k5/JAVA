package OOP.TIMERTASKS;

import java.util.Timer;
import java.util.TimerTask;

public class TIMERTASKS {
    public static void main(String [] args){

        // Timer --> class that schedules task at specific time or periodically !
        //           Useful for sending notifications , schedule updates, repetative actions 

        // Timer Tasks --> represents the task  that will executed by the timer 
        //                 It compulsory needs run ()

        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            
            int forCancel = 10 ;

            @Override
            public void run(){
                

                System.out.println("Play antheam !! ");
                forCancel -- ;

                if (forCancel <= 0){
                    System.out.println("Done !!!!");
                    timer.cancel();
                }
            }    
        };
        // timer.schedule(task , 5000);                //🔴 timer.schedule(task , 5000); --> prints single time after 5000 miliseconds 
        timer.schedule(task, 0 , 500);                //🔴 timer.schedule(task ,0, 5000); --> prints unlimited time after 5000 miliseconds 
    }
    
}
