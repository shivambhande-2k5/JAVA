package OOP.POLYMORPHISM.USING_INTERAFACE;

public class Polymorphism {
    public static void main(String [] args){

        // POLYMORPHISM --> USING INTERFACE (SAME AS CLASS NO CHANGES)

        // Animals animals = new Animals();  // CANT MAKE OJECTS DUE TO ABSTRACT ❌

        Dog dog = new Dog();
        Bird bird = new Bird();

        // Dog[] dogs = { dog, bird };           // Bird cannot be converted to Dog ❌
        // Birds[] birds = { dog, bird };        // Dog cannot be converted to Birds ❌

        Animals [] animals = {dog, bird} ;

        for (Animals animal : animals ){
            animal.Go();
        }


    }
    
}
