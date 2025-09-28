package ARRAYS;

public class Varargs {

    static void sum (int... numbers ){      // "numbers" jo hai vo ek array hai jisme hum 
        int add=0 ;                         // kitne bhi elements add kr sakte hain 

        for (int number : numbers){
            add += number ;
            System.out.print(number + " ");
        }
        System.out.print("\n"+add);

    }
    public static void main (String [] args){

    // varargs OR variable arguments   = allows a method to accept a varying number of arguments 
    //                                   makes methods more flexible , no need to overloaded 

    //                                   Java will pack the arguments into an array 
    //                                   using ... ( Ellipsis )

        sum (3,4,5,2,1,23,564,64,6,3,53,4);   // method call 
    }
}
