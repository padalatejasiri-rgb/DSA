package com.linkedlists.dsa;

public class Traversing {
	
	public void traverse(ListNode head) {
		ListNode ptr = head;
		while(ptr!=null) {
			System.out.println(ptr.value);
			ptr=ptr.next;
		}
		
	}
	public static void main(String[] args) {
		ListNode l1= new ListNode(100);
		ListNode l2= new ListNode(200);
		ListNode l3= new ListNode(300);
		ListNode l4= new ListNode(400);
		
		l1.next=l2;
		l2.next=l3;
		l3.next=l4;
		l4.next= null;
		
		Traversing tr= new Traversing();
		ListNode head=l1;
		tr.traverse(head);
		
	}

}
