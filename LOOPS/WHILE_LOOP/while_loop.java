
import java.util.Scanner;

public class while_loop {
    public static void main(String[ ] args ){

        Scanner scanner =new Scanner(System.in);

        String name = "";

        // if condition ki jagah bs while lga diya 

        while(name.isEmpty()){                  // Jr username empty asel tr continue tech vichar 
            System.out.print("Enter your username here: ");
            name = scanner.nextLine();
        }
        System.out.printf( " Hello %s bhai ki haal ", name);  // Jr empty nasel tr name de!
    }
    
}
