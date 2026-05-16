package com.DSA;

import java.util.Arrays;

public class ReverseArray {
	
	public static void main(String[] args) {
		int[] arr1= {12,11,13,14,16};
		
		//REVERSE ARRAY//
		/*System.out.println("Reverse array is: ");
		for(int i=arr1.length-1;i>=0; i--) {
			System.out.println(arr1[i]);
		}*/
		
		//MAXIMUM VALUE//
		
		int max=arr1[0];
		
		for(int i=0;i<arr1.length;i++) {
			if(arr1[i]> max) {
				max=arr1[i];
			}
		}
		System.out.println(max);
		

}
}
