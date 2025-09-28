public class Logical_operator {
    public static void main(String[] args){

        // && = AND
        // || = OR
        // !  = NOT 

        double temp = 20 ;
        boolean isSunny = false ;    

        if (temp >= 0  && temp <= 30 && isSunny ){
            
            System.out.println(" AND condition!! ");
            System.out.println(" the weather is GOOD 😍 ");
            System.out.println(" it is sunny outside... ");
        }
        else if(temp >= 0  && temp <= 30 || isSunny ){
            System.out.println(" OR condition!! ");
            System.out.println(" the weather is GOOD 😍 ");
            System.out.println(" it is sunny outside... ");
        
        }
        else{
            System.out.println("temp <= 30 && temp >= 0 && !isSunny");
        }

    }

}  