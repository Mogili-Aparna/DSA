package trees.heap;

import java.util.ArrayList;
import java.util.Arrays;

class HeapDeletionPractice {

    /*
     * Binary Heap array representation (0-based indexing):
     * left child  = 2 * index + 1
     * right child = 2 * index + 2
     * parent      = (index - 1) / 2
     *
     * Min Heap: every parent is <= its children.
     * Max Heap: every parent is >= its children.
     */

    // Removes and returns the minimum element, which is always at the root (index 0).
    // Time: O(log n) for heapify-down; the root lookup and last-element removal are O(1).
    static Integer deleteMin(ArrayList<Integer> heap) {
        if (heap.isEmpty()) throw new IllegalArgumentException("Heap is empty");
        if (heap.size() == 1) {
            int min = heap.getFirst();
            heap.clear();
            return min;
        }
        // Move the root to the end so it can be removed efficiently.
        // The former last element becomes the new root and may need to move down.
        swap(heap, 0, heap.size() - 1);
        int min = heap.removeLast();
        heapifyDownMin(heap, 0);
        return min;
    }

// Restores the Min Heap property from this index downward.
// Select the smaller child; swap only when that child is smaller than the parent.
// Each swap moves down one tree level, so the time complexity is O(log n).
    private static void heapifyDownMin(ArrayList<Integer> heap, int index) {
        if (index < 0 || index > heap.size() - 1) return;
        int leftChildIndex = 2 * index + 1;
        int rightChildIndex = 2 * index + 2;
        int minIndex = index;
        if (leftChildIndex < heap.size() && heap.get(minIndex) > heap.get(leftChildIndex)) {
            minIndex = leftChildIndex;
        }
        if (rightChildIndex < heap.size() && heap.get(minIndex) > heap.get(rightChildIndex)) {
            minIndex = rightChildIndex;
        }
        if (minIndex == index) {
            return;
        }
        swap(heap, minIndex, index);
        heapifyDownMin(heap, minIndex);
    }

    private static void swap(ArrayList<Integer> heap, int index1, int index2) {
        int temp = heap.get(index1);
        heap.set(index1, heap.get(index2));
        heap.set(index2, temp);

    }

// Removes and returns the maximum element, which is always at the root (index 0).
// Time: O(log n) because the replacement may need to move down.
    static Integer deleteMax(ArrayList<Integer> heap) {
        if (heap.isEmpty()) throw new IllegalArgumentException("Heap is empty");
        if (heap.size() == 1) {
            int min = heap.getFirst();
            heap.clear();
            return min;
        }
        swap(heap, 0, heap.size() - 1);
        int max = heap.removeLast();
        heapifyDownMax(heap, 0);
        return max;
    }

    // Restores the Max Heap property by repeatedly swapping with the larger child.
    // At most one root-to-leaf path is traversed: O(log n).
    private static void heapifyDownMax(ArrayList<Integer> heap, int index) {
        if (index < 0 || index > heap.size() - 1) return;
        int leftChildIndex = 2 * index + 1;
        int rightChildIndex = 2 * index + 2;
        int maxIndex = index;
        if (leftChildIndex < heap.size() && heap.get(maxIndex) < heap.get(leftChildIndex)) {
            maxIndex = leftChildIndex;
        }
        if (rightChildIndex < heap.size() && heap.get(maxIndex) < heap.get(rightChildIndex)) {
            maxIndex = rightChildIndex;
        }
        if (maxIndex == index) {
            return;
        }
        swap(heap, maxIndex, index);
        heapifyDownMax(heap, maxIndex);
    }

    /*
     * Deletes the first occurrence of an arbitrary value from a Min Heap.
     * Searching is O(n), since a heap does not provide efficient arbitrary lookup.
     * After replacement, heap order may need restoration upward or downward.
     * Overall time complexity: O(n), dominated by the search.
     */
    static boolean deleteElementMinHeap(ArrayList<Integer> heap, int value) {
        if (heap.isEmpty()) throw new IllegalArgumentException("Heap is empty");
        if (heap.size() == 1 && value == heap.getFirst()) {
            heap.clear();
            return true;
        } else if (heap.size() == 1) {
            return false;
        }
        boolean found = false;
        int i = 0;
        for (; i < heap.size(); i++) {
            if (heap.get(i) == value) {
                found = true;
                break;
            }
        }
        if (found) {
// Replace the target with the last element, then shrink the heap.
// The replacement may violate the parent relationship or a child relationship.
            swap(heap, i, heap.size() - 1);
            heap.removeLast();
// If the replacement is smaller than its parent, it moves toward the root.
// Otherwise this call makes no swaps; heapify-down then checks its children.
            heapifyUpMin(heap, i);//it will return in first call if it doesn't violate heap invariant
            heapifyDownMin(heap, i);//it will return in first call if it doesn't violate heap invariant
        }
        return found;
    }

    // Restores Min Heap order toward the root by comparing with the parent.
// Each recursive call moves up one level: O(log n).
    private static void heapifyUpMin(ArrayList<Integer> heap, int index) {
        if (index < 0 || index > heap.size() - 1) return;
        int parentIndex = (index - 1) / 2;
        if (heap.get(parentIndex) > heap.get(index)) {
            swap(heap, parentIndex, index);
            heapifyUpMin(heap, parentIndex);
        }
    }

    /*
     * Deletes the first occurrence of an arbitrary value from a Max Heap.
     * Searching is O(n); restoring heap order takes O(log n).
     * Overall time complexity: O(n), dominated by the search.
     */
    static boolean deleteElementMaxHeap(ArrayList<Integer> heap, int value) {
        if (heap.isEmpty()) throw new IllegalArgumentException("Heap is empty");
        if (heap.size() == 1 && value == heap.getFirst()) {
            heap.clear();
            return true;
        } else if (heap.size() == 1) {
            return false;
        }
        boolean found = false;
        int i = 0;
        for (; i < heap.size(); i++) {
            if (heap.get(i) == value) {
                found = true;
                break;
            }
        }
        if (found) {
            swap(heap, i, heap.size() - 1);
            heap.removeLast();
// If the replacement is greater than its parent, it moves toward the root.
// Otherwise this call makes no swaps; heapify-down checks its children.
            heapifyUpMax(heap, i);//it will return in first call if it doesn't violate heap invariant
            heapifyDownMax(heap, i);//it will return in first call if it doesn't violate heap invariant
        }
        return found;
    }

    // Restores Max Heap order toward the root by comparing with the parent.
    // Each recursive call moves up one level: O(log n)
    private static void heapifyUpMax(ArrayList<Integer> heap, int index) {
        if (index < 0 || index > heap.size() - 1) return;
        int parentIndex = (index - 1) / 2;
        if (heap.get(parentIndex) < heap.get(index)) {
            swap(heap, parentIndex, index);
            heapifyUpMax(heap, parentIndex);
        }
    }


    // Demonstrates root deletion, arbitrary deletion, missing values,
// single-element heaps, empty heaps, and replacement movement in both directions.
    static void main() {
        ArrayList<Integer> minHeap =
                new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50, 60));

        ArrayList<Integer> maxHeap =
                new ArrayList<>(Arrays.asList(90, 70, 80, 40, 50, 60));
        System.out.println("Original Min Heap: " + minHeap);
        System.out.println("Delete Min: " + deleteMin(minHeap));
        System.out.println("After Delete Min Heap: " + minHeap);

        System.out.println("Original Max Heap: " + maxHeap);
        System.out.println("Delete Max: " + deleteMax(maxHeap));
        System.out.println("After Delete Max Heap: " + maxHeap);

        System.out.println("Original Min Heap: " + minHeap);
        System.out.println("Delete arbitrary 40 from Min Heap: "
                + deleteElementMinHeap(minHeap, 40));
        System.out.println("After Delete Min Heap: " + minHeap);

        System.out.println("Original Max Heap: " + maxHeap);
        System.out.println("Delete arbitrary 50 from Max Heap: "
                + deleteElementMaxHeap(maxHeap, 50));
        System.out.println("After Delete Max Heap: " + maxHeap);

        System.out.println("Original Min Heap: " + minHeap);
        System.out.println("Delete arbitrary 40 from Min Heap: "
                + deleteElementMinHeap(minHeap, 40));
        System.out.println("After Delete Min Heap: " + minHeap);

        System.out.println("Original Max Heap: " + maxHeap);
        System.out.println("Delete arbitrary 50 from Max Heap: "
                + deleteElementMaxHeap(maxHeap, 50));
        System.out.println("After Delete Max Heap: " + maxHeap);

        System.out.println("Single Element: ");

        minHeap =
                new ArrayList<>() {{
                    add(10);
                }};

        maxHeap =
                new ArrayList<>() {{
                    add(90);
                }};

        System.out.println("Original Min Heap: " + minHeap);
        System.out.println("Delete Min: " + deleteMin(minHeap));
        System.out.println("After Delete Min Heap: " + minHeap);

        System.out.println("Original Max Heap: " + maxHeap);
        System.out.println("Delete Max: " + deleteMax(maxHeap));
        System.out.println("After Delete Max Heap: " + maxHeap);

        minHeap =
                new ArrayList<>() {{
                    add(10);
                }};

        maxHeap =
                new ArrayList<>() {{
                    add(90);
                }};

        System.out.println("Original Min Heap: " + minHeap);
        System.out.println("Delete Min: " + deleteElementMinHeap(minHeap, 10));
        System.out.println("After Delete Min Heap: " + minHeap);

        System.out.println("Original Max Heap: " + maxHeap);
        System.out.println("Delete Max: " + deleteElementMaxHeap(maxHeap, 90));
        System.out.println("After Delete Max Heap: " + maxHeap);

        minHeap =
                new ArrayList<>() {{
                    add(10);
                }};

        maxHeap =
                new ArrayList<>() {{
                    add(90);
                }};

        System.out.println("Original Min Heap: " + minHeap);
        System.out.println("Delete Min: " + deleteElementMinHeap(minHeap, 20));
        System.out.println("After Delete Min Heap: " + minHeap);

        System.out.println("Original Max Heap: " + maxHeap);
        System.out.println("Delete Max: " + deleteElementMaxHeap(maxHeap, 80));
        System.out.println("After Delete Max Heap: " + maxHeap);

        System.out.println("Empty Heap: ");
        try {
            System.out.println("Delete Min: " + deleteMin(new ArrayList<>()));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println("Delete Max: " + deleteMax(new ArrayList<>()));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("check heapify Up: ");

        minHeap =
                new ArrayList<>() {{
                    add(10);
                    add(20);
                    add(15);
                    add(30);
                    add(40);
                    add(25);
                    add(18);
                }};

        System.out.println("Original Min Heap: " + minHeap);
        System.out.println("Delete Min: " + deleteElementMinHeap(minHeap, 30));
        System.out.println("After Delete Min Heap: " + minHeap);
        minHeap =
                new ArrayList<>() {{
                    add(1);
                    add(2);
                    add(3);
                    add(4);
                    add(5);
                    add(6);
                    add(7);
                    add(8);
                    add(9);
                }};
        System.out.println("Original Min Heap: " + minHeap);
        System.out.println("Delete Min: " + deleteElementMinHeap(minHeap, 2));
        System.out.println("After Delete Min Heap: " + minHeap);

        maxHeap =
                new ArrayList<>() {{
                    add(100);
                    add(90);
                    add(80);
                    add(70);
                    add(60);
                    add(50);
                    add(40);
                }};

        System.out.println("Original Max Heap: " + maxHeap);
        System.out.println("Delete Max: " + deleteElementMaxHeap(maxHeap, 70));
        System.out.println("After Delete Max Heap: " + maxHeap);
        maxHeap =
                new ArrayList<>() {{
                    add(100);
                    add(50);
                    add(90);
                    add(40);
                    add(45);
                    add(80);
                    add(85);
                }};
        System.out.println("Original Max Heap: " + maxHeap);
        System.out.println("Delete Max: " + deleteElementMaxHeap(maxHeap, 40));
        System.out.println("After Delete Max Heap: " + maxHeap);

        maxHeap = new ArrayList<>(
                Arrays.asList(100, 90, 80, 70, 60, 50, 40, 30, 20)
        );

        System.out.println("Original Max Heap: " + maxHeap);
        System.out.println("Delete Max: " + deleteElementMaxHeap(maxHeap, 90));
        System.out.println("After Delete Max Heap: " + maxHeap);

        /*
         * The expected output below records the results of the test cases.
         * For arbitrary deletion, the two Min Heap and two Max Heap cases
         * exercise replacement moving upward and downward.
         *
          console o/p:
            Original Min Heap: [10, 20, 30, 40, 50, 60]
            Delete Min: 10
            After Delete Min Heap: [20, 40, 30, 60, 50]
            Original Max Heap: [90, 70, 80, 40, 50, 60]
            Delete Max: 90
            After Delete Max Heap: [80, 70, 60, 40, 50]
            Original Min Heap: [20, 40, 30, 60, 50]
            Delete arbitrary 40 from Min Heap: true
            After Delete Min Heap: [20, 50, 30, 60]
            Original Max Heap: [80, 70, 60, 40, 50]
            Delete arbitrary 50 from Max Heap: true
            After Delete Max Heap: [80, 70, 60, 40]
            Original Min Heap: [20, 50, 30, 60]
            Delete arbitrary 40 from Min Heap: false
            After Delete Min Heap: [20, 50, 30, 60]
            Original Max Heap: [80, 70, 60, 40]
            Delete arbitrary 50 from Max Heap: false
            After Delete Max Heap: [80, 70, 60, 40]
            Single Element:
            Original Min Heap: [10]
            Delete Min: 10
            After Delete Min Heap: []
            Original Max Heap: [90]
            Delete Max: 90
            After Delete Max Heap: []
            Original Min Heap: [10]
            Delete Min: true
            After Delete Min Heap: []
            Original Max Heap: [90]
            Delete Max: true
            After Delete Max Heap: []
            Original Min Heap: [10]
            Delete Min: false
            After Delete Min Heap: [10]
            Original Max Heap: [90]
            Delete Max: false
            After Delete Max Heap: [90]
            Empty Heap:
            Heap is empty
            Heap is empty
            check heapify Up:
            Original Min Heap: [10, 20, 15, 30, 40, 25, 18]
            Delete Min: true
            After Delete Min Heap: [10, 18, 15, 20, 40, 25]
            Original Min Heap: [1, 2, 3, 4, 5, 6, 7, 8, 9]
            Delete Min: true
            After Delete Min Heap: [1, 4, 3, 8, 5, 6, 7, 9]
            Original Max Heap: [100, 90, 80, 70, 60, 50, 40]
            Delete Max: true
            After Delete Max Heap: [100, 90, 80, 40, 60, 50]
            Original Max Heap: [100, 50, 90, 40, 45, 80, 85]
            Delete Max: true
            After Delete Max Heap: [100, 85, 90, 50, 45, 80]
            Original Max Heap: [100, 90, 80, 70, 60, 50, 40, 30, 20]
            Delete Max: true
            After Delete Max Heap: [100, 70, 80, 30, 60, 50, 40, 20]
        */
    }
}
