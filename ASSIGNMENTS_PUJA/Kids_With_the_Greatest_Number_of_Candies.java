package ASSIGNMENTS_PUJA;

public class Kids_With_the_Greatest_Number_of_Candies {
    
    static void Max(int... candies){
        
        int extracandies = 3 ;
        int max = 0 ;

        for (int candy: candies ){
            if (candy > max){
                max = candy ;
        
            }         
        }

        for (int candy: candies){

        if (candy + extracandies > max){
            System.out.println(true);
        }
        else {
            System.out.println(false);
        }       
        }

    
}
    public static void main(String[] args) {
        
    
        Max(1,2,3,4);




    }
    
}
