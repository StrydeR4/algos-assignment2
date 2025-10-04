import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;

public class MinHeap<T extends Comparable<? super T>> {

    private T[] heap;
    private int size;
    private static final int DEFAULT_CAPACITY = 16;
    private final HeapMetrics metrics;

    @SuppressWarnings("unchecked")
    public MinHeap() {
        this.heap = (T[]) new Comparable[DEFAULT_CAPACITY];
        this.size = 0;
        this.metrics = new HeapMetrics();
        metrics.memoryAllocations++;
    }

    @SuppressWarnings("unchecked")
    public MinHeap(T[] array) {
        Objects.requireNonNull(array, "Input array must not be null");
        this.size = array.length;
        this.heap = (T[]) new Comparable[Math.max(DEFAULT_CAPACITY, size)];
        metrics = new HeapMetrics();
        metrics.memoryAllocations++;
        for (int i = 0; i < array.length; i++) {
            setAt(i, array[i]);
        }
        buildHeap();
    }

    public HeapMetrics getMetrics() {
        return metrics;
    }

    public void insert(T key) {
        Objects.requireNonNull(key, "Key must not be null");
        ensureCapacity(size + 1);
        setAt(size, key);
        size++;
        heapifyUp(size - 1);
    }

    public T getMin() {
        if (isEmpty()) throw new NoSuchElementException("Heap is empty");
        metrics.arrayAccesses++;
        return heap[0];
    }

    public T extractMin() {
        if (isEmpty()) throw new NoSuchElementException("Heap is empty");
        T min = getAt(0);
        T last = getAt(size - 1);
        setAt(0, last);
        setAt(size - 1, null);
        size--;
        if (size > 0) heapifyDown(0);
        return min;
    }

    public void decreaseKey(int index, T newValue) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException("Index out of heap bounds");
        Objects.requireNonNull(newValue, "New value must not be null");
        T current = getAt(index);
        metrics.comparisons++;
        if (newValue.compareTo(current) > 0) {
            throw new IllegalArgumentException("New value is greater than current value. decreaseKey requires newValue <= current.");
        }
        setAt(index, newValue);
        heapifyUp(index);
    }

    public static <E extends Comparable<? super E>> MinHeap<E> merge(MinHeap<E> a, MinHeap<E> b) {
        Objects.requireNonNull(a, "First heap must not be null");
        Objects.requireNonNull(b, "Second heap must not be null");

        @SuppressWarnings("unchecked")
        E[] combined = (E[]) new Comparable[a.size + b.size];
        HeapMetrics combinedMetrics = new HeapMetrics();
        combinedMetrics.memoryAllocations++;

        int idx = 0;
        for (int i = 0; i < a.size; i++) {
            combined[idx++] = a.getAt(i);
        }
        for (int i = 0; i < b.size; i++) {
            combined[idx++] = b.getAt(i);
        }
        MinHeap<E> res = new MinHeap<>(combined);
        res.metrics.comparisons = a.metrics.comparisons + b.metrics.comparisons + combinedMetrics.comparisons;
        res.metrics.swaps = a.metrics.swaps + b.metrics.swaps + combinedMetrics.swaps;
        res.metrics.arrayAccesses = a.metrics.arrayAccesses + b.metrics.arrayAccesses + combinedMetrics.arrayAccesses;
        res.metrics.memoryAllocations += a.metrics.memoryAllocations + b.metrics.memoryAllocations + combinedMetrics.memoryAllocations;
        return res;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void buildHeap() {
        for (int i = parentIndex(size - 1); i >= 0; i--) {
            heapifyDown(i);
        }
    }

    private void heapifyUp(int idx) {
        int current = idx;
        while (current > 0) {
            int parent = parentIndex(current);
            metrics.comparisons++;
            if (getAt(current).compareTo(getAt(parent)) < 0) {
                swap(current, parent);
                current = parent;
            } else {
                break;
            }
        }
    }

    private void heapifyDown(int idx) {
        int current = idx;
        while (true) {
            int left = leftChild(current);
            int right = rightChild(current);
            int smallest = current;

            if (left < size) {
                metrics.comparisons++;
                if (getAt(left).compareTo(getAt(smallest)) < 0) smallest = left;
            }
            if (right < size) {
                metrics.comparisons++;
                if (getAt(right).compareTo(getAt(smallest)) < 0) smallest = right;
            }
            if (smallest != current) {
                swap(current, smallest);
                current = smallest;
            } else {
                break;
            }
        }
    }

    @SuppressWarnings("unchecked")
    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= heap.length) return;
        int newCap = heap.length + (heap.length >> 1); // 1.5x
        if (newCap < minCapacity) newCap = minCapacity;
        T[] newHeap = (T[]) new Comparable[newCap];
        metrics.memoryAllocations++;
        for (int i = 0; i < size; i++) {
            newHeap[i] = getAt(i);
            metrics.arrayAccesses++;
        }
        this.heap = newHeap;
    }

    private T getAt(int index) {
        metrics.arrayAccesses++;
        return heap[index];
    }

    private void setAt(int index, T value) {
        metrics.arrayAccesses++;
        heap[index] = value;
    }

    private void swap(int i, int j) {
        metrics.swaps++;
        T tmp = getAt(i);
        setAt(i, getAt(j));
        setAt(j, tmp);
    }

    private int parentIndex(int i) {
        return (i - 1) >> 1;
    }

    private int leftChild(int i) {
        return (i << 1) + 1;
    }

    private int rightChild(int i) {
        return (i << 1) + 2;
    }

    @SuppressWarnings("unchecked")
    public T[] toArray() {
        T[] out = (T[]) new Comparable[size];
        for (int i = 0; i < size; i++) {
            out[i] = getAt(i);
        }
        return out;
    }

    public int indexOf(T value) {
        Objects.requireNonNull(value, "Value must not be null");
        for (int i = 0; i < size; i++) {
            metrics.comparisons++;
            if (getAt(i).compareTo(value) == 0) return i;
        }
        return -1;
    }

    @Override
    public String toString() {
        return Arrays.toString(toArray());
    }
}
