package OOP.INTERFACE;

public class Interface {
    public static void main(String [] args){

        // INTERFACE --> SIMILAR TO THE ABSTRACT METHOD... 

        /* 
            [2 interfaces ] --> 1.Prey (void flee) --------> 1. fish (public void flee())
                                                             2. Rabbit (public void flee())

                                2.Predator (void hunt) ----> 1. fish (public void hunt())
                                                             2. Hawk (public void hunt())


            DO INTERFACES BANAYI HAI JISME 1 -1 METHOD FIX KIYA HAI (void flee) / (void hunt) YE DONO KO 
            3 DIFFERENT CLASSES MAI USE KIYA HAI (implement) USE KRKE                                            
         */

        Rabbit rabbit = new Rabbit ();
        Hawk hawk = new Hawk();
        Fish fish = new Fish ();
    

        rabbit.flee();
        hawk.hunt();
        fish.flee();
        fish.hunt();

    }
    
}
