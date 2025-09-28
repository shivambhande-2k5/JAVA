
import java.util.Scanner;

public class Ternary_Operator {
    public static void main(String[] args) {

        // variable = (condition) ? ifTrue : IfFalse 

        Scanner scanner = new Scanner(System.in);

        int marks ;

        System.out.print("Enter your marks : ");
        marks = scanner.nextInt();

        String Result = (marks>= 20) ? "PASS" : "FAIL" ;      // ternary operator 
        System.out.println("You are " + Result);

        





    }
    
}
