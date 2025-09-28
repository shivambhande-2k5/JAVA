package ASSIGNMENTS_PUJA;

public class How_Many_Numbers_Are_Smaller_Than_the_Current_Number {

    static void logic (int... nums){

        int max = 0 ;
        int big = 0 ;

        for (int i = 0 ; i < nums.length ; i++){
            if (nums[i] > max){
                max = nums[i];
                System.out.println(max);

            }
        }

        int small = 0 ;
        for (int i = 0 ; i < nums.length ; i++){
            if (max > nums[i]){
                nums[i] += small ;
                System.out.print(nums[i].length+ " ");
            }
            
        }

        }    

    public static void main(String[] args) {



        logic(8,1,2,2,3);

        // 1,2,2,3,8

        /*
            Input: nums = [8,1,2,2,3]
            Output: [4,0,1,1,3]
            Explanation: 
            For nums[0]=8 there exist four smaller numbers than it (1, 2, 2 and 3). 
            For nums[1]=1 does not exist any smaller number than it.
            For nums[2]=2 there exist one smaller number than it (1). 
            For nums[3]=2 there exist one smaller number than it (1). 
            For nums[4]=3 there exist three smaller numbers than it (1, 2 and 2).
        */


    }
}
