
import java.util.Scanner;

public class Q_Matrix_patten_printer {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int  rows    ; 
        int  columns ; 
        char symbol  ; 

        System.out.print("Enter the number of rows: ");
        rows = scanner.nextInt();

        System.out.print("Enter the number of columns : ");
        columns = scanner. nextInt();
        
        System.out.print("Enter the Symbol : ");
        symbol = scanner. next().charAt(0);

        for (int j = 1 ; j <= rows ; j++){
            
            for (int i = 1 ; i <= columns ; i++ ){
                System.out.print(symbol +" ");
            }
            System.out.println(" ");
        }
    }

    
}
