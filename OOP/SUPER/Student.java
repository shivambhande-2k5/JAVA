package OOP.SUPER;

public class Student extends Person {
    
    int marks   ;

    Student (String first ,String last, int marks){
        super(first ,last) ;
        this.marks = marks ; 

    }
    void Result(){

        System.out.println("");
    }
    }


