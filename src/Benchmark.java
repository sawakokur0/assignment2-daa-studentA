import algorithms.InsertionSort;

import java.io.*;
import java.util.*;

public class Benchmark {

    public static void main(String[] args) {
        System.out.println("Running benchmarks for Insertion Sort...");

        // Test different sizes
        int[] sizes = {100, 500, 1000, 5000, 10000, 25000, 50000};

        List<String> results = new ArrayList<>();
        results.add("Size,ArrayType,TimeMs,Operations");

        for (int size : sizes) {
            System.out.println("Testing size: " + size);

            // Test different array types
            for (String arrayType : new String[]{"random", "sorted", "reverse", "nearly_sorted"}) {
                int[] arr = generateArray(size, arrayType);

                // Benchmark Insertion Sort
                double time = benchmarkInsertionSort(arr);
                long operations = estimateOperations(size, arrayType);
                results.add(String.format("%d,%s,%.3f,%d", size, arrayType, time, operations));

                System.out.printf("  %s: %.3f ms%n", arrayType, time);
            }
        }

        // Save to CSV
        saveToCSV(results, "insertion_sort_benchmark.csv");
        System.out.println("Results saved to insertion_sort_benchmark.csv");

        generatePerformanceReport();
    }

    private static double benchmarkInsertionSort(int[] arr) {
        // Warmup
        for (int i = 0; i < 3; i++) {
            int[] warmupArr = arr.clone();
            InsertionSort.insertionSort(warmupArr);
        }

        // Measure
        long totalTime = 0;
        int runs = 10;

        for (int i = 0; i < runs; i++) {
            int[] testArr = arr.clone();
            long startTime = System.nanoTime();
            InsertionSort.insertionSort(testArr);
            long endTime = System.nanoTime();
            totalTime += (endTime - startTime);
        }

        return (totalTime / runs) / 1_000_000.0; // Convert to milliseconds
    }

    private static int[] generateArray(int size, String type) {
        int[] arr = new int[size];
        Random rand = new Random();

        switch (type) {
            case "random":
                for (int i = 0; i < size; i++) {
                    arr[i] = rand.nextInt(size * 10);
                }
                break;

            case "sorted":
                for (int i = 0; i < size; i++) {
                    arr[i] = i;
                }
                break;

            case "reverse":
                for (int i = 0; i < size; i++) {
                    arr[i] = size - i;
                }
                break;

            case "nearly_sorted":
                for (int i = 0; i < size; i++) {
                    arr[i] = i;
                }
                // Randomly swap 5% of elements
                for (int i = 0; i < size / 20; i++) {
                    int idx1 = rand.nextInt(size);
                    int idx2 = rand.nextInt(size);
                    int temp = arr[idx1];
                    arr[idx1] = arr[idx2];
                    arr[idx2] = temp;
                }
                break;
        }

        return arr;
    }

    private static long estimateOperations(int size, String arrayType) {
        // Estimate number of operations based on array type and size
        switch (arrayType) {
            case "sorted":
                return size - 1; // O(n) best case
            case "reverse":
                return (long) size * (size - 1) / 2; // O(n²) worst case
            case "nearly_sorted":
                return (long) size * 3; // ~O(n) for nearly sorted
            case "random":
            default:
                return (long) size * size / 4; // ~O(n²/4) average case
        }
    }

    private static void saveToCSV(List<String> data, String filename) {
        try (PrintWriter writer = new PrintWriter(new File(filename))) {
            for (String line : data) {
                writer.println(line);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error saving CSV: " + e.getMessage());
        }
    }

    private static void generatePerformanceReport() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("insertion_sort_benchmark.csv"));
            List<String> lines = new ArrayList<>();
            String line;

            // Skip header
            reader.readLine();

            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
            reader.close();

            // Generate summary by array type
            PrintWriter writer = new PrintWriter(new File("performance_summary.csv"));
            writer.println("ArrayType,AvgTimeMs,MaxTimeMs,MinTimeMs,AvgOperations");

            Map<String, List<Double>> timesByType = new HashMap<>();
            Map<String, List<Long>> operationsByType = new HashMap<>();

            for (String dataLine : lines) {
                String[] parts = dataLine.split(",");
                String arrayType = parts[1];
                double time = Double.parseDouble(parts[2]);
                long operations = Long.parseLong(parts[3]);

                timesByType.computeIfAbsent(arrayType, k -> new ArrayList<>()).add(time);
                operationsByType.computeIfAbsent(arrayType, k -> new ArrayList<>()).add(operations);
            }

            for (String arrayType : timesByType.keySet()) {
                List<Double> times = timesByType.get(arrayType);
                List<Long> operations = operationsByType.get(arrayType);

                double avgTime = times.stream().mapToDouble(Double::doubleValue).average().orElse(0);
                double maxTime = times.stream().mapToDouble(Double::doubleValue).max().orElse(0);
                double minTime = times.stream().mapToDouble(Double::doubleValue).min().orElse(0);
                double avgOps = operations.stream().mapToLong(Long::longValue).average().orElse(0);

                writer.printf("%s,%.3f,%.3f,%.3f,%.0f%n",
                        arrayType, avgTime, maxTime, minTime, avgOps);
            }

            writer.close();
            System.out.println("Performance summary saved to performance_summary.csv");

        } catch (IOException e) {
            System.err.println("Error generating summary: " + e.getMessage());
        }
    }
}