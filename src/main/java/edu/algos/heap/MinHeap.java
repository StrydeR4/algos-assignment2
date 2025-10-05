package edu.algos.heap;

public interface MinHeap<T extends Comparable<? super T>> {

    void insert(T value);

    T extractMin();

    T peek();

    int size();

    boolean isEmpty();

    MinHeap<T> merge(MinHeap<T> other);

    void decreaseKey(int index, T newValue);

    HeapMetrics getMetrics();

    T[] toArray();

    int indexOf(T value);
}
