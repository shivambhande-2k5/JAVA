package ASSIGNMENTS_PUJA;

import java.util.Scanner ; 

class Solution{
    public static void main(String []argh){
    
    Scanner scanner= new Scanner(System.in);
    
    // 1. input number of quries 
    int quries  ;   

    System.out.print("enter the number of quries: ");
    quries = scanner.nextInt();
    
    for ( int no_of_plays = 1 ; no_of_plays <= quries ; no_of_plays ++){        // number of quries chalaega 
        
        int a = scanner. nextInt();
        int b = scanner. nextInt();
        int n = scanner. nextInt();       
        
    for (int j = 1; j <= n ; j ++ ){
            
        int result = a + (int)Math.pow(2, (n-1)) * b ;
            
    }
    System.out.print ( result +" " );
    
    System.out.println(" ");
    
}
}
}
