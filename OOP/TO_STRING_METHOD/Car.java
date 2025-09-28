package OOP.TO_STRING_METHOD;

public class Car {

    String Company ; 
    String Name  ;
    int Year ; 
    String Color ;

    Car(String Comany , String Name , int Year , String Color){
        
        this.Company = Comany ;
        this.Name = Name ;
        this.Year = Year ;
        this.Color = Color ;
        
    }
    @Override
    public String toString (){         // YE DIRECT INFORMATION DEGA CAR1 KO AGAR YE NHI KIYA TOH MEMORY ADDRESS DEGA!

        return this.Company + " " + this.Name + " " + this.Year + " " + this.Color ;
    }
    
}
