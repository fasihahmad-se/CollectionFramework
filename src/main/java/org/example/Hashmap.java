package org.example;
import java.util.*;

public class Hashmap {
    public static void main(String[] args) {
        HashMap<String,String> hashmap = new HashMap<>();
        hashmap.put("Pakistan","Urdu");
         hashmap.put("US","English");

        hashmap.remove("US");
//       int hash= hashmap.hashCode();
        System.out.println("HashCode of Hashmap is :");
        System.out.println(hashmap.hashCode());
//        hashmap.put("China",40);
//        hashmap.put("Africa",900);
//        hashmap.remove("Pakistan",30);

        System.out.println(hashmap);
//        System.out.println(hashmap.get("Africa"));
//
//        System.out.println(hashmap.keySet());
//        if(hashmap.containsKey("Africa")){
//            System.out.println("Map contains the Key");
//        } else {
//            System.out.println("Key not Found");
//        }
        Iterator<Map.Entry<String, String>> it = hashmap.entrySet().iterator();
        for (Map.Entry<String, String> entry : hashmap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue() );

        }
    }
}