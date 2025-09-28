package OOP.ARRAYLIST;

import java.util.ArrayList;
import java.util.Collections;             //Sort ke liye liya hai

public class ARRAYLIST {
    public static void main (String [ ] args){

        // AARAYLIST -->  A resiable array that stores objects (autoboxing).
        //                Arrays are fixed in size, but Arraylist can change.


        ArrayList <Integer> List = new ArrayList<> ();        // ArrayList of Integer
        
        ArrayList <String> fruits = new ArrayList<> ();       // ArrayList of String

        ArrayList <Double> numbers = new ArrayList<> ();      // ArrayList of numbers


        List.add(5) ;
        List.add(20);

        fruits.add("apple") ;           
        fruits.add("watermelon") ; 
        fruits.add("banana") ; 

        fruits.remove(0);         // removes apple from arraylist
        fruits.set(1,"Guava");    // replace banana with Guava 

        numbers.add(3.14);
        numbers.add(10.24);
        numbers.add(5.21);

        System.out.println(List);

        System.out.println(fruits);
        System.out.println(fruits.get(1));     // Element leta hai 
        System.out.println (fruits.size());    // total fruits dega 

        for (String fruit : fruits){
            System.out.println(fruit);
        }

        Collections.sort(fruits);
        System.out.println(fruits);            // sort krke print kr rhe 


        System.out.println(numbers);


    }
    
}

