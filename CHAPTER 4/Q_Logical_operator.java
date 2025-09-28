import java.util.Scanner;

public class Q_Logical_operator {
    
    public static void main(String[] args){

        // ACCURATE USERNAME TAKING 
        Scanner sc = new Scanner(System.in);

        String username ; 

        System.out.print("Enter the username here: ");
        username = sc.nextLine();

        // username must be in between 4-12 characters  
        if(username.length() < 4 || username.length() > 12){
            System.out.println("Username must be in between 4-12 characters!");
        }
        else if(username.contains(" ") || username.contains("_")){
            System.out.println("Username must not contain space or underscores! ");
        }
        else{
            System.out.println("Welcome (❁´◡`❁) " + username);
        }
        sc.close();
    
        // username must not contain space or underscores 

    }
}
