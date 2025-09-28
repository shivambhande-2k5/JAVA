public class C_variables {
    public static void main(String[] args){

        /* 

         primitive : int , double , char , boolean 
         reference : string , arrays , object 

         primitive = simple value stored directly in memory (stack)
         reference = memory address (stack) that point to the (heap)

         */


        // step 1 : Declare variable (int age)
        // step 2 : Declare variable (int age = 21) 

        int age = 21 ; 
        int Year = 2025 ;
        
        double pi = 3.14 ;
        double temperature = -12.5;
        double price = 19.99;

        char grade = 'A';
        char symbol = '@'; 
        char currency = '$';

        boolean isStudent = true ;
        boolean iAm = false; 
        boolean isOnline = true;

        String name = "Bro Code";
        String food = "Burger";
        String email = "fake2005@gmail.com"; 


        // int 
        System.out.println(age);  
        System.out.println("The year is: " + Year);
        System.out.println("-------------------------------------------------");

        // double
        System.out.println("$" + price);
        System.out.println("-------------------------------------------------");

        // char
        System.out.println ("currency");
        System.out.println("-------------------------------------------------");

        // boolean
        System.out.println(iAm);
        if(isStudent == true) { 
            System.out.println("you are a student! ");
        }
        else { 
            System.out.println(" You are not a student! ");
        }
        System.out.println("-------------------------------------------------");
        
        // String
        System.out.println("Best channel for JAVA: " + name );
        System.out.println("The email account of the user is: " + email );
        System.out.println("The price of " + food + " is " + price + "$");
        System.out.println("-------------------------------------------------");



    }


    
}
