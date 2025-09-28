package OOP.INHERITANCE;

public class INHERITANCE {
    public static void main (String [] args){

        /*
         INHERITANCE --> ONE CLASS INHERITS THE ATTRIBUTES AND METHODS FROM THE ANOTHER CLASS 

         LETS CREATE 3 CLASSES OF NAME 1.ORGANISM   organism(Grandparent) -> animal(Parent) -> dog (Childs)
                                       2.ANIMALS                                            -> cat (Childs)
                                       2.DOG    
                                       3.CAT 
         */

        Dog dog = new Dog();
        Cat cat = new Cat();

        System.out.println("MY DOG IS ALIVE: " + dog.isAlive);   // INHERITADED FROM ORGANISM CLASS
        System.out.println("MY CAT IS ALIVE: " + cat.isAlive);
        System.out.println(" ");
        
        System.out.println("DOG'S COLOR IS: "+ dog.Color);
        System.out.println("CAT'S COLOR IS: " +cat.Color);
        System.out.println(" ");
        
        dog.Eating();        // INHERITADED FROM ANIMAL CLASS
        cat.Eating();

        System.out.println(" ");
        
            dog.speak();        // INHERITADED FROM DOG CLASS
            cat.speak();        // INHERITADED FROM CAT CLASS

    }
    
}
