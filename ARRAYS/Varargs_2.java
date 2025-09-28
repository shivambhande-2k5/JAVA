package ARRAYS;

public class Varargs_2 {

    static double average (double... numbers){
        double sum = 0 ; 

        for (double number : numbers){

            sum += number ; 
        }
        System.out.println(sum / numbers.length);
        return sum / numbers.length ;

    }
    public static void main (String [] args){ 

        average(10,5);
        
    }
    
}
