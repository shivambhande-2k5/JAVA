package OOP.FILE_HANDLING;

import java.io.FileWriter;

public class FILE_WRITING {
    public static void main (String [] args){
        
        // FileWriter = GOOD FOR SMALL AND MEDIUM SIZED FILES 
        // BufferWriter = BETTER PERFORMANCE FOR LARGE AMOUNT OF TEXT 
        // PrintWriter  = BEST FOR STRUCTURED DATA, LIKE REPORT OR LOGS 
        // FileOutputStream = BEST FOR BINARY FILES (IMAGES , AUDIO FILES ETC)

        // 1. FileWriter 👇

        String file_path = "C:\\Users\\shubh\\OneDrive\\Documents\\PROGRAMMING\\JAVA\\OOP\\FILEWRITING_TEST.txt" ;
        String content_in_txt_file = "I Like Pizza. \n VADAPAO KHA BE !!" ;

        try( FileWriter writer = new FileWriter(file_path)) {

            writer.write(content_in_txt_file);
    
            System.out.println("Done !!");
            
        } catch (Exception e) {
            System.out.println("Something went wrong!! ");
        }
    }
    
}
