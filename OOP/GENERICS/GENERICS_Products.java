package OOP.GENERICS;

public class GENERICS_Products {
    public static void main (String [] args){

        Products<String, Integer> products1 = new Products<>("Vadapao" , 20);
        Products<String, Integer> products2 = new Products<>("Samosa" , 15);

        System.out.print(products1.getItem() + " ");
        System.out.println(products1.getPrice());
        
        System.out.print(products2.getItem() + " ");
        System.out.println(products2.getPrice());
        }
    }
    

