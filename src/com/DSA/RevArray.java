package com.DSA;

public class RevArray {
	public static void main(String[] args) {

		int arr[] = {1,2,3,4,5};
		int k =2;
		System.out.println("original array: ");
		for(int num:arr) {
			System.out.println(num + " ");
		}
		int n = arr.length;
		k = k%n;
		for(int j=0; j<k; j++) {
			int last = arr[n-1];
			for(int i=n-1; i>0;i--) {
				arr[i]=arr[i-1];
			}
			arr[0]=last;
		}
		System.out.println("\nArray after rotation: "+k+" times: ");
		for(int num:arr) {
			System.out.println(num+" ");
		}
	}

	

}
