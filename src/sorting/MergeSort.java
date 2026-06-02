package sorting;

import java.util.Arrays;

public class MergeSort {

	public static void merge(int arr[], int low, int mid, int high) {
		int left = low;
		int right = mid + 1;
		int temp[] = new int[arr.length];
		int k = low;
		while (left <= mid && right <= high) {

			if (arr[left] <= arr[right]) {
				
				temp[k] = arr[left];
				left++;

			} else {
				temp[k] = arr[right];
				right++;

			}
			k++;
		}

		while (left <= mid) {
			temp[k] = arr[left];
			left++;
			k++;
		}
		while (right <= high) {
			temp[k] = arr[right];
			right++;
			k++;
		}
		for (int i = low; i <= high; i++) {
			arr[i] = temp[i];

		}

	}

	public static void mergeSort(int arr[], int low, int high) {

		int mid = (low + high) / 2;

		if (low >= high) {
			return;
		}
		mergeSort(arr, low, mid);
		mergeSort(arr, mid + 1, high);
		merge(arr, low, mid, high);

	}

	public static void main(String... args) {

		int arr[] = { 2, 1, 3, 4, 5, 7, 8, 2, 0 };

		int low = 0;

		int high = arr.length - 1;

		mergeSort(arr, low, high);
		
		System.out.println(Arrays.toString(arr));
	}
}
