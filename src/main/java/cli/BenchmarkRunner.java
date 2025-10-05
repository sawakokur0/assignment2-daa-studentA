package cli;

import algorithms.InsertionSort;
import metrics.PerformanceTracker;
import java.util.*;
import java.util.concurrent.TimeUnit;

public class BenchmarkRunner {
    private static final Random random = new Random();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insertion Sort Benchmark");
        System.out.println("1. Run single test");
        System.out.println("2. Run comprehensive benchmark");
        System.out.println("3. Run with custom array");
        System.out.print("Choose option: ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                runSingleTest();
                break;
            case 2:
                runComprehensiveBenchmark();
                break;
            case 3:
                runCustomTest(scanner);
                break;
            default:
                System.out.println("Invalid option");
        }

        scanner.close();
    }

    private static void runSingleTest() {
        int[] sizes = {100, 500, 1000, 2000, 5000};

        System.out.println("\nRunning single test suite...");
        System.out.println("Size\t\tBasic Time\tOptimized Time\tAdaptive Time");
        System.out.println("----\t\t----------\t-------------\t------------");

        for (int size : sizes) {
            int[] original = generateRandomArray(size);

            // Test basic sort
            int[] arr1 = original.clone();
            PerformanceTracker tracker1 = new PerformanceTracker();
            InsertionSort sorter1 = new InsertionSort(tracker1);

            tracker1.startTimer();
            sorter1.basicSort(arr1);
            tracker1.stopTimer();

            // Test optimized sort
            int[] arr2 = original.clone();
            PerformanceTracker tracker2 = new PerformanceTracker();
            InsertionSort sorter2 = new InsertionSort(tracker2);

            tracker2.startTimer();
            sorter2.optimizedSort(arr2);
            tracker2.stopTimer();

            // Test adaptive sort
            int[] arr3 = original.clone();
            PerformanceTracker tracker3 = new PerformanceTracker();
            InsertionSort sorter3 = new InsertionSort(tracker3);

            tracker3.startTimer();
            sorter3.adaptiveSort(arr3);
            tracker3.stopTimer();

            System.out.printf("%,d\t\t%.3f ms\t\t%.3f ms\t\t%.3f ms%n",
                    size, tracker1.getTimeMillis(), tracker2.getTimeMillis(), tracker3.getTimeMillis());
        }
    }

    private static void runComprehensiveBenchmark() {
        System.out.println("\nComprehensive Benchmark");

        testWithRandomArrays();
        testWithSortedArrays();
        testWithReverseSortedArrays();
        testWithNearlySortedArrays();
    }

    private static void testWithRandomArrays() {
        System.out.println("\nRandom Arrays");
        System.out.println("Size\tBasic Comparisons\tBasic Swaps\tBasic Time");

        int[] sizes = {100, 500, 1000, 2000, 5000};

        for (int size : sizes) {
            int[] array = generateRandomArray(size);
            PerformanceTracker tracker = new PerformanceTracker();
            InsertionSort sorter = new InsertionSort(tracker);

            tracker.startTimer();
            sorter.basicSort(array);
            tracker.stopTimer();

            System.out.printf("%,d\t%,d\t\t\t%,d\t\t%.3f ms%n",
                    size, tracker.getComparisons(), tracker.getSwaps(), tracker.getTimeMillis());
        }
    }

    private static void testWithSortedArrays() {
        System.out.println("\nAlready Sorted Arrays");
        System.out.println("Size\tBasic Comparisons\tBasic Swaps\tBasic Time");

        int[] sizes = {100, 500, 1000, 2000, 5000};

        for (int size : sizes) {
            int[] array = generateSortedArray(size);
            PerformanceTracker tracker = new PerformanceTracker();
            InsertionSort sorter = new InsertionSort(tracker);

            tracker.startTimer();
            sorter.basicSort(array);
            tracker.stopTimer();

            System.out.printf("%,d\t%,d\t\t\t%,d\t\t%.3f ms%n",
                    size, tracker.getComparisons(), tracker.getSwaps(), tracker.getTimeMillis());
        }
    }

    private static void testWithReverseSortedArrays() {
        System.out.println("\nReverse Sorted Arrays");
        System.out.println("Size\tBasic Comparisons\tBasic Swaps\tBasic Time");

        int[] sizes = {100, 500, 1000, 2000, 5000};

        for (int size : sizes) {
            int[] array = generateReverseSortedArray(size);
            PerformanceTracker tracker = new PerformanceTracker();
            InsertionSort sorter = new InsertionSort(tracker);

            tracker.startTimer();
            sorter.basicSort(array);
            tracker.stopTimer();

            System.out.printf("%,d\t%,d\t\t\t%,d\t\t%.3f ms%n",
                    size, tracker.getComparisons(), tracker.getSwaps(), tracker.getTimeMillis());
        }
    }

    private static void testWithNearlySortedArrays() {
        System.out.println("\nNearly Sorted Arrays");
        System.out.println("Size\tBasic\tOptimized\tAdaptive");
        System.out.println("    \tTime\tTime\t\tTime");

        int[] sizes = {100, 500, 1000, 2000, 5000};

        for (int size : sizes) {
            int[] original = generateNearlySortedArray(size, 0.1); // 10% элементов перемешаны

            // Basic sort
            int[] arr1 = original.clone();
            PerformanceTracker tracker1 = new PerformanceTracker();
            InsertionSort sorter1 = new InsertionSort(tracker1);
            tracker1.startTimer();
            sorter1.basicSort(arr1);
            tracker1.stopTimer();

            // Optimized sort
            int[] arr2 = original.clone();
            PerformanceTracker tracker2 = new PerformanceTracker();
            InsertionSort sorter2 = new InsertionSort(tracker2);
            tracker2.startTimer();
            sorter2.optimizedSort(arr2);
            tracker2.stopTimer();

            // Adaptive sort
            int[] arr3 = original.clone();
            PerformanceTracker tracker3 = new PerformanceTracker();
            InsertionSort sorter3 = new InsertionSort(tracker3);
            tracker3.startTimer();
            sorter3.adaptiveSort(arr3);
            tracker3.stopTimer();

            System.out.printf("%,d\t%.3f\t%.3f\t\t%.3f%n",
                    size, tracker1.getTimeMillis(), tracker2.getTimeMillis(), tracker3.getTimeMillis());
        }
    }

    private static void runCustomTest(Scanner scanner) {
        System.out.print("Enter array size: ");
        int size = scanner.nextInt();

        System.out.print("Enter array type (1=Random, 2=Sorted, 3=Reverse, 4=Nearly Sorted): ");
        int type = scanner.nextInt();

        int[] array;
        switch (type) {
            case 1: array = generateRandomArray(size); break;
            case 2: array = generateSortedArray(size); break;
            case 3: array = generateReverseSortedArray(size); break;
            case 4: array = generateNearlySortedArray(size, 0.1); break;
            default:
                System.out.println("Invalid type, using random");
                array = generateRandomArray(size);
        }

        System.out.print("Enter algorithm (1=Basic, 2=Optimized, 3=Adaptive): ");
        int algorithm = scanner.nextInt();

        PerformanceTracker tracker = new PerformanceTracker();
        InsertionSort sorter = new InsertionSort(tracker);

        System.out.println("\nOriginal array (first 20 elements): " +
                Arrays.toString(Arrays.copyOf(array, Math.min(20, array.length))));

        tracker.startTimer();
        switch (algorithm) {
            case 1: sorter.basicSort(array); break;
            case 2: sorter.optimizedSort(array); break;
            case 3: sorter.adaptiveSort(array); break;
            default: sorter.basicSort(array);
        }
        tracker.stopTimer();

        System.out.println("Sorted array (first 20 elements): " +
                Arrays.toString(Arrays.copyOf(array, Math.min(20, array.length))));

        System.out.println("\nPerformance Results");
        System.out.println("Array size: " + size);
        System.out.println("Comparisons: " + tracker.getComparisons());
        System.out.println("Swaps: " + tracker.getSwaps());
        System.out.printf("Time: %.6f seconds%n", tracker.getTimeSeconds());
        System.out.printf("Time: %.3f milliseconds%n", tracker.getTimeMillis());

        System.out.println("Correctly sorted: " + isSorted(array));
    }

    private static int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(size * 10);
        }
        return array;
    }

    private static int[] generateSortedArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = i;
        }
        return array;
    }

    private static int[] generateReverseSortedArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = size - i;
        }
        return array;
    }

    private static int[] generateNearlySortedArray(int size, double shuffleRatio) {
        int[] array = generateSortedArray(size);
        int shuffleCount = (int)(size * shuffleRatio);

        for (int i = 0; i < shuffleCount; i++) {
            int idx1 = random.nextInt(size);
            int idx2 = random.nextInt(size);
            int temp = array[idx1];
            array[idx1] = array[idx2];
            array[idx2] = temp;
        }

        return array;
    }

    private static boolean isSorted(int[] array) {
        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[i - 1]) {
                return false;
            }
        }
        return true;
    }
}