package com.DSA;
//by using new keyword
public class Demo1 {
	public static void main(String[] args) {
		
		//create a new array with size of 4
		//int ages[]= new int[4];
		
		//storing values based on index locations
		/*ages[0]=12;
		ages[1]=13;
		ages[2]=14;
		ages[3]=15;
		//ages[4]=16;
		System.out.println(ages[1]);
		System.out.println(ages[2]);
		System.out.println(ages[3]);*/
		
		int nums[]= {12,13,14,15};
		System.out.println(nums[0]);
		System.out.println(nums[1]);
		System.out.println(nums[1]);
		System.out.println(nums[3]);
		//System.out.println(nums[4]);
		System.out.println("==by using normal for loop==");
		
		//for loop
		for(int i=0;i<4;i++) {
			System.out.println(nums[i]);
		}
		int len=nums.length;
		System.out.println("array length : "+len);
		System.out.println("==by using length property in for loop==");
		//iterating values by using length property
		for(int i=0;i<nums.length;i++) {
			System.out.println(nums[i]);
		}
		System.out.println("==by using enhanced for loop==");
		//enhanced for loop
		for(int num: nums) {
			System.out.println(num);
		}
	}

}
