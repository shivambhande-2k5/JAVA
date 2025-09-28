package OOP.ANONYMOUS_CLASS;

public class ANONYMOUS_CLASS {
    public static void main(String[] args){

        // Anonymous class --> A class doesnt have a name. 
        //                     Cant be reused.
        //                     Add custom behaviour without having to create a new class 

    // Talking_dog talkinDog = new Talking_dog();    
       Dog dog1 =new Dog();
       Dog dog2 =new Dog(){
                              void Speak(){
                                System.out.println("Talking dog says ' KI HAAL HAI '");
                              } 
                          
                          
                            };
    
    // talkinDog.Speak();
       dog1.Speak();
       dog2.Speak();

    }
    
}
