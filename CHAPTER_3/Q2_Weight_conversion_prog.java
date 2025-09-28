package CHAPTER_3;
import java.util.Scanner;

public class Q2_Weight_conversion_prog {
    public static void main (String[] args) {

        // WEIGHT CONVERSION PROGRAM 

        // WELCOME MESSAGE 

        System.out.println(" Welcome to the weight conversion calculator ! ❤️");

        // PROMPT FOR THE USER INPUT

        Double lbs ;
        Double kg  ;
        int option  ;
        Double lbs_to_kg ;
        Double kg_to_lbs ;
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Please select the specific option for the weight converison \n(1. lbs to kgs / 2. kgs to lbs ): ");
        option = sc.nextInt();

        if (option<3){

            if (option == 1){
                
                System.out.println("Enter the lbs : ");
                lbs = sc.nextDouble();
    
                lbs_to_kg = lbs * 0.4535 ;
    
                System.out.printf("%.1f lbs into kgs : %.3f", lbs, lbs_to_kg);
            }
            else { 
                System.out.println("Enter the kgs : ");
                kg = sc.nextDouble();
    
                kg_to_lbs = kg * 2.20462 ;
    
                System.out.printf("%.1f kg/s into lbs : %.3f ", kg, kg_to_lbs);


            }
        }
        else{
            System.out.println(" Please choose the valid option !");
        }
         

        

        

        // 1. CONVERT LBS INTO KGS (1 POUND = 0.4535 KG)

        // 2. CONVERT KGS INTO LBS ( 1 KG = 2.2046 LBS )

        // ELSE INVALID CHOICE OF OPTION 


    
    }    
}
