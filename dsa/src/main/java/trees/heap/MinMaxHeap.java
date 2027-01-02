package trees.heap;

import java.util.*;

class MinMaxHeap {

    static class HeapNode {
        int value;
        int minHeapIndex;
        int maxHeapIndex;
        public HeapNode(int value, int minHeapIndex, int maxHeapIndex) {
            this.value = value;
            this.minHeapIndex = minHeapIndex;
            this.maxHeapIndex = maxHeapIndex;
        }
        public HeapNode(int value) {
            this.value = value;
        }
    }
    static class MinMaxHeapDS {

        ArrayList<HeapNode> minHeap;
        ArrayList<HeapNode> maxHeap;

        MinMaxHeapDS() {
            minHeap = new ArrayList<HeapNode>();
            maxHeap = new ArrayList<HeapNode>();
        }

        // Insert into both heaps
        void insert(int val) {
            HeapNode heapNode = new HeapNode(val,minHeap.size()-1,maxHeap.size()-1);
            minHeap.add(heapNode);
            maxHeap.add(heapNode);
            heapifyUp(minHeap,heapNode,true);
            heapifyUp(maxHeap,heapNode,false);
        }

        private void heapifyUp(ArrayList<HeapNode> heap, HeapNode heapNode, boolean isMin) {
            int parentIndex = (heap.size()-2)/2;
            if(parentIndex<heap.size() &&((isMin && heap.get(parentIndex).value>heapNode.value) ||(!isMin && heap.get(parentIndex).value<heapNode.value))){
                int temp = heap.get(parentIndex).value;
                heap.get(parentIndex).value = heapNode.value;
                heapNode.value = temp;
            }
            heapifyUp(heap,heapNode,isMin);
        }

        // Return minimum without deleting
        Integer getMin() {
            // TODO
            return null;
        }

        // Return maximum without deleting
        Integer getMax() {
            // TODO
            return null;
        }

        // Delete minimum from both heaps
        Integer deleteMin() {
            // TODO
            return null;
        }

        // Delete maximum from both heaps
        Integer deleteMax() {
            // TODO
            return null;
        }

        // Heap operations
        void minHeapifyUp(int index) {
            // TODO
        }

        void minHeapifyDown(int index) {
            // TODO
        }

        void maxHeapifyUp(int index) {
            // TODO
        }

        void maxHeapifyDown(int index) {
            // TODO
        }

        // Swap and update cross-reference indices
        void swapMinHeap(int i, int j) {
            // TODO
        }

        void swapMaxHeap(int i, int j) {
            // TODO
        }

        // Remove an arbitrary node from either heap
        void removeFromMinHeap(int index) {
            // TODO
        }

        void removeFromMaxHeap(int index) {
            // TODO
        }

        int size() {
            // TODO
            return 0;
        }

        boolean isEmpty() {
            // TODO
            return false;
        }
    }

    static void main() {

        MinMaxHeapDS ds = new MinMaxHeapDS();

        // Test 1: Basic insertion
        ds.insert(10);
        ds.insert(5);
        ds.insert(20);
        ds.insert(15);

        runTest("Minimum", 5, ds::getMin);
        runTest("Maximum", 20, ds::getMax);
        runTest("Size", 4, ds::size);

        // Test 2: Delete minimum
        runTest("Delete minimum", 5, ds::deleteMin);
        runTest("New minimum", 10, ds::getMin);
        runTest("Maximum unchanged", 20, ds::getMax);

        // Test 3: Delete maximum
        runTest("Delete maximum", 20, ds::deleteMax);
        runTest("New maximum", 15, ds::getMax);

        // Test 4: Duplicate values
        ds.insert(10);
        ds.insert(10);
        ds.insert(30);

        runTest("Duplicate minimum", 10, ds::getMin);
        runTest("Duplicate maximum", 30, ds::getMax);
        runTest("Delete duplicate minimum", 10, ds::deleteMin);
        runTest("Minimum after duplicate deletion", 10, ds::getMin);

        // Test 5: Negative values
        ds.insert(-10);
        ds.insert(-30);
        ds.insert(-5);

        runTest("Negative minimum", -30, ds::getMin);
        runTest("Negative maximum", 30, ds::getMax);

        // Test 6: Alternating deletions
        runTest("Delete maximum", 30, ds::deleteMax);
        runTest("Delete minimum", -30, ds::deleteMin);
        runTest("Current minimum", -10, ds::getMin);
        runTest("Current maximum", 15, ds::getMax);

        // Test 7: Single element
        MinMaxHeapDS single = new MinMaxHeapDS();
        single.insert(42);

        runTest("Single min", 42, single::getMin);
        runTest("Single max", 42, single::getMax);
        runTest("Single delete", 42, single::deleteMin);
        runTest("Empty after delete", true, single::isEmpty);

        // Test 8: Empty heap
        runTest("Empty size", 0, ds::size);
    }

    static void runTest(String name, Object expected,
                        java.util.function.Supplier<Object> actualSupplier) {
        try {
            Object actual = actualSupplier.get();

            if (Objects.equals(expected, actual)) {
                System.out.println("PASS: " + name);
            } else {
                System.out.println("FAIL: " + name
                        + " | Expected: " + expected
                        + " | Actual: " + actual);
            }
        } catch (Exception e) {
            System.out.println("FAIL: " + name
                    + " | Exception: " + e);
        }
    }
}