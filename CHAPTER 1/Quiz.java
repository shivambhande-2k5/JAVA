
// CALCULATE AREA OF RECTANGLE 

import java.util.Scanner ;

public class Quiz {

    public static void main(String[] args) { 
        
        Scanner sc = new Scanner(System.in);
        
        double base = 0;
        double height = 0;
        double area = 0;

        System.out.print(" Enter the base here: ");
        base = sc.nextDouble();

        System.out.print(" Enter the Height here: ");
        height = sc.nextDouble();

        area = base * height ;

        System.out.println(" Area becomes : " + area+ "cm²");       // cm² = numlock = on + alt(hold) + 0178
        sc.close();
    }

}
