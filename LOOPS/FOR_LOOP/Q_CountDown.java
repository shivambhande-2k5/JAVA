package LOOPS.FOR_LOOP;

import java.util.Scanner;

public class Q_CountDown {
    public static void main(String [] args) throws InterruptedException{   // INTERRPT KIYA HAI OUTPUT KO

        Scanner scanner  = new Scanner(System.in);
        int seconds ;

        System.out.print(" CountDown Starts from : ");
        seconds = scanner.nextInt();

        for (int i = seconds ; i >= 1 ; i-- ){

            System.out.println(i);
            Thread.sleep(500);           // (500 MILISEC) ADVANCE JAVA CONCEPT 
            
        }
        System.out.println("HAPPY BIRTHDAY !!! ");

    }
}
