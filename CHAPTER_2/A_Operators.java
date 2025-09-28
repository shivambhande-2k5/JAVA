package CHAPTER_2;

public class A_Operators {
    
    public static void main(String[] args) {

        
        // ARITHMETIC OPERATORS 
        int x = 25;
        int y = 10;
        int z ;

        z = x+y;
        // z = x-y ;
        // z = x*y ;
        // z = x/y ;
        // z = x%y ;

        // Augmented assignment operators 
        int a = 20 ;
        int b = 4 ; 

        a += b ;              // OR a = a + b
        //  a -= b ;
        //  a *= b ; 
        //  a /= b ;

        // Increment and decrement operators 

        x ++ ;                  // increment by 1 (short cut)
        x+= 1;

        x--;                    // decrement by 1 (short cut)
        x-= 1;
        
        // Order of operations  [P-E-M-D-A-S]

        double result = (2*7)/2 +4 ;           // 14 /2 +4 == 7 + 4 == 11

        System.out.println(z);
        System.out.println(a);
        System.out.println(result);
    }
}
