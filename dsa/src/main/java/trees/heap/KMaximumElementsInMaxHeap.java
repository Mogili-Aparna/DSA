
package trees.heap;

import java.util.*;

class KMaximumElementsInMaxHeap {

    // Stores a heap value together with its position in the original array.
    // The index lets us discover that node's children in the original heap.
    record HeapNode(int value, int index) {}

    // Approach 1: Using a temporary Max PriorityQueue
    // The input must be a max-oriented PriorityQueue (largest element at the head).
    // Polling k times gives the k largest values in descending order.
    // The polled values are saved and then reinserted so the input queue is restored.
    // Time: O(k log n) for k removals and k restorations; auxiliary space: O(k).
    static List<Integer> findKMaximumStack(PriorityQueue<Integer> heap, int k) {
        if(heap==null || heap.isEmpty() || k<=0 || k>heap.size()){
            throw new IllegalArgumentException("invalid inputs");
        }
        Stack<Integer> stack = new Stack<>(); // Temporarily holds removed values for restoration.
        ArrayList<Integer> result = new ArrayList<>(); // Stores the k largest values in poll order.
        int index = 0;
        // Each poll removes the current maximum from the temporary max heap.
        while(index<k){
            int value = heap.poll();
            result.add(value);
            stack.push(value);
            index++;
        }
        // Restore all removed values; the PriorityQueue rebuilds its heap ordering as values are added.
        while(!stack.isEmpty()){
            heap.offer(stack.pop());
        }
        return result;
    }

    // Approach 2: Using a candidate Max PriorityQueue
    // The original array represents a max heap and is not modified.
    // Only the root is initially a candidate. After removing a candidate,
    // its children become candidates because they are the only newly reachable
    // nodes that could be among the next largest values.
    // Time: O(k log k); auxiliary space: O(k) for the candidate queue and result.
    static List<Integer> findKMaximumHeap(ArrayList<Integer> heap, int k) {
        if(heap==null || heap.isEmpty() || k<=0 || k>heap.size()){
            throw new IllegalArgumentException("invalid inputs");
        }

        // Order candidates by their actual values in descending order.
        // Using Integer.compare avoids comparator subtraction overflow.
        PriorityQueue<HeapNode> maxHeap =
                new PriorityQueue<>((a, b) -> Integer.compare(b.value(), a.value()));

        // In a max heap, index 0 contains the largest value, so it is the first candidate.
        maxHeap.offer(new HeapNode(heap.getFirst(), 0));
        ArrayList<Integer> result = new ArrayList<>();
        int index = 0;

        // Repeatedly take the largest currently available candidate until k values are collected.
        while(!maxHeap.isEmpty() && index<k){
            HeapNode node = maxHeap.poll();
            // Convert the current node's array index to its left and right child indices.
            int lIndex = 2 * node.index() + 1;
            int rIndex = 2 * node.index() + 2;
            // Check each child independently: a complete binary heap may have only a left child.
            if(lIndex < heap.size()) {
                maxHeap.offer(new HeapNode(heap.get(lIndex), lIndex));
            }
            if(rIndex < heap.size()) {
                maxHeap.offer(new HeapNode(heap.get(rIndex), rIndex));
            }

            index++;
            result.add(node.value()); // The polled candidate is the next largest value.
        }
        return result;
    }

    static void main() {

        // 1. Normal case
        runTest(
                "Normal case",
                new ArrayList<>(Arrays.asList(90, 70, 80, 40, 50, 60, 75)),
                3
        );

        // 2. k = 1
        runTest(
                "First maximum",
                new ArrayList<>(Arrays.asList(90, 70, 80, 40, 50, 60, 75)),
                1
        );

        // 3. k = heap size
        runTest(
                "All elements",
                new ArrayList<>(Arrays.asList(90, 70, 80, 40, 50, 60, 75)),
                7
        );

        // 4. Single-element heap
        runTest(
                "Single element",
                new ArrayList<>(Arrays.asList(90)),
                1
        );

        // 5. Duplicate elements
        runTest(
                "Duplicates",
                new ArrayList<>(Arrays.asList(100, 90, 90, 80, 80, 70)),
                4
        );

        // 6. Negative numbers
        runTest(
                "Negative numbers",
                new ArrayList<>(Arrays.asList(-1, -5, -3, -10, -8, -7)),
                3
        );

        // 7. Zero k
        runTest(
                "Zero k",
                new ArrayList<>(Arrays.asList(90, 70, 80)),
                0
        );

        // 8. Negative k
        runTest(
                "Negative k",
                new ArrayList<>(Arrays.asList(90, 70, 80)),
                -2
        );

        // 9. k greater than heap size
        runTest(
                "k greater than heap size",
                new ArrayList<>(Arrays.asList(90, 70, 80)),
                4
        );

        // 10. Empty heap
        runTest(
                "Empty heap",
                new ArrayList<>(),
                1
        );

        // 11. Null heap
        runTest(
                "Null heap",
                null,
                1
        );
        // 12. Heap with only a left child (checks independent child-boundary handling).
        runTest("Only left child", new ArrayList<>(Arrays.asList(10, 5)), 2);

        // 13. Integer.MIN_VALUE (checks that the implementation does not negate values).
        runTest("Integer.MIN_VALUE", new ArrayList<>(Arrays.asList(0, Integer.MIN_VALUE)), 2);
    }

    static void runTest(
            String testName,
            ArrayList<Integer> heap,
            int k
    ) {

        ArrayList<Integer> original =
                heap == null ? null : new ArrayList<>(heap);

        System.out.println("\nTest: " + testName);
        System.out.println("Original Heap: " + heap);
        System.out.println("k = " + k);

        System.out.println("Approach 1: Using Max PriorityQueue");

        try {
            PriorityQueue<Integer> maxQueue =
                    heap == null
                            ? null
                            : new PriorityQueue<>(
                            Math.max(1, heap.size()), // PriorityQueue does not accept an initial capacity of zero.
                            Collections.reverseOrder()
                    );

            if (maxQueue != null) {
                maxQueue.addAll(heap);
            }

            List<Integer> result = findKMaximumStack(maxQueue, k);

            System.out.println("Result: " + result);
            System.out.println("Original heap unchanged: " +
                    (heap == null
                            ? original == null
                            : heap.equals(original)));

        } catch (Exception e) {
            System.out.println("Exception: " +
                    e.getClass().getSimpleName() +
                    " - " + e.getMessage());
        }

        System.out.println("----------------------------------------");

        System.out.println("Approach 2: Using Candidate Max Heap");

        try {
            List<Integer> result = findKMaximumHeap(heap, k);

            System.out.println("Result: " + result);
            System.out.println("Original heap unchanged: " +
                    (heap == null
                            ? original == null
                            : heap.equals(original)));

        } catch (Exception e) {
            System.out.println("Exception: " +
                    e.getClass().getSimpleName() +
                    " - " + e.getMessage());
        }

        System.out.println("========================================");
        /*
         console o/p:
            Test: Normal case
            Original Heap: [90, 70, 80, 40, 50, 60, 75]
            k = 3
            Approach 1: Using Max PriorityQueue
            Result: [90, 80, 75]
            Original heap unchanged: true
            ----------------------------------------
            Approach 2: Using Candidate Max Heap
            Result: [90, 80, 75]
            Original heap unchanged: true
            ========================================

            Test: First maximum
            Original Heap: [90, 70, 80, 40, 50, 60, 75]
            k = 1
            Approach 1: Using Max PriorityQueue
            Result: [90]
            Original heap unchanged: true
            ----------------------------------------
            Approach 2: Using Candidate Max Heap
            Result: [90]
            Original heap unchanged: true
            ========================================

            Test: All elements
            Original Heap: [90, 70, 80, 40, 50, 60, 75]
            k = 7
            Approach 1: Using Max PriorityQueue
            Result: [90, 80, 75, 70, 60, 50, 40]
            Original heap unchanged: true
            ----------------------------------------
            Approach 2: Using Candidate Max Heap
            Result: [90, 80, 75, 70, 60, 50, 40]
            Original heap unchanged: true
            ========================================

            Test: Single element
            Original Heap: [90]
            k = 1
            Approach 1: Using Max PriorityQueue
            Result: [90]
            Original heap unchanged: true
            ----------------------------------------
            Approach 2: Using Candidate Max Heap
            Result: [90]
            Original heap unchanged: true
            ========================================

            Test: Duplicates
            Original Heap: [100, 90, 90, 80, 80, 70]
            k = 4
            Approach 1: Using Max PriorityQueue
            Result: [100, 90, 90, 80]
            Original heap unchanged: true
            ----------------------------------------
            Approach 2: Using Candidate Max Heap
            Result: [100, 90, 90, 80]
            Original heap unchanged: true
            ========================================

            Test: Negative numbers
            Original Heap: [-1, -5, -3, -10, -8, -7]
            k = 3
            Approach 1: Using Max PriorityQueue
            Result: [-1, -3, -5]
            Original heap unchanged: true
            ----------------------------------------
            Approach 2: Using Candidate Max Heap
            Result: [-1, -3, -5]
            Original heap unchanged: true
            ========================================

            Test: Zero k
            Original Heap: [90, 70, 80]
            k = 0
            Approach 1: Using Max PriorityQueue
            Exception: IllegalArgumentException - invalid inputs
            ----------------------------------------
            Approach 2: Using Candidate Max Heap
            Exception: IllegalArgumentException - invalid inputs
            ========================================

            Test: Negative k
            Original Heap: [90, 70, 80]
            k = -2
            Approach 1: Using Max PriorityQueue
            Exception: IllegalArgumentException - invalid inputs
            ----------------------------------------
            Approach 2: Using Candidate Max Heap
            Exception: IllegalArgumentException - invalid inputs
            ========================================

            Test: k greater than heap size
            Original Heap: [90, 70, 80]
            k = 4
            Approach 1: Using Max PriorityQueue
            Exception: IllegalArgumentException - invalid inputs
            ----------------------------------------
            Approach 2: Using Candidate Max Heap
            Exception: IllegalArgumentException - invalid inputs
            ========================================

            Test: Empty heap
            Original Heap: []
            k = 1
            Approach 1: Using Max PriorityQueue
            Exception: IllegalArgumentException - invalid inputs
            ----------------------------------------
            Approach 2: Using Candidate Max Heap
            Exception: IllegalArgumentException - invalid inputs
            ========================================

            Test: Null heap
            Original Heap: null
            k = 1
            Approach 1: Using Max PriorityQueue
            Exception: IllegalArgumentException - invalid inputs
            ----------------------------------------
            Approach 2: Using Candidate Max Heap
            Exception: IllegalArgumentException - invalid inputs
            ========================================

            Test: Only left child
            Original Heap: [10, 5]
            k = 2
            Approach 1: Using Max PriorityQueue
            Result: [10, 5]
            Original heap unchanged: true
            ----------------------------------------
            Approach 2: Using Candidate Max Heap
            Result: [10, 5]
            Original heap unchanged: true
            ========================================

            Test: Integer.MIN_VALUE
            Original Heap: [0, -2147483648]
            k = 2
            Approach 1: Using Max PriorityQueue
            Result: [0, -2147483648]
            Original heap unchanged: true
            ----------------------------------------
            Approach 2: Using Candidate Max Heap
            Result: [0, -2147483648]
            Original heap unchanged: true
            ========================================
        */
    }
}
