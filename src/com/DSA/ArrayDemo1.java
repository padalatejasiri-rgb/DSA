package com.DSA;

public class ArrayDemo1 {
	public static void main(String[] args) {
		int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = new int[arr1.length - 1];
        int j = 0;
        for (int i = 0; i < arr1.length; i++) {
            if (i == 1) {
                continue ; 
            } 
            arr2[j] = arr1[i];
            j++;
            
        }
        System.out.println("New Array:");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
    }
}


