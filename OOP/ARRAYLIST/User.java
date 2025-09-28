package OOP.ARRAYLIST;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner ;

public class User {
    public static void main (String [] args){

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> food = new ArrayList<>();       

        System.out.print("Enter the number of food you want :  ");
        int number = scanner.nextInt();

        for (int i = 1; i <= number; i++) {
            System.out.print("Enter food name here " + i+ ": ");
            String foodName = scanner.next();
            food.add(foodName);
        }

        Collections.sort(food);
        System.out.println(food);
    }
    
}
