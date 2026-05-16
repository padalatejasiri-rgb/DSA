package com.queues.dsa;

import java.util.Stack;

public class Queuewithstack {
	//two stacks creation
	Stack<Integer> input = new Stack();
	Stack<Integer> output = new Stack();
	
	//inserting the data
	public void enqueue(int val) {
		input.push(val);
	}
	//peek operations
	public int peek() {
		if(output.isEmpty()) {
			while(!input.isEmpty()) {
				output.push(input.pop());
			}
		}
		return output.peek();
		
	}
	//removing element
	public int dequeue() {
		peek();
		return output.pop();
	}
	//empty condition
	public boolean isEmpty() {
		return input.empty() && output.empty();
	}
	public static void main(String[] args) {
		Queuewithstack qs = new Queuewithstack();
		qs.enqueue(10);
		qs.enqueue(20);
		qs.enqueue(30);
		qs.enqueue(40);
		qs.enqueue(50);
		
		System.out.println("peek the element: "+qs.peek());
		System.out.println("pop the element: "+qs.dequeue());
		System.out.println("peek again: "+qs.peek());
		
	}
}
