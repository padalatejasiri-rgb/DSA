package Sorting;

public class sortBubble {   //sorting for already sorted array 
			public static void main(String[] args) {
				int arr[] = {1,2,3,4,5};
				boolean swap;
				int count=0; //couting is swap==true;
				//outer for loop for no passes
				for(int i=0;i<arr.length;i++) {
					swap=false;
					
					//for each pass we can compare and we swap it
					for(int j=0; j<arr.length-i-1;j++) {
						
						//swapping
						if(arr[j]>arr[j+1]) {
							int temp=arr[j];
							arr[j]=arr[j+1];
							arr[j+1]=temp;
							swap= true;
							count++;
						}
					}if(!swap) {
						break;
					}
				}
				
				System.out.println("the updated array is: ");
				for(int i = 0; i < arr.length; i++) {
					System.out.print(arr[i] + " ");
				}
				System.out.println("the count: "+count);
		}
			

}





