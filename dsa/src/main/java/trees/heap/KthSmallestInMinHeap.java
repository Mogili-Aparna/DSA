package trees.heap;

import java.util.*;

/*
 * A Min Heap guarantees that its root is the smallest element.
 * Its array representation is not globally sorted.
 * The two methods below demonstrate different ways to find the kth smallest.
 */
class KthSmallestInMinHeap {

    // Stores a value and its index in the original heap.
    // The index can be used to locate the node's children.
    record HeapNode(int value, int index) {}

    /*
     * Approach 1: Poll k-1 smallest values, then peek at the next value.
     * Store removed values in a stack and reinsert them to restore the queue's contents.
     * Time: O(k log n). Extra space: O(k).
     * The supplied PriorityQueue is temporarily modified; its internal arrangement
     * may differ after the values are reinserted.
     */
    static Integer findKthSmallestStack(PriorityQueue<Integer> heap, int k) {
        if(heap == null || heap.isEmpty() || k <= 0 || k > heap.size()) {
            throw new IllegalArgumentException("invalid inputs");
        }
        // Temporarily store the k-1 smallest values removed from the queue.
        Stack<Integer> stack = new Stack<>();
        int index = 0;
        while(index<k-1){
            stack.push(heap.poll());
            index++;
        }
        // The root is now the kth smallest because k-1 smaller values were removed.
        int min = heap.peek();
        // Restore the temporarily removed values to the PriorityQueue.
        while(!stack.isEmpty()){
            heap.add(stack.pop());
        }
        return min;
    }
    /*
     * Approach 2: Use a temporary PriorityQueue of candidate nodes.
     * Start with the original root. Each time a candidate is polled, add its
     * existing children from the original heap to the candidate queue.
     * After k-1 polls, the candidate queue's root is the kth smallest.
     * Time: O(k log k). Extra space: O(k).
     * The original heap is never modified.
     */
    static Integer findKthSmallestMinHeap(ArrayList<Integer> heap, int k) {
        if(heap == null || heap.isEmpty() || k <= 0 || k > heap.size()) {
            throw new IllegalArgumentException("invalid inputs");
        }
        // Order candidates by value so the smallest candidate is always at the root.
        PriorityQueue<HeapNode> minHeap_tmp = new PriorityQueue<>((s1, s2) -> Integer.compare(s1.value, s2.value));
        int index = 0;
        // Initially, the original root is the only candidate.
        minHeap_tmp.offer(new HeapNode(heap.getFirst(),0));
        while(!minHeap_tmp.isEmpty() && index < k-1){
            // Remove the smallest candidate and inspect its children in the original heap.
            HeapNode heapNode = minHeap_tmp.poll();
            // For a 0-based binary heap array:
            // left child = 2 * index + 1; right child = 2 * index + 2.
            int lindex = (2*heapNode.index)+1;
            int rindex = (2*heapNode.index)+2;
            // Add a child only if its calculated index exists in the original heap.
            if(lindex<heap.size()){
                minHeap_tmp.offer(new HeapNode(heap.get(lindex),lindex));
            }
            if(rindex<heap.size()){
                minHeap_tmp.offer(new HeapNode(heap.get(rindex),rindex));
            }
            index++;
        }
        // After k-1 polls, the smallest remaining candidate is the kth smallest.
        return minHeap_tmp.peek() != null?minHeap_tmp.peek().value:null;
    }

    static void main() {

        // 1. Normal case
        runTest(
                "Normal case",
                new ArrayList<>(Arrays.asList(10, 20, 15, 30, 40, 25, 18)),
                3
        );

        // 2. First smallest element (k = 1)
        runTest(
                "First smallest",
                new ArrayList<>(Arrays.asList(10, 20, 15, 30, 40, 25, 18)),
                1
        );

        // 3. Last smallest element (k = heap size)
        runTest(
                "Last smallest",
                new ArrayList<>(Arrays.asList(10, 20, 15, 30, 40, 25, 18)),
                7
        );

        // 4. Single-element heap
        runTest(
                "Single element",
                new ArrayList<>(Arrays.asList(10)),
                1
        );

        // 5. Duplicate elements
        runTest(
                "Duplicates",
                new ArrayList<>(Arrays.asList(1, 1, 2, 3, 3, 4)),
                4
        );

        // 6. Negative numbers
        runTest(
                "Negative numbers",
                new ArrayList<>(Arrays.asList(-10, -5, -8, 0, 2, -3)),
                3
        );

        // 7. k = 0 (invalid)
        runTest(
                "Zero k",
                new ArrayList<>(Arrays.asList(10, 20, 15)),
                0
        );

        // 8. Negative k (invalid)
        runTest(
                "Negative k",
                new ArrayList<>(Arrays.asList(10, 20, 15)),
                -2
        );

        // 9. k greater than heap size (invalid)
        runTest(
                "k greater than heap size",
                new ArrayList<>(Arrays.asList(10, 20, 15)),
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
    }

    // Runs both approaches and checks whether the original ArrayList remains unchanged.
    static void runTest(String testName, ArrayList<Integer> heap, int k) {

        // Keep a snapshot for the unchanged-input check.
        ArrayList<Integer> original =
                heap == null ? null : new ArrayList<>(heap);

        System.out.println("\nTest: " + testName);
        System.out.println("Original Heap: " + heap);
        System.out.println("k = " + k);

        System.out.println("Approach 1: Using Stack:");
        try {
            // Approach 1 polls its input, so pass it a separate PriorityQueue
            PriorityQueue<Integer> pq = heap==null?null:new PriorityQueue<Integer>(heap);
            PriorityQueue<Integer> pq1 = heap==null?null:new PriorityQueue<Integer>(heap);
            Integer result = findKthSmallestStack(pq1, k);
            System.out.println("Result: " + result);
            System.out.println("Heap unchanged: " +
                    (Objects.equals(pq1, pq)));
        } catch (Exception e) {
            System.out.println("Exception: " + e.getClass().getSimpleName()
                    + " - " + e.getMessage());
        }
        System.out.println("-------------------------------------------------------------");
        System.out.println("Approach 2: Using MinHeap:");
        try {
            // Approach 2 reads the original heap and manages candidates separately.
            Integer result = findKthSmallestMinHeap(heap, k);
            System.out.println("Result: " + result);
            System.out.println("Heap unchanged: " +
                    (heap == null ? original == null : heap.equals(original)));
        } catch (Exception e) {
            System.out.println("Exception: " + e.getClass().getSimpleName()
                    + " - " + e.getMessage());
        }
        System.out.println("===============================================================");

        /*
          console o/p:
            Test: Normal case
            Original Heap: [10, 20, 15, 30, 40, 25, 18]
            k = 3
            Approach 1: Using Stack:
            Result: 18
            Heap unchanged: false
            -------------------------------------------------------------
            Approach 2: Using MinHeap:
            Result: 18
            Heap unchanged: true
            ===============================================================

            Test: First smallest
            Original Heap: [10, 20, 15, 30, 40, 25, 18]
            k = 1
            Approach 1: Using Stack:
            Result: 10
            Heap unchanged: false
            -------------------------------------------------------------
            Approach 2: Using MinHeap:
            Result: 10
            Heap unchanged: true
            ===============================================================

            Test: Last smallest
            Original Heap: [10, 20, 15, 30, 40, 25, 18]
            k = 7
            Approach 1: Using Stack:
            Result: 40
            Heap unchanged: false
            -------------------------------------------------------------
            Approach 2: Using MinHeap:
            Result: 40
            Heap unchanged: true
            ===============================================================

            Test: Single element
            Original Heap: [10]
            k = 1
            Approach 1: Using Stack:
            Result: 10
            Heap unchanged: false
            -------------------------------------------------------------
            Approach 2: Using MinHeap:
            Result: 10
            Heap unchanged: true
            ===============================================================

            Test: Duplicates
            Original Heap: [1, 1, 2, 3, 3, 4]
            k = 4
            Approach 1: Using Stack:
            Result: 3
            Heap unchanged: false
            -------------------------------------------------------------
            Approach 2: Using MinHeap:
            Result: 3
            Heap unchanged: true
            ===============================================================

            Test: Negative numbers
            Original Heap: [-10, -5, -8, 0, 2, -3]
            k = 3
            Approach 1: Using Stack:
            Result: -5
            Heap unchanged: false
            -------------------------------------------------------------
            Approach 2: Using MinHeap:
            Result: -5
            Heap unchanged: true
            ===============================================================

            Test: Zero k
            Original Heap: [10, 20, 15]
            k = 0
            Approach 1: Using Stack:
            Exception: IllegalArgumentException - invalid inputs
            -------------------------------------------------------------
            Approach 2: Using MinHeap:
            Exception: IllegalArgumentException - invalid inputs
            ===============================================================

            Test: Negative k
            Original Heap: [10, 20, 15]
            k = -2
            Approach 1: Using Stack:
            Exception: IllegalArgumentException - invalid inputs
            -------------------------------------------------------------
            Approach 2: Using MinHeap:
            Exception: IllegalArgumentException - invalid inputs
            ===============================================================

            Test: k greater than heap size
            Original Heap: [10, 20, 15]
            k = 4
            Approach 1: Using Stack:
            Exception: IllegalArgumentException - invalid inputs
            -------------------------------------------------------------
            Approach 2: Using MinHeap:
            Exception: IllegalArgumentException - invalid inputs
            ===============================================================

            Test: Empty heap
            Original Heap: []
            k = 1
            Approach 1: Using Stack:
            Exception: IllegalArgumentException - invalid inputs
            -------------------------------------------------------------
            Approach 2: Using MinHeap:
            Exception: IllegalArgumentException - invalid inputs
            ===============================================================

            Test: Null heap
            Original Heap: null
            k = 1
            Approach 1: Using Stack:
            Exception: IllegalArgumentException - invalid inputs
            -------------------------------------------------------------
            Approach 2: Using MinHeap:
            Exception: IllegalArgumentException - invalid inputs
            ===============================================================
        */
    }
}