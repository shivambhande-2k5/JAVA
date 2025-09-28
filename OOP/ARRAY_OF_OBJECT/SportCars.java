package OOP.ARRAY_OF_OBJECT;

public class SportCars {
    
    String Name ;
    String Color ;

    SportCars (String Name , String Color){ 

    this.Name = Name ;
    this.Color = Color ; 

    }
    void Statement (){

        System.out.println("You drive the "+ this.Color +" " + this.Name);

    }
}
