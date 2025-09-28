package LOOPS.FOR_LOOP;

import java.util.Scanner;

public class Q_For_Loop {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print(" Enter how many time to run this loop? : ");
        int max = sc.nextInt();
        
        for (int i=1 ;i <= max  ;i++) {
        
            System.out.println(i);
        
        }


    }
    
}
