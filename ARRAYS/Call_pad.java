package ARRAYS;

public class Call_pad {
    public  static void main (String [] args){

        char [][] Dial = { {'1','2','3'},
                           {'4','5','6'},
                           {'7','8','9'},
                           {'*','0','#'}};

        for (char[] numbers : Dial) {
            for (char characters: numbers){
                System.out.print(characters + "  ");
            }
        System.out.println();
        }                 
    }
}
