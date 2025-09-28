package METHODS;

public class variable_use_in_method {
    public static void main(String[] args) {    // 🏠 yaha se           
         
        String name = "Shivam" ;               // ye variable name niche wale method mai use nhi hoga error deta hai!!
        int age = 21; 
        HappyBirthday(name , age);  //call (PHONE HAI JO ISS GHAR SE DUSRE GHAR MAI DEKHTA HAI) 
        
    }                                          // 🏠 yaha tk mera ghar 

    static void HappyBirthday(String name, int age ){                           //🏚️ yaha se 
                        // yaha pe name kuch bhi likh sakte
                        
        System.out.printf("HAPPY BIRTHDAY %s BHAI !!\n", name);
        System.out.printf("teri age ho gyi : %d !!\n", age);
        System.out.println("HAPPY BIRTHDAY BHAI !!");
    }                                                      //🏚️ yaha tk dusre ka ghar
    
}
