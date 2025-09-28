package ARRAYS;

import java.util.Scanner;

public class Search_in_array {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = {12, 43, 51, 2, 9, 14, 20};                  // 1. list
        int target  ;                                                // 2. variable 
        
        System.out.print("Enter the number you want to find : ");
        target = scanner.nextInt();

        for (int i= 0 ; i<numbers.length ; i++){                     // 3. loop
            if(target == numbers[i]){

                System.out.print("THE NUMEBR IS AT INDEX: " + i);
                // break ; 
            }

        scanner.close();
        }
    }
}
