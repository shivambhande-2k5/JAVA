package OOP.SETTER_GETTER;

public class SETTER_GETTER {
    public static void main(String[] args) {
        
        // THEY HELP PROTECT OBJECT DATA AND RULES FOR ACCESSING OR MODIFY THEM.
        // SETTER = METHOD THAT MAKE THE FIELD WRITABLE
        // GETTER = METHOD THAT MAKE THE FIELD READABLE


        Car car = new Car("PORSCHE_911" , 31900000);

            car.setName("BMW M5");       // ✅ USE OF SETTER 
            car.setPrice(20000000);      // ✅ USE OF SETTER

       //car.Name = "BMW_M5";   // WE CAN CHANGE THE NAME AND PRICE AFTER ASSIGNING...
                               // TO AVOID THIS USE "Private"

        System.out.print(car.getName() + " " +  car.getPrice());   // ✅ USE OF GETTER

    }
}
