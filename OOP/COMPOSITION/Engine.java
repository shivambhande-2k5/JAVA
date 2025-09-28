package OOP.COMPOSITION;

public class Engine {

    String type ; 

    Engine (String type){
        this.type = type ;    

    }
    void start(){
        System.out.println("YOU START THE " + this.type + " ENGINE!" );
    }    
}
