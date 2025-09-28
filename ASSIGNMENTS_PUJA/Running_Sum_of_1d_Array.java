

public class Running_Sum_of_1d_Array {
    public static void main(String[] args) {
        
            // nums = [1, 2, 3, 4]
            // [1, 3, 6, 10]
        
            int [] nums = {1, 2, 3, 4};
            int add = 0;
        
            for (int i= 0 ; i<nums.length ; i++){
                add = add + nums[i] ;
                System.out.println(add);
            }
        
    }


}