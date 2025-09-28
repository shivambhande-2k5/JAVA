package OOP.WRAPPER_CLASS.OOP.WRAPPER_CLASS;


public class WRAPPER_CLASS {
    public static void main(String[] args) {
        
        // WRAPPER --> It allows us to use primitive values(int , boolean , double , char) 
        //             to be used as objects.Wrap them into an Obejct
    
    // AUTOBOXING --> Wrapping a value into an Object ..

    Integer a = 1234 ;        // Integer a = new Interger(1234) ;
    Double b = 3.14 ;         //Double b = new Double(3.14);
    Character c = '$' ;       // Character c = new Character('$') ;
    Boolean d  = true ;       // Boolean d  = new Boolean (true) ;

    // UNBOXING --> Taking a object having a value and assigning it to other object !

    int x1 = a ;      
    double x2 = b ;
    char x3 = c ;
    boolean x4 = d ;

    System.out.println(x1);
    System.out.println(x2);
    System.out.println(x3);
    System.out.println(x4);

    String a1 = Integer.toString(123) ;    // 🔴 INTEGER VALUE INTO STRING
    String b1 = Double.toString(3.14) ;
    String c1 = Character.toString('@') ;
    String d1 = Boolean.toString(false) ;

    String all = a1+ b1+ c1+ d1 ; 

    System.out.print (all) ;
    
    int a2    = Integer.parseInt("2222");
    double b2 = Double.parseDouble("5.212");
    char c2   = "pizza".charAt(0);
    boolean d2= Boolean.parseBoolean("true");

    // String all2 = a2 + b2 + c2 + d2 ; 

    // System.out.println(all2);
    
    


    

}
}