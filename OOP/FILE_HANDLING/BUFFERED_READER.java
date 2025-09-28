package OOP.FILE_HANDLING;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader ;
import java.io.IOException;   


public class BUFFERED_READER {
    public static void main(String [] args){

        // BufferedReader + FileReader 

        // Path lete time hamesha \\ hona chahiye 

        String file_path = "C:\\Users\\shubh\\OneDrive\\Documents\\PROGRAMMING\\JAVA\\OOP\\FILE_HANDLING\\FOR_READ_BUFFER_AND_FILEREADER.txt" ;

        // FileReader fileReader = new FileReader(file_path) ;
     
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(file_path))){

            String Line ; 
            while ((Line = bufferedReader.readLine()) != null) { 
                System.out.println(Line);
            }

        }
        catch(FileNotFoundException e) {
            System.out.println("File not found !! ");

        }
        catch (IOException e){
            System.out.println("Something went wrong ! ");
        }
    }
    
}
