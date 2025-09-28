package CHAPTER_3;

public class Sub_strings {
    public static void main(String[] args) {
        
        // substring() = A method used to extract a portion of a string !
        //                          string.substring(start, end)

        String email = "fake123@gmail.com";

        //MANUALLY CHANGING THE INDEX 

        String username = email.substring(0,7);    // gmail se username de rha hai ... pr manually hai sb kuch 
        String domain = email.substring(8,17);     // Or email.substring(8);

        System.out.println(username);
        System.out.println(domain);

        //FLEXIBLE 

        String username1 = email.substring(0,email.indexOf("@"));    // gmail se username de rha hai ... pr manually hai sb kuch 
        String domain1 = email.substring(email.indexOf("g"));     // Or email.substring(8);

        System.out.println(username1);
        System.out.println(domain1);




    }
}
