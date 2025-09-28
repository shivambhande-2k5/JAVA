package OOP.GENERICS;

public class GENERICS_Box {
    public static void main(String [] args){

        // GENERICS --> It is a concept where you can write a class, interface, or methods
        //              That is Compatible with any datatypes
        //              <T> Type Parameter (Placeholder that gets replaced with a real type)
        //              <String> type argument (Specifies the types)

        Box<String> box = new Box<>();
        // Box<Integer> box = new Box<>();
        // Box<Boolean> box = new Box<>();
        
        box.setItem("Shivam");            // If  Box<String>
        // box.setItem(12);               // If  Box<Integer> 
        // box.setItem(false);            // If  Box<Boolean> 

        System.out.println(box.getItem());



    }
    
}
