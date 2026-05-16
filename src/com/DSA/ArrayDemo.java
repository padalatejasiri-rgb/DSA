package com.DSA;

public class ArrayDemo {
    public static void main(String[] args) {
    	
        int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = new int[arr1.length + 1];
        
        int ele = 99;
        
        int j = 0;
        for (int i = 0; i < arr2.length; i++) {
            if (i == 1) {
                arr2[i] = ele; // insert here
            } else {
                arr2[i] = arr1[j];
                j++;
            }
        }

        System.out.println("New Array:");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
    }
}

