package OOP.COMPOSITION;

public class Car {

    String model ;
    String Color ;
    Engine engine ;

    Car (String model, String Color , String engineType){

        this.model = model ;
        this.Color = Color ; 
        this.engine = new Engine(engineType) ;

    }
    
}
