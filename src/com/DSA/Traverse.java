package com.DSA;

public class Traverse {
	public static void main(String[] args) {
		String arr1[] = {"siri","varshini","prasanna","archana","sreenidhi","siddeswari","keerthana","mounika"};
		
		//for loop
		for(int i =0;i<arr1.length;i++) {
			System.out.println(arr1[i]);
		}
		//enhanced for loop
		for(String st:arr1) {
			System.out.println(st+" ");
		}
	}

}
