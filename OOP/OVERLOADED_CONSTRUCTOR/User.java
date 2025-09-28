package OOP.OVERLOADED_CONSTRUCTOR;

public class User {

    String Username ;
    String Email    ; 
    int Password    ;
    

    // OVERLOADING MATLB EK HI CONSTRUCTOR KO SAME NAAM SE BANA SAKTE HO 
    // THODE UPDATES KI SAATH

    User(String Username ){            // CONSTRUCTOR 1
        this.Username = Username ;
        this.Email    = "NOT FILLED" ;
        this.Password = 0 ;
       
    } 

    User(String Username, String Email ){  // CONSTRUCTOR 2

        this.Username = Username ;
        this.Email    = Email  ;
        this.Password = 0 ;
       
    } 

    User(String Username , String Email , int Password){ // CONSTRUCTOR 3

        this.Username = Username ;
        this.Email    = Email ;
        this.Password = Password ;
       
    } 
    User( ){                                // CONSTRUCTOR 4
        this.Username = "GUEST" ;
        this.Email    = "NOT FILLED" ;
        this.Password = 0 ;
       
    } 
    
}
