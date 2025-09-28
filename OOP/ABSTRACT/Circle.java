package OOP.ABSTRACT;

public class Circle extends shapes {

    double radius;

    Circle(double radius){
        this.radius = radius ; 
    } 
    @Override
    double area(){

        return 3.14 * radius * radius ;

    }

    @Override
    void display (){
        System.out.println("This is a Circle !! ");
    }
}
