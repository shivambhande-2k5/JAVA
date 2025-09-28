package SCOPE;

public class Scope {

    static  int x = 5 ;   // CLASS variable scope 

    static void doSomething(){
        int x = 20 ;        // LOCAL
        System.out.println(x); 
    }
     
    public static void main (String [] args){

        int x = 10 ;        // LOCAL
        System.out.println(x);
        doSomething();


    }

    
}
