package com.linkedlists.dsa;

public class ListNodeDemo {
	int value;
	ListNode next;
	
	public void ListNode(int x) {
		this.value=x;
	}
	
	public static void main(String[] args) {
		
		ListNode Ln1= new ListNode(12);
		ListNode Ln2= new ListNode(13);
		ListNode Ln3= new ListNode(14);
		ListNode Ln4= new ListNode(15);
		
		Ln1.next=Ln2;
		Ln2.next=Ln3;
		Ln3.next=Ln4;
		Ln4=null;
		
		ListNode temp=Ln1;
		while(temp!=null) {
			System.out.println(temp.value);
			temp=temp.next;
		}
	}

}
