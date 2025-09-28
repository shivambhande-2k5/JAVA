
import java .util. Scanner ;

public class Nested_loop {
    public static void main(String[] args) {

        // IMPORTANT FOR DSA MATRIX STRUCTURES ☠️⇑
        
        Scanner scanner = new Scanner(System.in);

        int num ;

        System.out.print("Enter any number : ");
        num = scanner.nextInt();

        for (int i =1 ; i <= 10 ; i++ ){       // ye uss numbers ko 10 baar repeat krega 
         
            for (int j = 1 ; j <= num ; j++){     // ye code dega 1 to user input tk numbers
                System.out.print(j + " ");
        }

        System.out.println(" ");

        }
        scanner.close();
    }    
}
