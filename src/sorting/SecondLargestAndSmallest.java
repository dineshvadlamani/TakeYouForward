package sorting;

class SecondLargestAndSmallest {

	public static int findSecondLargest(int[] arr, int length) {

		int largest = arr[0];
		int secondLargest = Integer.MIN_VALUE;

		for (int i = 1; i < length; i++) {

			if (arr[i] > largest) {
				secondLargest = largest;
				largest = arr[i];

			} else if (arr[i] != largest && arr[i] > secondLargest) {
				secondLargest = arr[i];
			}
		}
		return secondLargest;
	}

	public static int findSecondSmallest(int[] arr, int length) {

		int smallest = arr[0];
		int secondSmallest = Integer.MAX_VALUE;

		for (int i = 1; i < length; i++) {

			if (arr[i] < smallest) {
				secondSmallest = smallest;
				smallest = arr[i];

			} else if (arr[i] != smallest && arr[i] < secondSmallest) {
				secondSmallest = arr[i];
			}
		}
		return secondSmallest;
	}

	public static void main(String[] args) {

		int[] numbers = { 1, 2, 3, 4 };
		int size = numbers.length;

		int secondLargest = findSecondLargest(numbers, size);
		int secondSmallest = findSecondSmallest(numbers, size);

		System.out.println("Second Largest: " + secondLargest);
		System.out.println("Second Smallest: " + secondSmallest);
	}
}