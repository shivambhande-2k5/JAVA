package OOP.EXCEPTIONS;

import java.util.InputMismatchException ;
import java.util.Scanner ; 

public class EXCEPTIONS {
    public static void main (String [] args){

        //EXCEPTIONS = An events that interrupts the normal programs (Divide by zero,file not found ,etc)
        // Surround any dangerous code into try{} block ✅
        // try {}
        // catch {}
        // finally {}

        
        Scanner scanner = new Scanner (System.in);

        try {
            System.out.print(" Enter 1st number : ");
            int first = scanner.nextInt();
            
            System.out.print(" Enter 2st number : ");
            int second = scanner.nextInt();

            System.out.println("THE OUTPUT IS : " + first / second);
            
        } catch (ArithmeticException e) {                     // AGAR ZERO SE DIVIDE KIYE TOH YE AAEGA  
            System.out.println("YOU CANT DIVIDE A NUMBER BY ZERO !");

        }catch(InputMismatchException e){                    // AGAR INT DENE KI JAGAH STRING DE DIYA TB YE AAEGA
            System.out.println("PLEASE ENTER THE INTEGER ONLY !");

        }catch (Exception e){                           // HAR EXCEPTION KO YE OUTPUT DEGA 
            System.out.println("SOMETHING WENT WRONG HERE !");
        }
        finally {
            scanner.close();
            System.out.println("THIS ALWAYS EXECUTES !! ");
        }
    }
    
}
