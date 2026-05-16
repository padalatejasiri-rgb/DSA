package com.queues.dsa;

import java.util.NoSuchElementException;

public class QueueWithLinked {
	
	ListNode head;
	ListNode tail;
	int size;
	
	//is empty operation
	public boolean isEmpty(){
		return head==null;
	}
	public void enqueue(int value) {
		ListNode newNode=new ListNode(value);
		
		if(tail==null) {
			head=tail=newNode;
		}else {
			tail.next=newNode;
			tail=newNode;
		}
		size++;
	}
	public int dequeue() {
		if(head==null) {
			throw new NoSuchElementException("no element found");
		}
		int number = head.val; //value read
		head= head.next;
		if(head==null) {
			tail=null;
		}
		size--;
		return number;
	}
	//select the element
	public int peek() {
		return head.val;
	}
	public static void main(String[] args) {
		QueueWithLinked obj = new QueueWithLinked();
		
		System.out.println("enqueue the element ");
		obj.enqueue(10);
		obj.enqueue(20);
		obj.enqueue(30);
		obj.enqueue(40);
		obj.enqueue(50);
		
		System.out.println("first element to retrive: "+obj.peek());
		System.out.println("size of element :"+obj.size);
		System.out.println("pop the element: "+obj.dequeue());
		System.out.println("pop the element: "+obj.dequeue());
		System.out.println("peeking the element after remover1: "+obj.peek());
		System.out.println("current size: "+obj.size);
		System.out.println("queue is empty or not: "+obj.isEmpty());
	}

}
