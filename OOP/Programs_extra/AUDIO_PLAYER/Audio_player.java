package OOP.Programs_extra.AUDIO_PLAYER;
import java.io.File ;
import java.io.IOException;
import java.util.Scanner;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Audio_player {
    public static void main(String[] args) {
        

        String File_Path = "C:\\Users\\shubh\\OneDrive\\Documents\\PROGRAMMING\\JAVA\\OOP\\Programs_extra\\AUDIO_PLAYER\\For Our Friends - Telecasted.wav" ;
        File file = new File(File_Path) ;

        try (AudioInputStream audiostream = AudioSystem.getAudioInputStream(file)){      // Audio input krta hai

            Scanner scanner = new Scanner(System.in);

            Clip clip = AudioSystem.getClip();             // ITS AN AUDIO PLAYER i.e CLIP 
            clip.open(audiostream);                        // input ko open krta haii 
            String response = "" ;

            while(!response.equals("Q")){                 // WHILE loop se hi pura gana chal pata hai+
                
                System.out.println("P for Play");
                System.out.println("S for Stop");
                System.out.println("R for Reset");
                System.out.println("Q for Quit");
                System.out.println("");
                
                response = scanner.next().toUpperCase();

                switch(response){

                  case "P" -> clip.start();                           // START
                  case "S" -> clip.stop();                            // STOP
                  case "R" -> clip.setMicrosecondPosition(0);         // RESET
                  case "Q" -> clip.close();                           // QUIT
                  default -> {
                    System.out.println("Invalid choice \n");
                  }
                    
                }
                System.out.println();
                       
                }
        }
        catch (IOException e) {
            System.out.println("Something went wrong ! ");
        }
        catch(UnsupportedAudioFileException e){
            System.out.println("This file type is not supported!");
        }
        catch (NullPointerException e){
            System.out.println("This audio file is null !");
        }
        catch(LineUnavailableException e){
            System.out.println("This this file Is Unavailable");
        }
    }   
}
