package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ShellSortTest {

    @Test
    void testEmptyArray() {
        int[] arr = {};
        ShellSort sorter = new ShellSort(new PerformanceTracker());
        sorter.sort(arr, ShellSort.GapSequence.SHELL);
        assertTrue(Arrays.equals(new int[]{}, arr));
    }

    @Test
    void testSingleElement() {
        int[] arr = {10};
        ShellSort sorter = new ShellSort(new PerformanceTracker());
        sorter.sort(arr, ShellSort.GapSequence.KNUTH);
        assertTrue(Arrays.equals(new int[]{10}, arr));
    }

    @Test
    void testDuplicates() {
        int[] arr = {7, 7, 7, 7};
        ShellSort sorter = new ShellSort(new PerformanceTracker());
        sorter.sort(arr, ShellSort.GapSequence.SEDGEWICK);
        assertArrayEquals(new int[]{7, 7, 7, 7}, arr);
    }

    @Test
    void testAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        ShellSort sorter = new ShellSort(new PerformanceTracker());
        sorter.sort(arr, ShellSort.GapSequence.KNUTH);
        assertTrue(Arrays.equals(new int[]{1, 2, 3, 4, 5}, arr));
    }

    @Test
    void testReverseSorted() {
        int[] arr = {9, 8, 7, 6, 5};
        ShellSort sorter = new ShellSort(new PerformanceTracker());
        sorter.sort(arr, ShellSort.GapSequence.SEDGEWICK);
        assertArrayEquals(new int[]{5, 6, 7, 8, 9}, arr);
    }
}