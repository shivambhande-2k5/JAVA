
import java.util.Scanner;
public class Do_while_loop {
    public static void main (String[] args){

        Scanner sc = new Scanner(System.in );

        int age; 

        do{        // Pehle sb print krega fir condition check krega!
            System.out.println("Please enter the valid age !! "); 
            System.out.print("Enter your age here: ");
            age = sc.nextInt();
        }while(age< 0);
        
        System.out.printf("You are %d years old! " , age);
    
        sc.close();
    
    }
}
