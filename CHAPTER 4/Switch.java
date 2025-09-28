import java.util.Scanner;

public class Switch {
    public static void main(String[] args){

    // Switch (variable){work to do}
    Scanner scanner = new Scanner(System.in);

    int months ;

    System.out.print("Enter the month (1-12): ");
    months = scanner. nextInt();

    switch(months){

        case 1 -> System.out.println("Its January, 1st of january SHUBHAM'S Birthday!!!");
        case 2 -> System.out.println("Its February, Nothing special...");
        case 3 -> System.out.println("Its March, Nothing special... ");
        case 4 -> System.out.println("Its April, Nothing special... ");
        case 5-> System.out.println("Its May, Nothing special... ");
        case 6 -> System.out.println("Its June, 10th of june PAPPA'S Birthday!!!");
        case 7 -> System.out.println("Its July, 4th of july SHIVAM'S Birthday!!!");
        case 8 -> System.out.println("Its Augest, Nothing special... ");
        case 9 -> System.out.println("Its September, Nothing special... ");
        case 10 -> System.out.println("Its October, Nothing special... ");
        case 11 -> System.out.println("Its November, Nothing special... ");
        case 12 -> System.out.println("Its December, 23th of December MUMMY'S Birthday!!!");

                                //OR
        // switch(months){

        //     case 2,3,4,5,8,9,10,11 -> System.out.println("Nothing special...");
        //     case 1 -> System.out.println("Its January, 1st of january SHUBHAM'S Birthday!!!");
        //     case 6 -> System.out.println("Its June, 10th of june PAPPA'S Birthday!!!");
        //     case 7 -> System.out.println("Its July, 4th of july SHIVAM'S Birthday!!!");
        //     case 12 -> System.out.println("Its December, 23th of December MUMMY'S Birthday!!!");
        

    }


    }
    
}
