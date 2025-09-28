package ARRAYS;

public class Arrays_2D {
    public static void main (String [] args){

        String[] Biscuits = {"Parle", "Monaco" , "Oreo" , "Good Day"}; 
        String[] Waffers = {"Chips", "Aloo sev" , "Kurkure" , "Wheels"}; 
        String[] Chocolates = {"Pulse", "Ecliers" , "Center fruit" , "Candy man"}; 
    
        String [][] Items = {Biscuits,Waffers,Chocolates};

        for (String [ ] Category : Items){
            for (String Item : Category){
                System.out.print(Item + " ");
            }
            System.out.println(" ");
        }
        }
    }

