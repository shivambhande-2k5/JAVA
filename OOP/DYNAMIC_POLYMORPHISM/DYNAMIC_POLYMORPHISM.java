package OOP.DYNAMIC_POLYMORPHISM;

import java.util.Scanner ;

public class DYNAMIC_POLYMORPHISM {
    public static void main (String [] args){

    // DYNAIMC POLYMORPHISM / RUNTIME POLYMORPHISM -- > WHEN THE METHOD THAT GETS EXECTUED IS DECIDED AT RUNTIME ...  

        // Animals animals = new Animals() ;      // ❌❌❌

        Animals animals ;                // HUM IF AUR ELSE IF SE CHOOSE KR RHE HAI KI HAMARA CHOICE KYA HOGA
                                         // Animals animals = new Dogs(); 
                                         // Animals animals = new Cats(); 

        Scanner scanner = new Scanner (System.in);

        System.out.print (" Would you like to choose a Dog or a cat? (1.Dog , 2.Cat): ");
        int choice = scanner.nextInt();

        if (choice == 1){
            animals = new Dogs();
            animals.Speak();
        }
        else if(choice == 2){
            animals = new Cats();
            animals.Speak();
        }


    }
    
}

