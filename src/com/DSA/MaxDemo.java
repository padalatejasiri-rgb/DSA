package com.DSA;

public class MaxDemo {
	public static int findMax(int[] arr) {
		int max = arr[0];
		for(int i = 1;i<arr.length;i++) {
			if(arr[i]>max) {
				max= arr[i];
			}
		}
		return max;
	}
	public static void main(String[] args) {
		int arr[]= {12,89,37,27,72,70,95};
		System.out.println(MaxDemo.findMax(arr));
		
	}

}
