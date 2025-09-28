package CHAPTER_3;
public class Printf_statement {
    public static void main(String[] args) {
        

        // printf( ) = is a method used to format output 

        // %[flags][width][.precision][specifier-character]

        String name = "Badak";
        char firstletter = '$';
        int age = 21;
        double height = 60.5;
        boolean isEmployed = true;

        System.out.printf("Hello %s\n", name );                                    // %s for String
        System.out.printf("The firstlettter of your name is: %c\n", firstletter);  // %c for char
        System.out.printf("You are %d Years old \n", age);                         // %d for int 
        System.out.printf("You are %f inches tall \n", height);                    // %f for double
        System.out.printf("Employed : %b\n", isEmployed);                          // %b for boolean

        System.out.printf("%s is very talkative and its age is %d\n", name ,age );


    }


}
