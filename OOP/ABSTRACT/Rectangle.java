package OOP.ABSTRACT;

public class Rectangle extends shapes {
    int length;
    int width;

    Rectangle(int length , int width){
        this.length = width ; 
        this.width = width ; 
    }
    @Override
    double area(){
        
        return  length* width ;
    }
    @Override
    void display (){
        System.out.println("This is a Rectangle !! ");
    }
}
