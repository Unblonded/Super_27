import pkg.*;
import java.util.*;
import java.time.*;
import java.lang.*;

class main {
	public static void radixSort(int[] arr) {
		myQueue[] buckets = new myQueue[10];
		for (int i = 0; i < 10; i++) {
			buckets[i] = new myQueue();
		}

		int max = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > max) max = arr[i];
		}

		for (int place = 1; max / place > 0; place *= 10) {
			for (int i = 0; i < arr.length; i++) {
				int digit = (arr[i] / place) % 10;
				buckets[digit].enqueue(arr[i]);
			}

			int index = 0;
			for (int i = 0; i < 10; i++) {
				while (!buckets[i].isEmpty()) {
					arr[index] = buckets[i].dequeue();
					index++;
				}
			}

			System.out.println("After " + place + "s place: " + Arrays.toString(arr));
		}
	}

	public static void main(String args[]) {
		int[] nums = {82, 901, 100, 12, 150, 77, 55, 23};

		System.out.println("Before: " + Arrays.toString(nums));
		radixSort(nums);
		System.out.println("Sorted: " + Arrays.toString(nums));
	}
}
