package OOP.STATIC;

public class STATIC_5 {
    public static void main (String[] args){

        Friends friend1 = new Friends("PUJA");
        Friends friend2 = new Friends("OP");
        // Friends friend3 = new Friends("SPONGEBOB");

        System.out.println(friend1.Name);
        System.out.println(friend1.numOfFriends);   // WHEN int numOfFriends IS NON-STATIC (OUTPUT = 1)
                                                    // WHEN int numOfFriends IS STATIC (OUTPUT = 2)
        System.out.println(friend2.Name);
        System.out.println(friend2.numOfFriends);   // WHEN int numOfFriends IS NON-STATIC (OUTPUT = 1) 
                                                    // WHEN int numOfFriends IS STATIC (OUTPUT = 2)
        System.out.println( "  ");
        System.out.println(Friends.numOfFriends);

    }
    


}
