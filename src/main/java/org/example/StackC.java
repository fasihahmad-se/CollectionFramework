package org.example;

import java.util.Stack;

public class StackC {
    public static void main(String[] args) {
        Stack<Integer> stack=new Stack<>();
        stack.push( 44);
        stack.push(55);
        stack.push(89);
        stack.push(0);
        System.out.println(stack);
        System.out.println(stack.peek());

        stack.pop();
        System.out.println(stack);
        System.out.println("Stack is Empty :" + stack.empty());
        System.out.println("The element is on: "+ stack.search(44));
    }
}
