package com.linkedlists.dsa;

public class ListNode {
	int value;
	ListNode next;
	public String val;
	
	public ListNode(int i) {
		this.value=i;
	}
	public static void main(String[] args) {
		
		//node creation 
		ListNode l1= new ListNode(15);
		ListNode l2= new ListNode(25);
		ListNode l3= new ListNode(35);
		ListNode l4= new ListNode(45);
		
		//linking the nodes
		l1.next=l2;
		l2.next=l3;
		l3.next=l4;
		l4.next= null;
		
		//printing all nodes which are created
		ListNode temp=l1;
		while(temp!=null) {
			System.out.println(temp.value);
			temp=temp.next;
		}
		
	}

}
