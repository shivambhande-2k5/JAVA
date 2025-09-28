package OOP.OVERLOADED_CONSTRUCTOR;

public class OVERLOADED_CONSTRUCTOR_3 {

    public static void main (String [] args ){

        /* 
        OVERLOADED CONSTRUCTOR = Allows a class to have a multiple constructors
                                    with different parameters lists.
                                    Enable object to be initialized in various ways.

                        CHECK USER.java 😀🙂
        */

        User user1 = new User("Shivam");                                    // CONSTRUCTOR 1 KA USE 
        User user2 = new User("Pandu" , "AnduPandu123@gmail.com");          // CONSTRUCTOR 2 KA USE 
        User user3 = new User("Puju" , "RadkuBolte29@gmail.com " , 2912);   // CONSTRUCTOR 3 KA USE 
        User user4 = new User();

        System.out.println("USERNAME OF 1ST CANDIDATE : " + user1.Username);      
        System.out.println("EMAIL OF 1ST CANDIDATE    : " + user1.Email);
        System.out.println("PASSWORD OF 1ST CANDIDATE : " + user1.Password);
        System.out.println("");
        
        System.out.println("USERNAME OF 2ND CANDIDATE : " + user2.Username);
        System.out.println("EMAIL OF 2ND CANDIDATE    : " + user2.Email);
        System.out.println("PASSWORD OF 2ND CANDIDATE : " + user2.Password);
        System.out.println("");
        
        System.out.println("USERNAME OF 3RD CANDIDATE : " + user3.Username);
        System.out.println("EMAIL OF 3RD CANDIDATE    : " + user3.Email);
        System.out.println("PASSWORD OF 3RD CANDIDATE : " + user3.Password);
        System.out.println("");

        System.out.println("USERNAME OF 4TH CANDIDATE : " + user4.Username);
        System.out.println("EMAIL OF 4TH CANDIDATE    : " + user4.Email);
        System.out.println("PASSWORD OF 4TH CANDIDATE : " + user4.Password);
        System.out.println("");

        




    }
    
}
