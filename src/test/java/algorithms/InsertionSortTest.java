package algorithms;

public class InsertionSortTest {

    public static void main(String[] args) {
        System.out.println("Running InsertionSort tests...");

        int passed = 0;
        int total = 0;

        // Test 1: Empty array
        total++;
        try {
            int[] empty = {};
            InsertionSort.insertionSort(empty);
            if (isEmpty(empty)) {
                passed++;
                System.out.println("✓ Empty array test passed");
            } else {
                System.out.println("✗ Empty array test failed");
            }
        } catch (Exception e) {
            System.out.println("✗ Empty array test failed with exception: " + e.getMessage());
        }

        // Test 2: Single element
        total++;
        try {
            int[] single = {5};
            InsertionSort.insertionSort(single);
            if (single.length == 1 && single[0] == 5 && isSorted(single)) {
                passed++;
                System.out.println("✓ Single element test passed");
            } else {
                System.out.println("✗ Single element test failed");
            }
        } catch (Exception e) {
            System.out.println("✗ Single element test failed with exception: " + e.getMessage());
        }

        // Test 3: Already sorted array
        total++;
        try {
            int[] sorted = {1, 2, 3, 4, 5};
            InsertionSort.insertionSort(sorted);
            if (isSorted(sorted) && sorted[0] == 1 && sorted[4] == 5) {
                passed++;
                System.out.println("✓ Sorted array test passed");
            } else {
                System.out.println("✗ Sorted array test failed");
            }
        } catch (Exception e) {
            System.out.println("✗ Sorted array test failed with exception: " + e.getMessage());
        }

        // Test 4: Reverse sorted array
        total++;
        try {
            int[] reverse = {5, 4, 3, 2, 1};
            InsertionSort.insertionSort(reverse);
            if (isSorted(reverse) && reverse[0] == 1 && reverse[4] == 5) {
                passed++;
                System.out.println("✓ Reverse sorted test passed");
            } else {
                System.out.println("✗ Reverse sorted test failed");
            }
        } catch (Exception e) {
            System.out.println("✗ Reverse sorted test failed with exception: " + e.getMessage());
        }

        // Test 5: Random array
        total++;
        try {
            int[] random = {3, 1, 4, 1, 5, 9, 2, 6};
            InsertionSort.insertionSort(random);
            if (isSorted(random)) {
                passed++;
                System.out.println("✓ Random array test passed");
            } else {
                System.out.println("✗ Random array test failed");
            }
        } catch (Exception e) {
            System.out.println("✗ Random array test failed with exception: " + e.getMessage());
        }

        // Test 6: Array with duplicates
        total++;
        try {
            int[] duplicates = {5, 2, 5, 1, 2};
            InsertionSort.insertionSort(duplicates);
            if (isSorted(duplicates)) {
                passed++;
                System.out.println("✓ Duplicates test passed");
            } else {
                System.out.println("✗ Duplicates test failed");
            }
        } catch (Exception e) {
            System.out.println("✗ Duplicates test failed with exception: " + e.getMessage());
        }

        // Test 7: Large array
        total++;
        try {
            int[] large = new int[1000];
            for (int i = 0; i < large.length; i++) {
                large[i] = large.length - i;
            }
            InsertionSort.insertionSort(large);
            if (isSorted(large)) {
                passed++;
                System.out.println("✓ Large array test passed");
            } else {
                System.out.println("✗ Large array test failed");
            }
        } catch (Exception e) {
            System.out.println("✗ Large array test failed with exception: " + e.getMessage());
        }

        System.out.println("\n=== Test Results ===");
        System.out.println("Passed: " + passed + "/" + total);

        if (passed == total) {
            System.out.println("🎉 All tests passed!");
        } else {
            System.out.println("❌ Some tests failed!");
        }
    }

    private static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    private static boolean isEmpty(int[] arr) {
        return arr.length == 0;
    }
}