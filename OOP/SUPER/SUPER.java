package OOP.SUPER;

public class SUPER {
    public static void main (String [] args){

        // SUPER --> REFERS TO THE PARENT CLASS (SUBCLASS / CHILD CLASS <-- SUPERCLASS) 
        // USED IN CONSTRUCTORS AND METHODS OVERRIDING
        // CALL THE PARENT CONSTRUCTOR TO INITIALIZE ATTRIBUTES

        /* YAHA PE PERSON EK PARENT CLASS HAI ISME FIRST AUR LAST ATTRIBUTES CHAHIYE 
         * AGAR YAHI SAME ATTRIBUTES HUME CHILD CLASS (STUDENT) KO DENA HAI TAB SUPER USE KRTE HAI ...🐥
         */

        Person person = new Person("SHIVAM" , "BHANDE");
        Student student1 = new Student("SHUBHAM" ,"BHANDE" , 40) ;

        System.out.println(person.first);
        
        person.Display();
    }



}