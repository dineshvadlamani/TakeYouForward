package sorting;

import java.util.Arrays;

public class LeftRotateByOnePlace {

	private static void rotate(int[] arr, int n) {

		int temp = arr[0];

		for (int i = 1; i < n; i++) {
			arr[i - 1] = arr[i];
		}
		arr[n - 1] = temp;
	}

	public static void main(String... args) {

		int arr[] = { 1, 2, 2, 3, 4 };

		int n = arr.length;

		rotate(arr, n);

		System.out.println(Arrays.toString(arr));
	}

}
