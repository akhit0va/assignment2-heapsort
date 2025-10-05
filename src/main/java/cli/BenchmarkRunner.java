package cli;

import algorithms.HeapSort;
import metrics.PerformanceTracker;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

/**
 * Command-line interface for running Heap Sort benchmarks
 */
public class BenchmarkRunner {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PerformanceTracker tracker = new PerformanceTracker();
        HeapSort heapSort = new HeapSort(tracker);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        Random rand = new Random();

        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(10000);
        }

        System.out.println("Unsorted array (first 20 elements): " + Arrays.toString(Arrays.copyOf(arr, Math.min(20, arr.length))));

        tracker.reset();
        long start = System.nanoTime();
        heapSort.sort(arr);
        long end = System.nanoTime();

        System.out.println("Sorted array (first 20 elements):   " + Arrays.toString(Arrays.copyOf(arr, Math.min(20, arr.length))));
        System.out.println("Execution time: " + (end - start) / 1e6 + " ms");
        System.out.println("Performance metrics: " + tracker);
    }
}
