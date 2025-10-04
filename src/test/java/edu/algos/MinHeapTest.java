import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

public class MinHeapTest {

    private MinHeap<Integer> heap;

    @BeforeEach
    public void setup() {
        heap = new MinHeap<>();
    }

    @Test
    public void testEmptyExtractThrows() {
        Assertions.assertThrows(NoSuchElementException.class, () -> {
            heap.extractMin();
        });
    }

    @Test
    public void testInsertAndExtractSingle() {
        heap.insert(5);
        Assertions.assertEquals(1, heap.size());
        Assertions.assertEquals(5, heap.getMin());
        int extracted = heap.extractMin();
        Assertions.assertEquals(5, extracted);
        Assertions.assertTrue(heap.isEmpty());
    }

    @Test
    public void testMultipleInsertExtractOrder() {
        int[] items = {5, 3, 8, 1, 7, 1};
        for (int x : items) heap.insert(x);
        int[] expected = {1, 1, 3, 5, 7, 8};
        for (int e : expected) {
            Assertions.assertEquals(e, heap.extractMin());
        }
        Assertions.assertTrue(heap.isEmpty());
    }

    @Test
    public void testDecreaseKeyByIndex() {
        heap.insert(10);
        heap.insert(20);
        heap.insert(30);
        // heap array order unknown but indexOf finds one of them
        int idx = heap.indexOf(30);
        Assertions.assertTrue(idx >= 0);
        heap.decreaseKey(idx, 1);
        Assertions.assertEquals(1, heap.getMin());
    }

    @Test
    public void testDecreaseKeyInvalidThrows() {
        heap.insert(5);
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            heap.decreaseKey(0, 10); // newValue > current
        });
    }

    @Test
    public void testMergeHeaps() {
        MinHeap<Integer> a = new MinHeap<>();
        MinHeap<Integer> b = new MinHeap<>();
        a.insert(5); a.insert(1);
        b.insert(4); b.insert(2);
        MinHeap<Integer> merged = MinHeap.merge(a, b);
        int[] expected = {1,2,4,5};
        for (int e : expected) {
            Assertions.assertEquals(e, merged.extractMin());
        }
        Assertions.assertTrue(merged.isEmpty());
    }

    @Test
    public void testDuplicatesAndSingleElement() {
        heap.insert(7);
        heap.insert(7);
        heap.insert(7);
        Assertions.assertEquals(7, heap.extractMin());
        Assertions.assertEquals(7, heap.extractMin());
        Assertions.assertEquals(7, heap.extractMin());
        Assertions.assertTrue(heap.isEmpty());
    }
}
