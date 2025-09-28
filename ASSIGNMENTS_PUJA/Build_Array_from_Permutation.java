package ASSIGNMENTS_PUJA;
import java.util.Scanner;


public class Build_Array_from_Permutation {
    
    static Scanner scanner = new Scanner(System.in);

    static void numbers (int... nums){                              // nums -> array
        
        for(int i = 0 ; i < nums.length ; i++ ){                  // nums = {0,2,1,5,3,4}
            System.out.print(nums[nums[i]] +  " ");                // nums[1] = 2 
        }                                                          // nums[2] = 1
        }
    public static void main(String []args){

        numbers(0,2,1,5,3,4);

    }
}