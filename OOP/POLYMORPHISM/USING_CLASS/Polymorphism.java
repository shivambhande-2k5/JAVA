package OOP.POLYMORPHISM.USING_CLASS;

public class Polymorphism {
    public static void main (String[] args){


        /*
            POLYMORPHISM --> "POLY"  = "MANY"
                             "MORPH" = "SHAPE"
                             OBJECTS CAN IDENTIFY AS OTHER OBJECTS.
                             OBJECTS CAN BE TREATED AS OBJECT OF A COMMON SUPERCLASS.

                             EG., DOG --> DOG , ANIMAL , ORGANISM , ETC 
        */

        Car car = new Car();
        Boats boats = new Boats() ;
        Bikes bikes = new Bikes() ;

        // Car[] cars =    {car, bikes, boats};    //❌ Boats cannot be converted to Car /  Bikes cannot be converted to Car 
        // Boats[] boats = {car, bikes, boats};    //❌ Car cannot be converted to Boats /  Bikes cannot be converted to Boats 
        // Bikes[] bikes = {car, bikes, boats};    //❌ Car cannot be converted to Bikes /  Boats cannot be converted to Bikes 

        Vehicle[] vehicle =  { car, bikes, boats };  // ✅ VEHICLE IS PARENT CLASS 

        for (Vehicle vehicles : vehicle){
            vehicles.Go();
        }

    }
    
}
