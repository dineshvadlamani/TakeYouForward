package sorting;

public class RemoveDuplicatesFromSortedArray {
	
	public static void main(String...args) {
		int arr[] = {1,1,2,2,2,3,3,4};
		
		int count = removeDuplicates(arr,arr.length);
		System.out.println(count);
	}

	private static int removeDuplicates(int[] arr, int n) {
		int i = 0;
		for(int j = 1;j<n;j++){
	        if(arr[j]!=arr[i]){
	            arr[i+1] = arr[j];
	            i++;
	        }
	    }
	    return (i+1);
		
	}

}
