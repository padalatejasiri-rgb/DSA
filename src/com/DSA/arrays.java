package com.DSA;
import java.util.Arrays;
public class arrays {
	public static void main(String[] args) {
		int[] srt= {12,14,13,14};
		//sort the array
		Arrays.sort(srt); //sorting array
		System.out.println(Arrays.toString(srt)); //redable format
		
		//search an ele in array
		int srch[]= {1,2,3,4,5};
		int index=Arrays.binarySearch(srt,13);
		System.out.println("index loc is: "+index);
		
		//check both arrays equal or not
		int arr1[]= {1,2,3,4};
		int arr2[]= {1,2,3,4};
		boolean isEqual=Arrays.equals(arr1,  arr2);
		System.out.println("equal or not: "+isEqual);
		
		//copy of values into array task 1 taks2
		int cpy[]= {1,2,4,6,7,8};
		int[] newarr= Arrays.copyOfRange(cpy, 3,5);
		
		System.out.println(Arrays.toString(newarr));
		//Arrays.copyOf(cpy,);
		//System.out.println(Arrays.toString(cpy1));
	}

	
}