package org.example;

public class LL {

    Node head;

    class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    public void addFirst(String data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    public void addLast(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }

    public void deleteF() {
        if (head == null) {
            System.out.println("Linked list is empty .");
            return;
        }
        head = head.next;
    }

    public void deleteL() {
        if (head == null) {
            System.out.println("Linked list is empty");
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node secondlast = head;
        Node last = head.next;
        while (last.next != null) {

            last = last.next;
            secondlast = secondlast.next;
        }
        secondlast.next = null;
    }

    public void printList() {
        Node curr = head;

        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("NULL");
    }

    public void countNodes() {
        Node temp = head;   // start from head
        int count = 0;

        while (temp != null) {
            count++;            // count current node
            temp = temp.next;   // move to next node
        }
        System.out.println(count);
    }

    public void findMiddle(){
        if(head==null){
            System.out.println("Linked list in Empty");
            return;
        }
        Node slow=head;
        Node fast=head;
        while (fast!=null && fast.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
        }
        System.out.println("The middle of the linked list is "+slow.data);
        }
    public void delmiddle() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node slow = head;
        Node fast = head;
        Node prev=null;

        while (fast != null && fast.next != null) {
            prev=slow;
            slow = slow.next;        // move 1 step
            fast = fast.next.next;   // move 2 steps
        }
    prev.next=slow.next;
    }

    public static void main(String[] args) {
        LL list = new LL();

        list.addFirst("1");
        list.addFirst("3");
        list.addFirst("4");
        list.addFirst("9");
        list.addFirst("34");
        list.addLast("8");
        list.printList();
//        System.out.println("After deleting the first node :");
//        list.deleteF();
//        list.printList();
//
//        System.out.println("After deleting the last node :");
//        list.deleteL();
//        list.printList();
        System.out.println("The size of the Node is ");
        list.countNodes();
        System.out.println("Middle of the Linked list");
        list.findMiddle();
        System.out.println("After deleting the middle of the node :");
        list.delmiddle();
        list.printList();
    }
}