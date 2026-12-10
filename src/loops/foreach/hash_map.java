package loops.foreach;

import java.util.HashMap;

// Hash Map Traversing by using for each
public class hash_map {
    static void main(String[] args) {
        // Hash Map declaration
        HashMap<String,String> map = new HashMap<>();
        // add value in Hash map with key
        map.put("mobile", "Samsung");
        map.put("Colour", "Black");
        map.put("price", "25000");

        // traverse keys
        System.out.print("Keys : ");
        for(String key : map.keySet()){
            System.out.print(key +",");
        }
        System.out.println();
        // traverse values
        System.out.print("Values : ");
        for(String value : map.values()){
            System.out.print(value+",");
        }
    }
}
