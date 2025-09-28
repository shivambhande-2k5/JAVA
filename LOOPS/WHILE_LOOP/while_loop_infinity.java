

import java.util.Scanner;

public class while_loop_infinity {
    public static void main(String[] args) {
        
        // while (1 == 1){

        //     System.out.println("I am stuck in this fucking loop!!");    // unstopable loop!💀☠️

        Scanner sc = new Scanner(System.in );

        int age; 

        System.out.print("Enter your age here: ");
        age = sc.nextInt();

        while (age < 0 ){
            System.out.println("Please enter the valid age !! ");
            System.out.print("Enter your age here: ");
            age = sc.nextInt();
        }
        
        System.out.printf("You are %d years old! " , age);
    
        sc.close();
    
    }
    }
    

