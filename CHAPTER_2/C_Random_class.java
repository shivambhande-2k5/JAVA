package CHAPTER_2;
import java.util.Random;

public class C_Random_class {
    public static void main(String[] args) {

        Random random = new Random();

        int number1 ; 
        Boolean isHeads; 
        double number3 ; 

        number1 = random.nextInt(1,101);     // gives a random number in between 1 to 100 
        isHeads = random.nextBoolean();                  // gives a random output 
        number3 = random.nextDouble(1,101);     // gives a random number in between 1 to 100

        System.out.println(number1);
        System.out.println(isHeads);
        System.out.println(number3);



    }
}
