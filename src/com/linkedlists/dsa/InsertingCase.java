package com.linkedlists.dsa;

public class InsertingCase {

	public ListNode insertAtBeg(ListNode head, int val) {
		ListNode newNode = new ListNode(val);

		newNode.next = head;
		head = newNode;
		return head;
	}
	
	//insert at the position
	public ListNode insertAtPos(ListNode head,int valToInsert, int pos) {
		ListNode newNode = new ListNode(valToInsert);
		ListNode ptr = head;
		for(int i =1;i<pos;i++) {
			ptr = ptr.next;
		}
		newNode.next = ptr.next;
		ptr.next = newNode;
		return head;
	}
	//insert at the end
	public ListNode insertEnd(ListNode head, int valToInsert) {
		 ListNode newNode = new ListNode(valToInsert);
		 ListNode ptr=head;
		 while(ptr.next!=null) {
			 ptr=ptr.next;
		 }
		 ptr.next=newNode;
		 return head;
	}
	

	public void traverse(ListNode head) {
		ListNode temp = head;

		while (temp != null) {
			System.out.println(temp.val + " ");
			temp = temp.next;
		}
	}

	public static void main(String[] args) {
		ListNode l1 = new ListNode(67);
		ListNode l2 = new ListNode(78);
		ListNode l3 = new ListNode(21);
		ListNode l4 = new ListNode(90);

		// Linking the nodes
		l1.next = l2;
		l2.next = l3;
		l3.next = l4;
		l4.next = null;

		InsertingCase ic = new InsertingCase();
		System.out.println("traversing elements before insertion");
		ListNode head = l1;
		ic.traverse(head);

		System.out.println();
		head = ic.insertAtBeg(head, 11);
		System.out.println("after inserting value at beg");
		ic.traverse(head);
		System.out.println("Inserting at particular position");
		ic.insertAtPos(head,53,5);
		System.out.println();
		ic.traverse(head);

	}

}