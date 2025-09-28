package CHAPTER_2;

import java.util.Scanner ;


public class B_Conditional_statement {
    public static void main(String[] args) {
        
        // if statement = performance a block of code is its condition is true
        Scanner sc = new Scanner(System.in);

        int age ;
        String name ;
        boolean isStudent;


        System.out.println("Enter your name here: ");
        name = sc.nextLine();

        System.out.print("Enter your age here : ");
        age = sc.nextInt();

        System.out.print("Are you a student ?(true / false) : ");
        isStudent = sc.nextBoolean();

        // GROUP 1

        if (name == "PK"){                               
            System.out.println(" You are our Mandbadak 🪿🪿 ");           // for emoji = Win + ;
        }
        else if (name == ""){                                 // Checking for the empty input
            System.out.println("Please enter your name properly! ");
        }
        else{
            System.out.println("Your name is : "+ name );
        }

        //GROUP 2 

        if(age >= 18){
            
            System.out.println("You are an Adult!");
        }
        else if (age < 0 ) {
            System.out.println("you havent born yet!");
        }
        else{  
            System.out.println("You are a child. ");
        }
        
         // GROUP 3 

        if (isStudent == true ){
            System.out.println(name + " is a student! ");
        }
        else{ 
            System.out.println("You are not a student ! ");
        }

    }   
}