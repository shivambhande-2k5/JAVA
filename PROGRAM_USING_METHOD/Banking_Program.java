package PROGRAM_USING_METHOD;


import java.util.Random  ;
import java.util.Scanner ;

public class Banking_Program {
    
    static Scanner scanner = new Scanner(System.in);
    static int balance = 0 ;
    static boolean run = true ;

    static void Check_Balance (){          // method 1

        Random random = new Random();

        balance = random.nextInt(0 , 10000);
        System.out.println("**************************************************");
        System.out.println(" ");
        System.out.printf(" YOUR CURRENT BANK BALANCE : %d RS\n ", balance );
        System.out.println(" ");
        System.out.println("**************************************************");

    } 

    static void Deposite_money (){         // method 2

        int amount ;

        System.out.print(" PLEASE ENTER THE AMOUNT YOU WANT TO DEPOSIT: ");
        amount = scanner.nextInt();

        if(amount < 0 ){
            System.out.print(" PLEASE ENTER THE POSITIVE AMOUNT ! ");

        }
        else {
            System.out.printf(" YOUR ENTERED AMOUNT : %d ", amount);
            System.out.println("\n YOUR ENTERED AMOUNT IS ADDED IN YOUR BANK ACCOUNT ! ");

            balance += amount ; 
            System.out.printf(" YOUR UPDATED BANK BALANCE : %d RS\n ", balance );

        }

        }

    

    static void Withdraw_money (){         // method 3

         int amount ;

        System.out.print(" PLEASE ENTER THE AMOUNT YOU WANT TO WITHDRAW: ");
        amount = scanner.nextInt();

        if(amount < 0 ){
            System.out.println(" PLEASE ENTER THE POSITIVE AMOUNT ! ");

        }
        else {
            System.out.printf(" YOUR ENTERED AMOUNT : %d ", amount);

            balance -= amount ; 
            System.out.printf("\n YOUR UPDATED BANK BALANCE : %d RS\n ", balance );

        }

    }
    static void Quit (){                  // method 4

        run = false ;

    }

    public static void main(String[] args) {
        
    // BANKING PROGRAM FOR BEGINEERS 

    // Input variable 
    Scanner scanner = new Scanner (System.in);

     
    int choice  ;

    
    //display menu
    while (run ) {
    System.out.println("__________________________________");
    System.out.println("          BANKING PROGRAM         ");
    System.out.println("                                  ");
    System.out.println("         1. CHECK BALANCE         ");
    System.out.println("         2. DEPOSIT               ");
    System.out.println("         3. WITHDRAW              ");
    System.out.println("         4. EXIT                  ");
    System.out.println("__________________________________");
    System.out.println("                                  ");
    
    System.out.print(" PLEASE SELECT TO PROCEED (1-4) : ");
    choice = scanner.nextInt();

    switch(choice){
        case 1 -> {
            System.out.println(" CHECKING YOU BANK BALANCE... ");
            System.out.println(" ");
            Check_Balance();
        }
        case 2 -> {
            System.out.println(" DEPOSIT PROCESS STARTING ... ");
            Deposite_money();

        }
        case 3 -> {
            System.out.println(" WITHDRAW PROCESS STARTING ... ");
            Withdraw_money();

        }
        case 4 -> {
            System.out.println(" QUITING ... ");
            Quit();

        }
        default -> System.out.println(" INVALID CHOICE TRY AGAIN !");
    }
}
    

    // get and process users choice
    // showBalance
    //depoosit
    //withdraw 
    //exit 
    }
}
