package edu.algos.heap;

public class HeapMetrics {
    public long comparisons = 0;
    public long swaps = 0;
    public long arrayAccesses = 0;
    public long memoryAllocations = 0;

    public void incrementComparisons() { comparisons++; }
    public void incrementSwaps() { swaps++; }
    public void incrementArrayAccesses() { arrayAccesses++; }
    public void incrementMemoryAllocations() { memoryAllocations++; }

    public void reset() {
        comparisons = swaps = arrayAccesses = memoryAllocations = 0;
    }

    public String summary() {
        return String.format(
                "Comparisons: %d | Swaps: %d | Array Accesses: %d | Memory Allocations: %d",
                comparisons, swaps, arrayAccesses, memoryAllocations
        );
    }
}

