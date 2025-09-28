package OOP.AGGREGATION;

public class Book {

    String Name ;
    int Pages   ; 

    Book(String Name, int Pages){

        this.Name = Name ;
        this.Pages = Pages ;     
    }
    String DisplayInfo(){
        return this.Name + " (" + this.Pages + " " + "pages )" ; 
    }
    }
    
