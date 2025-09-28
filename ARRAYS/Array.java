package ARRAYS;


import java.util.Arrays;            

public class Array {
    public static void main (String [] args ){

        // Array is the collection of values of the same datatypes !!
          // (THINK OF IT AS A VARIABLE THAT CAN STORE DATA MORE THAN 1 VALUE ...)

        String[] Vegetables = {"Onion", "Cucumber" , "tomato" , "Potato" , "Carrot " };
        System.out.println(Vegetables);         //[Ljava.lang.String;@7ad041f3 (MEMORY ADDRESS)

        // ----------------------------------------------------------------------------

      Vegetables[2] = "Pumpkin";             // CHANGE ELEMENT 
      
      // ----------------------------------------------------------------------------

      int noOfElement = Vegetables.length ;   // LENGTH DEGA (5)
      System.out.println(noOfElement);           
      
      // ----------------------------------------------------------------------------

      System.out.println(Vegetables[2]);     // ELEMENT ACCESS       
      
      // ----------------------------------------------------------------------------
      
      for (int i = 0 ; i <= Vegetables.length ; i += 1 ){    // ARRAY KE ELEMENTS KO PRINT KAREGA 
        
        // System.out.print(Vegetables [i] + " ");          
      }
      
      // ----------------------------------------------------------------------------
      
      Arrays.sort (Vegetables);           // ASCENDING OREDER MAI LAGA DEGA
      
      // ----------------------------------------------------------------------------
      
      // FOR LOOP / ENHANCED FOR LOOP :
      
      for (String vegetable : Vegetables){              // ANOTHER METHOD TO PRINT ELEMENTS
        System.out.print(vegetable + " ");
      }
      

    }
}