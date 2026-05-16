package com.linkedlists.dsa;

public class DoubleLinkedList {
	int val;
	DoubleLinkedList prev;
	DoubleLinkedList next;
	
	public DoubleLinkedList(int data) {
		
		this.val=data;
		prev = null;
		next = null;
	}
	public void traverseAtBeg(DoubleLinkedList node) {
		while(node.prev!=null) {
			node=node.prev;
		}
		while(node!=null) {
			System.out.print(node.val+" ");
			node=node.next;
		}
		System.out.println();
	}
	public void traverseAtEnd(DoubleLinkedList node) {
		while(node.next!=null) {
			node=node.next;
		}
		while(node!=null) {
			System.out.print(node.val+" ");
			node=node.prev;
		}
		System.out.println();
	}
	public static void main(String[] args) {
		DoubleLinkedList d1=new DoubleLinkedList(8);
		DoubleLinkedList d2=new DoubleLinkedList(20);
		DoubleLinkedList d3=new DoubleLinkedList(56);
		d1.next=d2;
		d2.prev=d1;
		d2.next=d3;
		d3.prev=d2;
		d2.traverseAtBeg(d2);	
		d2.traverseAtEnd(d2);
	}
	
	

}
