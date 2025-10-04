public class HeapMetrics {
    public long comparisons = 0;
    public long swaps = 0;
    public long arrayAccesses = 0;
    public long memoryAllocations = 0;

    public void reset() {
        comparisons = 0;
        swaps = 0;
        arrayAccesses = 0;
        memoryAllocations = 0;
    }

    @Override
    public String toString() {
        return "HeapMetrics{" +
                "comparisons=" + comparisons +
                ", swaps=" + swaps +
                ", arrayAccesses=" + arrayAccesses +
                ", memoryAllocations=" + memoryAllocations +
                '}';
    }
}
