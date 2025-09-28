import java.util.Scanner;           // Scanner = Class 

public class D_Input{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);    // scanner = Object 
        
        // TAKING STRING AS INPUT 
        System.out.print("Enter Your name here: ");     // Suppose input = Bro Code 
        String name = scanner.nextLine();                  // nextLine = including space from input like output becomes Hello Bro Code
                                                           // next = dont allow texts after spaces from input like output becomes Hello Bro 
        // TAKING INT AS INPUT 
        System.out.print("Enter your age");
        int age = scanner.nextInt();

        // TAKING DOUBLE AS INPUT 
        System.out.print(" Enter your gpa: ");
        double gpa = scanner.nextDouble();

        // TAKING BOOLEAN AS INPUT
        System.out.print("Are you a student? (true/false) "); 
        boolean student = scanner.nextBoolean();

        scanner.close();
        // System.out.print(" Enter your phone number: ");
        // int number = scanner.nextInt();


        System.out.println( "Hello "+ name);
        System.out.println("Your age is "+ age);
        System.out.println("Your gpa is: " + gpa);
        if(student){ 
            System.out.println("You are enrolled as a student! ");
        }
        else{ 
            System.out.println("You are not a student!");
        }

     
    } 

    
}
