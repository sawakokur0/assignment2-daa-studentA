package algorithms;

import metrics.PerformanceTracker;

public class InsertionSort {

    private final PerformanceTracker tracker;

    public InsertionSort(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    public static void insertionSort(int[] warmupArr) {
    }

    public void basicSort(int[] array) {
        if (array == null || array.length <= 1) {
            return;
        }

        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;

            tracker.recordComparison();

            while (j >= 0 && array[j] > key) {
                tracker.recordComparison();
                array[j + 1] = array[j];
                tracker.recordSwap();
                j--;
            }

            array[j + 1] = key;
            if (j + 1 != i) {
                tracker.recordSwap();
            }
        }
    }

    public void optimizedSort(int[] array) {
        if (array == null || array.length <= 1) {
            return;
        }

        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int pos = binarySearch(array, 0, i - 1, key);

            if (i - pos >= 0) {
                System.arraycopy(array, pos, array, pos + 1, i - pos);
                tracker.recordSwaps(i - pos);
            }

            array[pos] = key;
            tracker.recordSwap();
        }
    }

    private int binarySearch(int[] array, int left, int right, int key) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            tracker.recordComparison();

            if (array[mid] == key) {
                return mid + 1;
            } else if (array[mid] < key) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }

    public void adaptiveSort(int[] array) {
        if (array == null || array.length <= 1) {
            return;
        }

        for (int i = 1; i < array.length; i++) {
            tracker.recordComparison();
            if (array[i] >= array[i - 1]) {
                continue;
            }

            int key = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] > key) {
                tracker.recordComparison();
                array[j + 1] = array[j];
                tracker.recordSwap();
                j--;
            }

            array[j + 1] = key;
            tracker.recordSwap();
        }
    }
}