package org.example;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class Linkedhash {
    public static void main(String[] args) {

        // LinkedHashMap preserves insertion order
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Pakistan", 33);
        linkedHashMap.put("India", 44);
        linkedHashMap.put("US", 56);

        System.out.println("Original LinkedHashMap:");
        System.out.println(linkedHashMap);

        System.out.println("\nOutput using Iterator and removing US if present:");

        Iterator<Map.Entry<String, Integer>> it = linkedHashMap.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();

            // Remove US safely
            if (entry.getKey().equals("US")) {
                it.remove();
                System.out.println("Removed key US from the map.");
                continue;
            }

            // Print remaining entries
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\nLinkedHashMap after removal:");
        System.out.println(linkedHashMap);

//        for(Map.Entry<String,Integer> entry : linkedHashMap.entrySet()){
//            System.out.println(entry.getKey() +" "+ entry.getValue());
//        }
    }
}
