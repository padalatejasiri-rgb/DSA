package com.stacks.dsa;

public class StackUsingLinkedList {
	ListNode head;
	
	public StackUsingLinkedList() {
		head = null;
	}
	
	public void push(int value) {
		ListNode node = new ListNode(value);
		node.next = head;
		head = node;
	}
	public int pop() {
		int number = head.val;
		head = head.next;
		return number;
	}
	public int peek() {
		return head.val;
	}
	public boolean isEmpty() {
		return head == null;
	}
	public static void main(String args[]) {
		StackUsingLinkedList stack = new StackUsingLinkedList();
		
		stack.push(67);
		stack.push(78);
		stack.push(89);
		
		System.out.println(stack.peek());
		stack.pop();
		System.out.println(stack.peek());
	}
	

}
