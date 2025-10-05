Insertion Sort Benchmark Project
A project for testing the performance of the Insertion Sort algorithm with various optimizations.

Project Structure
assignment2 insertion sort
src main java
algorithms
InsertionSort.java Insertion Sort implementations
metrics
PerformanceTracker.java Performance metrics tracking
cli
BenchmarkRunner.java CLI interface
src test java
algorithms
InsertionSortTest.java Unit tests
docs Documentation and results
README.md
pom.xml

Algorithm Implementations
Basic Insertion Sort
Classical algorithm implementation
Time complexity: O(n²) in worst case
Space complexity: O(1)

Optimized Insertion Sort
Uses binary search to find insertion position
Reduces number of comparisons
Especially effective for nearly sorted data

Adaptive Insertion Sort
Checks if element needs to be moved
Skips already sorted elements
Effective for partially sorted arrays

Usage
Project compilation
mvn compile

Running tests
mvn test

Running benchmark
mvn compile exec java Dexec.mainClass cli.BenchmarkRunner

Performance Metrics
Comparisons: Number of element comparisons
Swaps: Number of element swaps
Time: Execution time in milliseconds

Features
Optimizations for nearly sorted data
Detailed metrics tracking
Testing on various array types
CLI interface for convenient testing
Comprehensive unit tests

Performance Analysis
The project includes testing on:
Random arrays
Already sorted arrays
Reverse sorted arrays
Nearly sorted arrays

Results demonstrate the effectiveness of different optimizations depending on input data characteristics.

Insertion Sort Performance Analysis
Introduction
Insertion Sort is a simple sorting algorithm that builds the sorted sequence one element at a time. This project implements three versions of the algorithm with different optimizations.

Implementations
Basic Version
Classical algorithm with O(n²) time complexity
Effective for small arrays
Stable sorting

Optimized Version
Uses binary search to reduce comparisons
Comparison time complexity: O(n log n)
Overall complexity remains O(n²) due to shifts

Adaptive Version
Skips already sorted elements
Effective for partially sorted data

Testing Results
On Random Data
Basic version: stable performance
Optimized version: fewer comparisons but more memory operations
Adaptive version: comparable to basic version

On Nearly Sorted Data
Adaptive version shows best results
Optimized version effective with large number of comparisons

Conclusions
For small arrays: all versions work fast enough

For nearly sorted data: adaptive version is most effective

For data with expensive comparisons: optimized version is preferable

Insertion Sort remains a good choice for small or nearly sorted arrays where its simplicity and adaptability outperform more complex algorithms.
