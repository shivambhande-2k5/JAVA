package OOP.CONSTRUCTOR;

public class CONSTRUCTOR_2 {
    public static void main (String [ ] args){
        
                // Student student1 = new Student();
                // Student student2 = new Student();
                // System.out.println(student1.name);        // shivam
                // System.out.println(student2.name);        // shivam

        Student student1 = new Student("Shivam" , 21 ,05 , "MALE");
        Student student2 = new Student("Puja", 21 , 29 ,"FEAMLE");

        System.out.println(student1.name);        // Shivam
        System.out.println(student1.age);         // 21
        System.out.println(student1.roll_no);     // 05

        System.out.println(student2.name);        // Puja
        System.out.println(student2.age);         // 21
        System.out.println(student2.roll_no);     // 29

        student1.Action();             //Shivam is Studing !!
        student2.Action();             //Puja is Studing !!

        student1.Age();                //Shivam is 21 years old.
        student2.Age();                //Puja is 21 years old.

        student1.gender();            // Shivam's gender MALE        
        student2.gender();            // Puja's gender FEMALE

    }
}
