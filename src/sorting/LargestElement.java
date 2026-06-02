package sorting;

public class LargestElement {

	public static void main(String...args) {
		
		int arr[] = {3,5,7,1,9,25,100};
		
		int max = arr[0];
		
		for(int i = 1;i<arr.length;i++) {
			if(arr[i]>max) {
				max = arr[i];
			}
		}
		System.out.println(max);
	}
}
