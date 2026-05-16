package com.DSA;

public class DeleteArray {
	public static void main(String[] args) {
		int arr[] = {23,41,27,82,92};
		int position = 3;
		
		int newArr[] = new int[arr.length-1];
		int j =0;
		for(int i =0;i<arr.length;i++){
			if(i==position) {
				continue;
			}
			newArr[j] = arr[i];
			j++;
		}
		System.out.println("new array:");
		for(int i=0;i<newArr.length;i++) {
			System.out.print(newArr[i] +" ");
		}
		
	}
}
