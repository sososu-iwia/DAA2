package algorithms;

import metrics.PerformanceTracker;

public class ShellSort {
    private PerformanceTracker tracker;

    public ShellSort(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    public enum GapSequence { SHELL, KNUTH, SEDGEWICK }

    public void sort(int[] arr, GapSequence sequence) {
        if (arr == null) {
            System.out.println("Error: array is null!");
            return;
        }
        if (arr.length == 0) {
            System.out.println("Empty array, nothing to sort.");
            return;
        }

        int n = arr.length;
        int[] gaps = generateGaps(n, sequence);

        for (int g = 0; g < gaps.length; g++) {
            int gap = gaps[g];
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                tracker.incrementArrayAccesses();
                int j = i;

                while (j - gap >= 0 && arr[j - gap] > temp) {
                    tracker.incrementComparisons();
                    arr[j] = arr[j - gap];
                    tracker.incrementArrayAccesses();
                    tracker.incrementSwaps();
                    j = j - gap;
                }
                arr[j] = temp;
                tracker.incrementArrayAccesses();
            }
        }
    }

    private int[] generateGaps(int n, GapSequence seq) {
        if (seq == GapSequence.SHELL) {
            int size = (int) (Math.log(n) / Math.log(2));
            int[] gaps = new int[size];
            int gap = n / 2;
            int index = 0;
            while (gap > 0) {
                gaps[index] = gap;
                gap = gap / 2;
                index++;
            }
            return gaps;
        } else if (seq == GapSequence.KNUTH) {
            int gap = 1;
            while (gap < n / 3) {
                gap = 3 * gap + 1;
            }
            int[] gaps = new int[20];
            int idx = 0;
            while (gap > 0) {
                gaps[idx] = gap;
                gap = (gap - 1) / 3;
                idx++;
            }
            int[] real = new int[idx];
            for (int i = 0; i < idx; i++) {
                real[i] = gaps[i];
            }
            return real;
        } else {
            int[] gaps = new int[20];
            int idx = 0;
            int k = 0;
            while (true) {
                int gap;
                if (k % 2 == 0) {
                    gap = (int)(9 * (Math.pow(2, k) - Math.pow(2, k / 2)) + 1);
                } else {
                    gap = (int)(8 * Math.pow(2, k) - 6 * Math.pow(2, (k + 1) / 2) + 1);
                }
                if (gap > n) {
                    break;
                }
                gaps[idx] = gap;
                idx++;
                k++;
            }
            int[] real = new int[idx];
            for (int i = 0; i < idx; i++) {
                real[i] = gaps[idx - i - 1];
            }
            return real;
        }
    }
}