package com.DSA;

public class Demo {
	public static void print(int n) {
		if(n==5) {
			System.out.println(5);
			return;  //basecondition
		}
		System.out.println("value is "+n);
		print(n+1); //recursion logic
	}
	public static void main(String[] args) {
		print(1); 
	}

}
