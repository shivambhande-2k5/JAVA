package OOP.SETTER_GETTER;

public class Car {

    private String Name ;     // PRIVATE
    private int Price ;       // PRIVATE

    Car(String Name , int Price){
        
        this.Name = Name ;
        this.Price = Price ; 

    }

    String getName (){           // GETTER 
        return this.Name ;
    }
    int getPrice (){             // GETTER 
        return this.Price ;
    }

    void setName (String Name){
        this.Name = Name ;
    }

    void setPrice(int Price){
        this.Price = Price ;
    }

    
}
