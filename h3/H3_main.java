package h3;

public class H3_main {

	private static int[] merge(int[] left, int[] right) {
		int[] result = new int[left.length + right.length];
		int i = 0; 
		int j = 0; 
		int k = 0; 
		
		while (i < left.length && j < right.length) {
			if (left[i] <= right[j]) {
				result[k] = left[i]; 
				i++; 
			} else {
				result[k] = right[j]; 
				j++;
			}
			k++;
		}
		
		while (i < left.length) {
			result[k] = left[i]; 
			i++; 
			k++;
		}
		
		while (j < right.length) {
			result[k] = right[j];
			j++; 
			k++;
		}
		return result;
	}
	
	public static int[] mergeSort(int[] array) {
		if (array.length <= 1) {
			return array;
		}
		
		int mid = array.length / 2;
		
		int[] left = new int[mid];
		int[] right = new int[array.length - mid];
		
		for (int i = 0; i < mid; i++) {
			left[i] = array[i];
		}
		
		for(int i = mid; i < array.length; i++) {
			right[i - mid] = array[i];
		}
		
		left = mergeSort(left); 
		right = mergeSort(right); 
		
		return merge(left, right); 
	}
	
	private static void printArray(int[] array) {
		System.out.print("[");
		for (int i = 0; i < array.length; i++) { 
			System.out.print(array[i]);
			if (i < array.length - 1) {
				System.out.print(", "); 
			}
		}
		System.out.println("]");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] test1 = {5, 8, 3, 1, 9, 2, 7, 4}; 
		System.out.println("Test 1 - Vor dem Sortieren"); 
		printArray(test1); 
		test1 = mergeSort(test1); 
		System.out.println("Nach dem Sortieren:");
		printArray(test1); 
		System.out.println(); 
		
		int[] test2 = {42, 17, 89, 3, 56, 21, 8}; 
		System.out.println("Test 2 - Vor dem Sortieren:"); 
		printArray(test2); 
		test2 = mergeSort(test2); 
		System.out.println("Nach dem Sortieren:"); 
		printArray(test2); 
		System.out.println(); 
		
		int[] test3 = {1, 2, 3, 4, 5}; 
		System.out.println("Test 3 - Vor dem Sortieren:"); 
		printArray(test3); 
		test3 = mergeSort(test3); 
		System.out.println("Nach dem Sortieren:"); 
		printArray(test3); 
		System.out.println(); 
		
		int[] test4 = {42}; 
		System.out.println("Test 4 - Vor dem Sortieren:"); 
		printArray(test4); 
		test4 = mergeSort(test4); 
		System.out.println("Nach dem Sortieren:"); 
		printArray(test4); 
		System.out.println(); 
		
		int[] test5 = {}; 
		System.out.println("Test 5 - Vor dem Sortieren:"); 
		printArray(test5); 
		test5 = mergeSort(test5); 
		System.out.println("Nach dem Sortieren:"); 
		printArray(test5); 
		System.out.println(); 
		
		int[] test6 = {-5, 3, -1, 8, -3, 0, 2}; 
		System.out.println("Test 6 - Vor dem Sortieren:"); 
		printArray(test6); 
		test6 = mergeSort(test6); 
		System.out.println("Nach dem Sortieren:"); 
		printArray(test6);
	}

}
