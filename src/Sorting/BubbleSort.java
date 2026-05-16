package Sorting;

public class BubbleSort {  //deccending order
		public static void main(String[] args) {
			int arr[] = {2,4,5,10,3,6,7,8};
			//outer for loop for no passes
			for(int i=0;i<arr.length;i++) {
				//for each pass we can compare and we swap it
				for(int j=0; j<arr.length-i-1;j++) {
					//comparison
					if(arr[j]<arr[j+1]) {
						int temp=arr[j];
						arr[j]=arr[j+1];
						arr[j+1]=temp;
					}
				}
			}
			System.out.println("the updated array is: ");
			for(int i = 0; i < arr.length; i++) {
				System.out.print(arr[i] + " ");
			}
	}
		

}


