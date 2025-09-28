package CHAPTER_2;
public class D_Math_built_in {
    public static void main(String[] args){

        System.out.println(Math.PI);     // value of PI
        System.out.println(Math.E);      // value of Exponential 
        
        Double result;                      // Needs Double Not int
        int result1;                       
        Double result2;
        long result3;                    
        double result4;                     
        Double result5;                     
        Double result6;                     
        Double result7;                     

        result = Math.pow(2,6);         // 2^6
        result1 = Math.abs(-100);       // converts negative into positive int (int if you pass integer else Double)
        result2 = Math.sqrt(3);         // under root 
        result3 = Math.round(3.14);
        result4 = Math.ceil(3.14);
        result5 = Math.floor(3.14);
        result6 = Math.max(10.0, 20.0);
        result7 = Math.min(10.0, 20.0);

        System.out.println(result);
        System.out.println(result1);
        System.out.println(result2);
        System.out.println(result3);
        System.out.println(result4);
        System.out.println(result5);
        System.out.println(result6);
        System.out.println(result7);
    
    }

}
