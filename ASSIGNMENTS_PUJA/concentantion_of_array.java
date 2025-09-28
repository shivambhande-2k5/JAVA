package ASSIGNMENTS_PUJA;


public class concentantion_of_array {


    static void function (){
        ///Input: nums = [1,2,1]
        // Output: [1,2,1,1,2,1]
        // Explanation: The array ans is formed as follows:
        // - ans = [nums[0],nums[1],nums[2],nums[0],nums[1],nums[2]]
        // - ans = [1,2,1,1,2,1]

        int[] nums = {1,2,1};
        int[] ans = new int[ 2*nums.length];

        for (int i = 0 ; i < nums.length ; i++ ){
            ans[i] = nums[i];
            ans[i + nums.length] = nums[i]   ;        
            System.out.println( ans );
        }
        // return ;
    }
    public static void main(String [ ] args){

        function();

    }
        
    
}

