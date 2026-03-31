package org.example;

import java.util.ArrayList;

public class AL {
    public static void main(String[] args) {

        // Create ArrayList of Integer type
        ArrayList<Integer> list = new ArrayList<>();

        list.add(0);
        list.add(6);
        list.add(20);

        // Print full list
        System.out.println("Initial List: " + list);

        // Get element at index 1
        int element = list.get(1);
        System.out.println("Element at index 1: " + element);

        // Add element at specific index (O(n) due to shifting)
        list.add(0, 30);
        System.out.println("After adding 30 at index 0: " + list);

        // Remove element at index 2 (O(n) due to shifting)
        list.remove(2);
        System.out.println("After removing index 2: " + list);

        // Get size of list (O(1))
        int size = list.size();
        System.out.println("Size of list: " + size);

        // Loop using index (safe loop condition)
        System.out.println("Using normal for loop:");
        for (int i = 0; i < size; i++) {
            System.out.println(list.get(i));
        }

    }
}