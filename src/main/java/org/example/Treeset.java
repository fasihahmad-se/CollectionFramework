package org.example;

import java.util.TreeSet;
import java.util.*;
public class Treeset {
    public static void main(String[] args) {
        TreeSet<Integer> tree = new TreeSet<>();

        // Adding some elements
        tree.add(14);
        tree.add(77);
        tree.add(2);
        tree.add(0);

        // Printing elements (will be sorted automatically)
        System.out.println(tree);
        System.out.println("Output from the iterator");
        Iterator it= tree.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}