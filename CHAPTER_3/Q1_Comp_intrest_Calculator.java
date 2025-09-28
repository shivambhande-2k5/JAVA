package CHAPTER_3;

import java.util.Scanner;

public class Q1_Comp_intrest_Calculator {
    public static void main(String[] args) {
        
        // COMPOUND INRESET CALCULATOR  ( amount = principal * (1+ rate /Compound _frequency)**(compound_frequency*time))

        // time = years
        // rate = 5% 
        
        Scanner sc = new Scanner(System.in );

        double principal ;
        double rate ;
        int compound_frequency ;
        int time ;
        double amount ; 

        System.out.print("Enter the principal amount: ");
        principal = sc.nextDouble();

        System.out.print("Enter the Intrest rate (in %): ");
        rate = sc.nextDouble() / 100;

        System.out.print("Enter the number of times compounded per year: ");
        compound_frequency = sc.nextInt();
    
        System.out.print("Enter the number of years: ");
        time = sc.nextInt();

        amount = principal * Math.pow(1 + rate / compound_frequency , time * compound_frequency);

        System.out.printf("The amount after %d years is %.2f ", time , amount);

        
    }
}
