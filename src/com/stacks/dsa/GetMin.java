package com.stacks.dsa;

import java.util.Stack;

public class GetMin {
	
	//create two stacks
	Stack<Integer> stack = new Stack();
	Stack<Integer> minStack = new Stack();
	
	//publishing operation
	public void pushing(int val) {
		stack.push(val); //insert into main stack
		if(minStack.isEmpty() || val<=minStack.peek()) {
			minStack.push(val);
		}
	}
	//pop operation
	public void popping() {
		if(stack.peek().equals(minStack.peek())) {
			minStack.pop();
		}
		stack.pop();
	}
	//peek operation
	public int topEle() {
		return stack.peek();
	}
	//get min ele
	public int getMin() {
		return minStack.peek();
	}
	public static void main(String[] args) {
		GetMin gm = new GetMin();
		gm.pushing(5);
		gm.pushing(-3);
		gm.pushing(0);
		gm.pushing(-2);
		gm.pushing(4);
		
		System.out.println("top element: "+gm.topEle());
		System.out.println("get minimum: "+gm.getMin());
		gm.popping();
		System.out.println("top element: "+gm.topEle());
		System.out.println("get min: "+gm.getMin());
	}

}
