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

			System.out.println("after " + place + ": " + Arrays.toString(arr));
		}
	}

	public static boolean isSorted(int[] arr) {
		for (int i = 1; i < arr.length; i++) {
			if (arr[i - 1] > arr[i]) return false;
		}
		return true;
	}

	public static void main(String args[]) {
		int size = 10000;
		int[] nums = new int[size];
		for (int i = 0; i < size; i++) {
			nums[i] = (int)(Math.random() * 100000);
		}

		System.out.println("before: " + Arrays.toString(nums));
		long start = System.nanoTime();
		radixSort(nums);
		long elapsed = System.nanoTime() - start;
		System.out.println("sorted: " + Arrays.toString(nums));
		System.out.println("is sorted: " + isSorted(nums));
		System.out.println("time: " + elapsed / 1000000.0 + " ms");
	}
}
