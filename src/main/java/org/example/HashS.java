package org.example;
import java.util.*;
import java.util.Iterator;
public class HashS {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(3);
        set.add(5);
        set.add(9);
        set.add(90);

        System.out.println(set);

        if (set.contains(3)) {
            System.out.println("Set  contains the number" + set);
        }
        set.remove(90);
        System.out.println("After removing 90 from the set " + set);

        System.out.println("Output from the iterator :");

        Iterator it= set.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}

