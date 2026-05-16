package com.DSA;

public class SecondLargestArray {
	public static void main(String[] args) {
		int arr[] = {22,24,23,26};
		int largest= Integer.MIN_VALUE;  //MIN_VALUE= -infinity
		int secondLargest = Integer.MIN_VALUE;
		for(int i =0;i<arr.length; i++) {
			if(arr[i]>largest) {
				secondLargest = largest;
				largest = arr[i];
			}else if(arr[i]>secondLargest && arr[i]!= largest) {
				secondLargest = arr[i];
			}
		}
		System.out.println("2nd largest no is:  "+secondLargest);
		
		
	}

}
