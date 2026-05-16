package com.DSA;

import java.util.Arrays;

public class Merging {
		public static void mergeSort(int[] arr, int Ele){
			
			///edge case
			if(Ele<2) {
				return;
			}
			
			//find the mid element to partitions the array left, right
			int mid = Ele/2;
			int leftArr[]=new int [mid];
			int rightArr[]=new int[Ele-mid];
			
			//fill the elements into array
			for(int i=0;i<mid;i++) {
				leftArr[i]=arr[i];
			}
			for(int i=mid; i<Ele; i++) {
				rightArr[i-mid]=arr[i];
			}
			
			//apply merge sort on left array
			mergeSort(leftArr, mid);
			//apply merge sort on right array
			mergeSort(rightArr, Ele-mid);
			//merge all the elements based on the comparision
			merge(arr,leftArr,rightArr,mid,Ele-mid);	
		}
		public static void merge(int[] arr, int[] leftArr, int[] rightArr, int left, int right) {
			
			int i=0,j=0;
			int k=0;
			
			while(i<left && j<right) {
				if(leftArr[i]<rightArr[j]) {
					arr[k++]=leftArr[i++];
				}else {
					arr[k++]=rightArr[j++];
				}
			}
			while(i<left) {
				arr[k++]=leftArr[i++];
			}
			while(j<right) {
				arr[k++]=rightArr[j++];
			}
			
		}
		public static void main(String[] args) {
			
			int arr[] = {1,3,5,4,2,7,8,6,9};
			mergeSort(arr,9);
			System.out.println(Arrays.toString(arr));
			
		}

	}
