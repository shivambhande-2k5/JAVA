package OOP.OBJECT;

public class OBJECTS_1 {
    public static void main(String [] args){

        Car car =new Car() ;

        car.model  = "M4";      //WE CAN CHANGE THE INFORMATIONS 

        System.out.println(car.company + " ");
        System.out.println(car.price +  " ");
        System.out.println(car.model +  " ");

        car.modify();
        car.start();
        car.start();
    }
    
}
