package OOP.METHOD_OVERRIDING;

public class Method_Overriding {

    public static void main (String[] args){

        //METHOD OVERRIDING KA USE TB KRTE HAI JB AGAR KOI SAME METHOD ALAG ALAG CLASS MAI USE HO RHI HO PR 
        // KISI EK METHOD MAI ISKA USE ALAG KRNA HO TB HUM USS METOD KO OVERRIDE KR SAKTE HAI 

        Animals animal = new Animals();
        Dog dog = new Dog();
        Horse horse = new Horse();
        Fish fish = new Fish();

        dog.Action();             // DOG CAN RUN
        horse.Action();           // HORSE CAN RUN 
        fish.Action();            // FISH CAN'T RUN      

    }
    
}
