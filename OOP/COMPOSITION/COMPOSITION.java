package OOP.COMPOSITION;

public class COMPOSITION {
    public static void main (String [] args){

        // COMPOSITION --> REPRESENTS THE "PART OF" RELATIONSHIP BETWEEN OBJECTS... 
                    //    EG., AN ENGINE IS A "PART OF" A CAR

        Car car = new Car("Mercedes" ,"Black" , "V8" ) ; 

        System.out.println(car.model);
        System.out.println(car.Color);
        System.out.println(car.engine.type);

        car.engine.start();

    }
    
}
