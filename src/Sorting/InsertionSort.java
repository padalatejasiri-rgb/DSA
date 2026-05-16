package Sorting;

public class InsertionSort {
	public static void main(String[] args) {
		
	 {
		
		        int[] arr = {5, 3, 4, 1, 2};

		        // Insertion Sort
		        for (int i = 1; i < arr.length; i++) {
		            int key = arr[i];   // element to be placed correctly
		            int j = i - 1;

		            // Move elements greater than key one position ahead
		            while (j >= 0 && arr[j] > key) {
		                arr[j + 1] = arr[j];
		                j--;
		            }

		            // Place the key in correct position
		            arr[j + 1] = key;
		        }

		        // Print sorted array
		        System.out.println("Sorted array:");
		        for (int i = 0; i < arr.length; i++) {
		            System.out.print(arr[i] + " ");
		        }
	 }
	}
		
}



