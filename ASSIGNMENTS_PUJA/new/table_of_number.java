
import java.util.Scanner ;

public class table_of_number {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner (System.in);

        System.out.print("Enter the number : ");
        int num = scanner.nextInt();

        for (int i = 1 ; i <=10 ; i++){
        int ans = num * i ;
        System.out.printf("%d * %d = %d\n" ,num,i, ans);
        }
    }
    
}
