package OOP.ARRAY_OF_OBJECT;

public class ARRAY_OF_OBJECT_4 { 
    public static void main(String[] args) {
        
    
    // ARRAY OF OBJECTS 

    SportCars sportcar1 = new SportCars("Porsche 911", "Black");
    SportCars sportcar2 = new SportCars("Ferrari", "Red");
    SportCars sportcar3 = new SportCars("Lamborghini", "Green");

    SportCars[] Display = {sportcar1 , sportcar2, sportcar3};    // ARRAY
     
    for(int i = 0 ; i < Display.length ; i++){
        Display[i].Statement();
    }


    }


    
}

