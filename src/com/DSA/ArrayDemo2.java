package com.DSA;

public class ArrayDemo2 {
	public static void main(String[] args) {
		
		  int[] arr1 = {1, 2, 3, 4};
		  int ele=10;
		  for (int i = 0; i < arr1.length; i++) {
			  if(i==1) {
				  arr1[i]= ele;
			  }
		  }
		  System.out.println("updated array: ");
		  for (int i = 0; i < arr1.length; i++) {
			  System.out.print(arr1[i]+ " ");
		  }
	}
}

