package METHODS;

public class variable_use_in_method_return {

    // CODE WITH HARRY VIDEO 🧑‍💻👇🩷
    // ( YAHA PE LOGIC RAHEGA AUR CALL KRNE PE DIRECT ANSWER DEGA )

    static int square (int a){   // method 1   
        return a * a;
    }
    static int cube (int a){    // method 2 
        return a *a * a;
    }
    
    // Ye bs main logic ko call karega 👇

    public static void main (String [] args){
    
    int result_square = square(2);
    System.out.println(result_square);
    
    int result_cube= cube(2);
    System.out.println(result_cube);
             // OR 
    
    variable_use_in_method_return obj = new variable_use_in_method_return();
    int b = obj.square(5);
    System.out.println(b);
    }
}
