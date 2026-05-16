package com.linkedlists.dsa;
	public class DoubleyTraverse {
		
		public void insertAtBeginning(DoubleLinkedList node, int value) {
			DoubleLinkedList temp=new DoubleLinkedList(value);
			temp.next=node;
			node.prev=temp;
		}
		
		public void insertAtEnd(DoubleLinkedList node, int value) {
			
			while(node.next!=null) {
				node=node.next;
			}
			DoubleLinkedList temp=new DoubleLinkedList(value);
			node.next=temp;
			temp.prev=node;
		}
		
		//traverse from beginning
		public void traverseAtBeg(DoubleLinkedList d3) {
			
			//check the null value
			while(d3.prev!=null) {
				d3=d3.prev;
			}
			//print the values from the beginning
			while(d3!=null) {
				System.out.print(d3.val+" ");
				d3=d3.next;
			}
			System.out.println();
		}
		
		//traverse from end
		public void traverseAtEnd(DoubleLinkedList d1) {
			
			//ending condition null check
			while(d1.next!=null) {
				d1=d1.next;
			}
			
			//printing all the values in reverse order until it reaches null
			while(d1!=null) {
				System.out.print(d1.val+" ");
				d1=d1.prev;
			}
			System.out.println();
		}

		public static void main(String[] args) {
			
			DoubleLinkedList d1=new DoubleLinkedList(8);
			DoubleLinkedList d2=new DoubleLinkedList(20);
			DoubleLinkedList d3=new DoubleLinkedList(56);
			
			//Linking nodes
			d1.next=d2;
			d2.prev=d1;
			
			d2.next=d3;
			d3.prev=d2;
			
			DoubleyTraverse dt=new DoubleyTraverse();
			System.out.println("-----printing values in forward direction-----");
			dt.traverseAtBeg(d3);
			
			System.out.println("-----printing values in reverse direction");
			dt.traverseAtEnd(d1);

			System.out.println("Insertion at beginning");
			dt.insertAtBeginning(d1,33);
			dt.traverseAtBeg(d1);
			
			System.out.println("Insertion at end");
			dt.insertAtEnd(d3, 55);
			dt.traverseAtBeg(d3);
		}

	}