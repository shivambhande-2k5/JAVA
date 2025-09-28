package CHAPTER_3;


public class String_methods {
    public static void main(String[] args) {

        String name = "password";                 //shivama

        int length = name.length();               // Shivama mai kitne letters hai batata hai !
        char letter = name.charAt(0);              // 0 pe kya hai vo dega
        int index = name.indexOf("s");            // a ki position dega
        int lastIndex = name.lastIndexOf("s");     // last se jo "a" hai uski position 

        // name = name.toUpperCase();               // sb capital karega !
        name = name.toLowerCase();                 // sb small karega !
        name = name.trim();                        // Extra space remove karega!
        name = name.replace("a","o");

        System.out.println(length);           
        System.out.println(letter);           
        System.out.println(index);           
        System.out.println(lastIndex);           
        System.out.println(name);           
        System.out.println(name.isEmpty());          // empty string he ya nhi !  

        if (name.contains(" ")){                     // spaces check krega ! 

            System.out.println("your name contains space! ");         
        }
        else{
            System.out.println("your name dont have any space! ");
            
        }

        if ( name.equalsIgnoreCase("password")){          // bina capital small check krta hai
            System.out.println("You are my mandbadak !");

        }
        else{
            System.out.println("Kon hai tu ? ");
        }
    }
    
}
