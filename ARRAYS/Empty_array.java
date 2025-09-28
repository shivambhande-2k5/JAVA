package ARRAYS;

public class Empty_array {
    public static void main (String [] args ){

        String[] foods = new String[2];       

        // ☝️ISKA MEANING HAI KI EK ARRAY HAI JISME BS 2 ELEMENT KE LIYE SPACE HAI !!

        foods[0] = "Pizza";    // ARRAY KA FIRST ELEMEMT ASSIGN KIYA 
        foods[1] = "Samosa";    // ARRAY KA SECOND ELEMEMT ASSIGN KIYA 
        foods[2] = "Vada pao";    // ❌ ( space nhi hai 3 element ke liye )
        
        for (int i = 0; i <= foods.length ; i ++){  // ELEMENTS KO PRINT KIYA
            System.out.println(foods[i]);
        }







    }
}
