package OOP.HASHMAPS;

import java.util.HashMap;

public class HASHMAPS {
    public static void main(String[] args) {

        // HASHMAPS = A data structure that store key value pairs

        HashMap<String , Integer> hashMap = new HashMap<>();

        hashMap.put("Vadapao" , 20);
        hashMap.put("Samosa", 15);
        hashMap.put("Kachori", 15);
        hashMap.put("Pattis", 25);

        hashMap.remove("Kachori");

        System.out.println(hashMap);
        System.out.println(hashMap.get("Samosa"));

        System.out.println(hashMap.containsKey("Banana"));      // false
        System.out.println(hashMap.containsKey("Pattis"));      // true

        System.out.println(hashMap.containsValue(25));      // true
        System.out.println(hashMap.containsValue(20));      // true

        System.out.println(hashMap.size());
    }
    
}
