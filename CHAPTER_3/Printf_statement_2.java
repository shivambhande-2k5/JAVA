package CHAPTER_3;
public class Printf_statement_2 {
    public static void main(String[] args) {
        

        // Ek float value hamesha decimal ke baad 6 digits deta hai 
        // usko control karne ke liye 

        // %[flags][width][.precision][specifier-character]
        
        // PRECISION 

        /*
          + = Output a plus
          , = comma grouping separator 
          ( = negative numbers are enclosed in ()
          space = display a minus negaitve, space if positive

          0 = zero padding 
          number = right justified padding 
          negative number = lefgt justified padding 

         */

        double price1 = 3.14;
        double price2 = 100.02;
        double price3 = -40.12;

        double num1 = 2001.33;
        double num2 = 1005.02;
        double num3 = -80934.12;

        int id1 = 1;
        int id2 = 43;
        int id3 = 165;
        int id4 = 1334;


        System.out.printf("%.1f\n", price1);       //decimal ke baad kitne number 
        System.out.printf("%.2f\n", price2);
        System.out.printf("%.3f\n", price3);
        System.out.println("______________________________________________________________________________");
        System.out.printf("%+.1f\n", price1);      //number ke aage postive sign dega
        System.out.printf("%+.2f\n", price2);      
        System.out.printf("%+.3f\n", price3);        
        System.out.println("______________________________________________________________________________");
        System.out.printf("%,1f\n", num1);         // commas add krega jaise 10,100
        System.out.printf("%,.2f\n", num2);         
        System.out.printf("%,.3f\n", num3);        
        System.out.println("______________________________________________________________________________");
        System.out.printf("%(.1f\n", price1);
        System.out.printf("%(.2f\n", price2);
        System.out.printf("%(.3f\n", price3);     //negative ko bracket mein dalega 
        System.out.println("______________________________________________________________________________");
        System.out.printf("% .1f\n", price1);
        System.out.printf("% .2f\n", price2);
        System.out.printf("% .3f\n", price3);    //negative hoga toh negative dega agar postive hoga toh ek space ese hi dega 
        
        System.out.println("______________________________________________________________________________");
        System.out.println("______________________________________________________________________________");
        
        System.out.printf("%04d\n", id1);         // highest number 4 hai toh 04 se padding denege 
        System.out.printf("%04d\n", id2);
        System.out.printf("%04d\n", id3);        
        System.out.printf("%04d\n", id4);        
        
        System.out.println("______________________________________________________________________________");
        
        System.out.printf("%4d\n", id1);         // highest number 4 hai toh 4 se right padding denege 
        System.out.printf("%4d\n", id2);
        System.out.printf("%4d\n", id3);        
        System.out.printf("%4d\n", id4);        
        
        System.out.println("______________________________________________________________________________");
        
        System.out.printf("%-4d\n", id1);         // highest number 4 hai toh 4 se left padding denege 
        System.out.printf("%-4d\n", id2);
        System.out.printf("%-4d\n", id3);        
        System.out.printf("%-4d\n", id4);        
    }
}
