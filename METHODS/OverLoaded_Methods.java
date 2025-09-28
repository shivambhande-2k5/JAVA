package METHODS;

public class OverLoaded_Methods {

// Overloaded method  = method with same name but different parameters !!

    static String bakePizza( String Types){        // Method 1
        return Types + " Pizza";   
    }
    static String bakePizza( String Types , String Toppings){     // Method 2
        return Types + " Pizza with " + Toppings;
        
    }
    public static void main (String [] args){ 

        String Pizza = bakePizza("Cheeze" , "Onions");
        // String Toppings = bakePizza(Pizza)
        System.out.println(" I want a " + Pizza );

    }

    
    
}
