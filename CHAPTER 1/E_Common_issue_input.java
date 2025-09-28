import java.util.Scanner;

public class E_Common_issue_input {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print(" Enter your age here: ");                     
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter your favourite color: ");
        String color = sc.nextLine();
        
        /* 
         If you are taking 2 inputs 

         first as an integer and second as a String then 
         there will be a fault(input buffer) in your output ! 

        TO AVOID THIS USE sc.nextLine  
        (); after asking for the input integer 


         */
        if ( age > 20){

        System.out.println(" You are elligable !");
        System.out.println(" So your favourite color is "+ color );
        }
        else{ 
            System.out.println(" Fuck off ");
        }
    }
}
