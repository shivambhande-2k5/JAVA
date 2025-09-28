package OOP.CONSTRUCTOR;

public class Student {
    
    // String name = "Shivam"  ;       // ISKA MATLAB SARE STUDENTS KE NAAM SHIVAM HONGE
    String name   ;
    int age       ;
    int roll_no   ; 
    String gender ; 
    

    Student (String name , int age , int roll_no , String gender){      //CONSTRUCTOR

        this.name = name ;
        this.age = age ;
        this.roll_no = roll_no ;
        this.gender = gender ;
       
    }

    void Action() { 
        System.out.println(this.name + " is Studing !!");
    }

    void Age(){
        System.out.println(this.name + " is " + this.age +" years old.");
    }
    void gender() { 
        System.out.println (this.name + "'s gender "+this.gender  );
    }
}



