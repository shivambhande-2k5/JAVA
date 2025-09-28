import java.util.Scanner;

public class Q_Calculator {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        Double num_1 ;
        Double num_2 ;
        char sign ;
        Double result = 0.0;
        boolean validoperator = true;

        System.out.print("Enter the first number: ");
        num_1 = scanner.nextDouble();

        System.out.print("Enter the Operation ( + ,- ,* ,/ , ^): ");
        sign = scanner.next().charAt(0);              // user jo bhi likhega uska 1st letter dedo 

        System.out.print("Enter the second number: ");
        num_2 = scanner.nextDouble();

        switch(sign){
            
            case '+' -> result = num_1 + num_2 ; 
            case '-' -> result = num_1 - num_2 ; 
            case '*' -> result = num_1 * num_2 ; 
            case '/' -> {
                if(num_2 == 0){
                    System.out.println("Can't Divide by 0");
                    validoperator = false ;

                }
                else{
                    result = num_1 / num_2 ;
                }
            }
            
            case '^' -> result = Math.pow(num_1, num_2) ; 
            default ->{
                System.out.println("invalid operator!! ");
                validoperator = false ;
            }

        }
        if (validoperator){
            System.out.println(result);
        }
        scanner.close();
        
    }
    
}
