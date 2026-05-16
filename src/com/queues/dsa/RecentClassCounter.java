package com.queues.dsa;

public class RecentClassCounter {

    Node front, rear;
   // Add recent call
    public int ping(int t) {

        Node newNode = new Node(t);

        // Insert into queue
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        // Remove calls older than t - 3000
        while (front != null && front.data < t - 3000) {
            front = front.next;
        }

        // If queue becomes empty
        if (front == null) {
            rear = null;
        }

        // Count elements
        int count = 0;
        Node temp = front;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }

    public static void main(String[] args) {

        RecentClassCounter rc = new RecentClassCounter();

        System.out.println(rc.ping(1));    
        System.out.println(rc.ping(100));   
        System.out.println(rc.ping(3001));  
        System.out.println(rc.ping(3002));  
        System.out.println(rc.ping(7000));  
    }
}
