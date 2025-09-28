package cli;
import algorithms.ShellSort;
import metrics.PerformanceTracker;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        int[] sizes = {100, 1000, 10000};

        for (int n : sizes) {
            int[] arr = generateRandomArray(n);
            PerformanceTracker tracker = new PerformanceTracker();
            ShellSort sorter = new ShellSort(tracker);

            long start = System.nanoTime();
            sorter.sort(arr, ShellSort.GapSequence.SEDGEWICK);
            long end = System.nanoTime();

            System.out.printf("n=%d | time=%d µs | %s%n",
                    n, (end - start) / 1000, tracker);
            System.out.println("Sorted? " + isSorted(arr));
        }
    }

    private static int[] generateRandomArray(int n) {
        Random rand = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = rand.nextInt(n);
        return arr;
    }

    private static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) return false;
        }
        return true;
    }
}
