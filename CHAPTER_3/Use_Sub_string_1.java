package CHAPTER_3;

import java.util.Scanner;


public class Use_Sub_string_1 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String email ;
        String password ;
        String username  ; 

        System.out.print("Enter your email address here: ");
        email = sc.nextLine();

        System.out.print("Enter your Password here: ");
        password  = sc.nextLine();

        username = email.substring(0,email.indexOf("@"));

        if (email.contains("@")){
            
            System.out.println("Your username is: "+ username);
            System.out.println("Your password is: "+ password);

        }
        else {
            System.out.println("Please enter the valid email !");
        }
        System.out.println("Thank you !");

        sc.close();
    }
}
