package sorting;

public class CheckArrayIsSorted {

	public static boolean checkSorted(int arr[],int n) {
		for(int i = 1;i<n;i++) {
			if(arr[i]>=arr[i-1]) {
				
			}else {
				return false;
			}
		}
		return true;
	}
		public static void main(String...args) {

			int arr[] = {1,2,2,3,4};
			
			int n = arr.length;
			
			boolean isSorted = checkSorted(arr,n);
			
			System.out.println(isSorted);
		}
}
