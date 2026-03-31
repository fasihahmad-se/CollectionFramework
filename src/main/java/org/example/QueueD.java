package org.example;

import java.util.LinkedList;
import java.util.Queue;

public class QueueD {
    public static void main(String[] args) {
        Queue<Integer> queue= new LinkedList<>();
        queue.add(33);
        queue.add(45);
        queue.add(90);
        queue.add(0);
        System.out.println(queue);
        System.out.println("The head of the queue is "+" "+queue.element());
        System.out.println(queue.peek());//returns the first element
        System.out.println(queue.remove());
        System.out.println(queue.offer(800));// add element if there is capacity to do so
        System.out.println(queue);
        System.out.println(queue.poll());// retrieve and remove the head element
        System.out.println(queue);
        System.out.println(queue.element());// retrieve but dont remove the head of the element
    }

}
