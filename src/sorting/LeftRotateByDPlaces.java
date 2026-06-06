package sorting;

import java.util.Arrays;

public class LeftRotateByDPlaces {
	public static void reverse(int arr[], int left, int right) {
		while (left <= right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;
		}
	}

	private static void leftRotate(int[] arr, int n, int d) {

		d = d % n;
		reverse(arr, 0, d - 1);// [2,1,3,4,5]
		reverse(arr, d, n - 1);// [2,1,5,4,3]
		reverse(arr, 0, n - 1);// [3,4,5,1,2]

	}

	public static void main(String... args) {

		int arr[] = { 1, 2, 3, 4, 5, 6, 7 };

		int d = 2;

		leftRotate(arr, arr.length, d);
		
		System.out.println(Arrays.toString(arr));
	}

}
