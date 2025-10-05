package metrics;

public class PerformanceTracker {
    private long comparisons;
    private long swaps;
    private long startTime;
    private long endTime;

    public PerformanceTracker() {
        reset();
    }

    public void reset() {
        comparisons = 0;
        swaps = 0;
        startTime = 0;
        endTime = 0;
    }

    public void startTimer() {
        startTime = System.nanoTime();
    }

    public void stopTimer() {
        endTime = System.nanoTime();
    }

    public void recordComparison() {
        comparisons++;
    }

    public void recordSwap() {
        swaps++;
    }

    public void recordComparisons(int count) {
        comparisons += count;
    }

    public void recordSwaps(int count) {
        swaps += count;
    }

    // Getters
    public long getComparisons() {
        return comparisons;
    }

    public long getSwaps() {
        return swaps;
    }

    public long getTimeNanos() {
        return endTime - startTime;
    }

    public double getTimeMillis() {
        return (endTime - startTime) / 1_000_000.0;
    }

    public double getTimeSeconds() {
        return (endTime - startTime) / 1_000_000_000.0;
    }

    public String getStats() {
        return String.format(
                "Comparisons: %,d | Swaps: %,d | Time: %.3f ms",
                comparisons, swaps, getTimeMillis()
        );
    }

    public String getStatsCSV() {
        return String.format("%d,%d,%.6f", comparisons, swaps, getTimeSeconds());
    }
}