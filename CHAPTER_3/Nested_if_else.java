package CHAPTER_3;


public class Nested_if_else {
    
    public static void main(String[] args) {

        boolean isSenior = false ;                             // change kro
        boolean isStudent = false ;                            // change kro

        int price = 300 ;
        double dis1 = price - (300* 0.10) ;      // 10%
        double dis2 = price - (300 *0.20);      // 20% 
        double dis3 = price - (300 *0.30);      // 30%

        if (isStudent){
            
            if(isSenior){
                System.out.println("You get a student discount of 10% ");        // senior bhi hai student bhi hai 
                System.out.println("You get a senior discount of 20% ");
                System.out.printf("Pay amount: %.2f", dis3);
            }
            else{
                System.out.println("You get a student discount of 10% ");       // student hai pr senior nhi hai
                System.out.printf("Pay amount: %.2f", dis1); 
                      
            }

        }
        else {
            if (isSenior){
                System.out.println("You get a senior discount of 20% ");        // student nhi hai pr senior hai 
                System.out.printf("Pay amount: %.2f", dis2);
            }
            else{
                System.out.println("Pay full amount : "+ price);                // dono nhi hai 
            }
        }

    
    }


}
