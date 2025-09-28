package OOP.ABSTRACT;

public class ABSTRACT {
    public static void main (String []args){

        //ABSTRACT -->  'abstract' Classes can't be initialized directly .
                        // can contain 'abstract' methods. (Which must be implemented)
                        // can contain 'concrete' methods. (Which are inherited)

        // shapes shape = new shapes();   // ABSTRACT KA OBJECT NHI BANA SAKTE 

        Circle circle = new Circle (2);
        Rectangle rectangle = new Rectangle(10, 5);
        
        System.out.println(circle.area());
        System.out.println(rectangle.area()); 

        circle.display();
        rectangle.display();
        
    }
}
