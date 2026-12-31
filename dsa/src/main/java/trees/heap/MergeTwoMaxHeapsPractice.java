package trees.heap;

import java.util.*;
/*
	                Approach 1	            Approach 2
Time	            O(T log T)	            O(T)
Auxiliary space	        O(T)	            O(T) combined array + O(T) recursion stack currently
Heap construction	Repeated insertion	    Bottom-up heapify
*/
public class MergeTwoMaxHeapsPractice {

    // Approach 1: Repeated insertion into a new Max Heap
    static ArrayList<Integer> mergeUsingInsertion(
            ArrayList<Integer> heap1,
            ArrayList<Integer> heap2) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a,b)->Integer.compare(b,a));
        if(heap1!=null) {
            maxHeap.addAll(heap1);
        }
        if(heap2!=null) {
            maxHeap.addAll(heap2);
        }
        //normally returning maxQueue here should be sufficient
        ArrayList<Integer> result = new ArrayList<>();//converting maxheap into res
        result.addAll(maxHeap);
        return result;
    }

    // Approach 2: Combine arrays + bottom-up Build Max Heap
    static ArrayList<Integer> mergeUsingHeapify(
            ArrayList<Integer> heap1,
            ArrayList<Integer> heap2) {
        ArrayList<Integer> combinedArray = new ArrayList<>();
        if(heap1!=null) {
            combinedArray.addAll(heap1);
        }
        if(heap2!=null) {
            combinedArray.addAll(heap2);
        }
        heapifyDownMax(combinedArray,(combinedArray.size()/2)-1);
        return combinedArray;
    }
    /*
        One improvement to consider:  heapifyDownMax() uses recursion to traverse all non-leaf indices.
        That creates O(N+M) recursion stack space.
        An iterative outer loop would avoid that overhead.
        inner heapify-down recursion only needs O(log(N+M)) stack space.
    */
    /* Outer traversal: process non-leaf nodes from the last one back to root. */
    private static void heapifyDownMax(ArrayList<Integer> arr, int nonLeafIndex) {
        if (nonLeafIndex < 0 || nonLeafIndex >= arr.size()) return;

        placeValueInCorrectPositionMax(arr, nonLeafIndex);
        heapifyDownMax(arr, nonLeafIndex - 1);
    }
    /* Inner heapify-down: restore the Max Heap property in this subtree. */
    private static void placeValueInCorrectPositionMax(ArrayList<Integer> arr, int nonLeafIndex) {
        if (nonLeafIndex < 0 || nonLeafIndex >= arr.size()) return;

        int leftIndex = nonLeafIndex * 2 + 1;
        int rightIndex = nonLeafIndex * 2 + 2;
        int maxIndex = nonLeafIndex;

        // Consider each child only if that child exists.
        if (leftIndex < arr.size() && arr.get(leftIndex) > arr.get(maxIndex)) {
            maxIndex = leftIndex;
        }
        if (rightIndex < arr.size() && arr.get(rightIndex) > arr.get(maxIndex)) {
            maxIndex = rightIndex;
        }

        // The current node is already >= both existing children.
        if (maxIndex == nonLeafIndex) return;

        // Move the larger child up and the current value down.
        swap(arr, nonLeafIndex, maxIndex);

        // The displaced value may still violate the heap property below.
        placeValueInCorrectPositionMax(arr, maxIndex);
    }
    private static void swap(ArrayList<Integer> heap, int index1, int index2) {
        int temp = heap.get(index1);
        heap.set(index1,heap.get(index2));
        heap.set(index2,temp);
    }

    // Helper: Verify whether an array satisfies Max Heap property
    static boolean isMaxHeap(List<Integer> heap) {

        if(heap==null || heap.isEmpty()) return true;
        int parentIndex = (heap.size()/2)-1;

        while (parentIndex >-1 && parentIndex < heap.size()) {
            int leftChildIndex = 2 * parentIndex + 1;
            int rightChildIndex = 2  * parentIndex+2;
           if(leftChildIndex<0 || rightChildIndex<0 )
               break;
            if(leftChildIndex < heap.size() && heap.get(leftChildIndex) > heap.get(parentIndex)){
                return false;
            }
            if(rightChildIndex < heap.size() && heap.get(rightChildIndex) > heap.get(parentIndex)){
                return false;
            }
            parentIndex=parentIndex-1;

        }
        return true;
    }

    // Helper: Verify the merged heap contains all input elements
    static boolean containsAllElements(
            List<Integer> actual,
            List<Integer> heap1,
            List<Integer> heap2) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int value : heap1) {
            map.put(value,map.getOrDefault(value,0)+1);
        }
        for(int value : heap2) {
            map.put(value,map.getOrDefault(value,0)+1);
        }
        for(int value : actual) {
            if(!map.containsKey(value)){
                return false;
            }
            int val = map.get(value)-1;
            if(val<0){
                return false;
            }
            map.put(value,val);
        }

        return true;
    }

    // Helper: Run tests for both approaches
    static void runTest(
            String testName,
            ArrayList<Integer> heap1,
            ArrayList<Integer> heap2) {

        ArrayList<Integer> result1 =
                mergeUsingInsertion(heap1, heap2);

        ArrayList<Integer> result2 =
                mergeUsingHeapify(heap1, heap2);

        int expectedSize = heap1.size() + heap2.size();

        System.out.println("\n" + testName);

        System.out.println("Insertion result: " + result1);
        System.out.println("Heapify result:   " + result2);

        boolean insertionValid =
                result1.size() == expectedSize
                        && isMaxHeap(result1)
                        && containsAllElements(result1, heap1, heap2);

        boolean heapifyValid =
                result2.size() == expectedSize
                        && isMaxHeap(result2)
                        && containsAllElements(result2, heap1, heap2);

        System.out.println("Insertion: " +
                (insertionValid ? "PASS" : "FAIL"));

        System.out.println("Heapify: " +
                (heapifyValid ? "PASS" : "FAIL"));
    }

    public static void main(String[] args) {

        // 1. Standard example
        runTest(
                "Test 1: Standard case",
                new ArrayList<>(Arrays.asList(10, 5, 6, 2)),
                new ArrayList<>(Arrays.asList(12, 7, 9))
        );

        // 2. Both heaps empty
        runTest(
                "Test 2: Both empty",
                new ArrayList<>(),
                new ArrayList<>()
        );

        // 3. First heap empty
        runTest(
                "Test 3: First heap empty",
                new ArrayList<>(),
                new ArrayList<>(Arrays.asList(10, 8, 5))
        );

        // 4. Second heap empty
        runTest(
                "Test 4: Second heap empty",
                new ArrayList<>(Arrays.asList(15, 10, 8)),
                new ArrayList<>()
        );

        // 5. Single element in both heaps
        runTest(
                "Test 5: Single elements",
                new ArrayList<>(Arrays.asList(10)),
                new ArrayList<>(Arrays.asList(20))
        );

        // 6. Duplicate values
        runTest(
                "Test 6: Duplicate values",
                new ArrayList<>(Arrays.asList(10, 10, 5)),
                new ArrayList<>(Arrays.asList(10, 5, 5))
        );

        // 7. All values equal
        runTest(
                "Test 7: All equal values",
                new ArrayList<>(Arrays.asList(8, 8, 8)),
                new ArrayList<>(Arrays.asList(8, 8))
        );

        // 8. Negative values
        runTest(
                "Test 8: Negative values",
                new ArrayList<>(Arrays.asList(-1, -3, -5)),
                new ArrayList<>(Arrays.asList(-2, -4, -6))
        );

        // 9. Mixed positive and negative values
        runTest(
                "Test 9: Mixed values",
                new ArrayList<>(Arrays.asList(10, -2, -5)),
                new ArrayList<>(Arrays.asList(7, 3, -8))
        );

        // 10. Integer boundary values
        runTest(
                "Test 10: Integer boundaries",
                new ArrayList<>(Arrays.asList(
                        Integer.MAX_VALUE, 0, Integer.MIN_VALUE)),
                new ArrayList<>(Arrays.asList(
                        100, -10, Integer.MIN_VALUE))
        );

        // 11. First heap much larger
        runTest(
                "Test 11: Unequal heap sizes",
                new ArrayList<>(Arrays.asList(
                        50, 40, 30, 20, 10, 5, 2)),
                new ArrayList<>(Arrays.asList(15))
        );

        // 12. Second heap much larger
        runTest(
                "Test 12: Second heap larger",
                new ArrayList<>(Arrays.asList(20)),
                new ArrayList<>(Arrays.asList(
                        100, 90, 80, 70, 60, 50))
        );

        // 13. Both heaps have the same values
        runTest(
                "Test 13: Identical heaps",
                new ArrayList<>(Arrays.asList(20, 10, 15)),
                new ArrayList<>(Arrays.asList(20, 10, 15))
        );

        // 14. Different heap shapes and sizes
        runTest(
                "Test 14: Different heap structures",
                new ArrayList<>(Arrays.asList(100, 50, 90, 20, 30)),
                new ArrayList<>(Arrays.asList(95, 80, 85, 10))
        );
        /*
          console o/p:
            Test 1: Standard case
            Insertion result: [12, 10, 9, 7, 6, 5, 2]
            Heapify result:   [12, 10, 9, 7, 6, 5, 2]
            Insertion: PASS
            Heapify: PASS

            Test 2: Both empty
            Insertion result: []
            Heapify result:   []
            Insertion: PASS
            Heapify: PASS

            Test 3: First heap empty
            Insertion result: [10, 8, 5]
            Heapify result:   [10, 8, 5]
            Insertion: PASS
            Heapify: PASS

            Test 4: Second heap empty
            Insertion result: [15, 10, 8]
            Heapify result:   [15, 10, 8]
            Insertion: PASS
            Heapify: PASS

            Test 5: Single elements
            Insertion result: [20, 10]
            Heapify result:   [20, 10]
            Insertion: PASS
            Heapify: PASS

            Test 6: Duplicate values
            Insertion result: [10, 10, 10, 5, 5, 5]
            Heapify result:   [10, 10, 10, 5, 5, 5]
            Insertion: PASS
            Heapify: PASS

            Test 7: All equal values
            Insertion result: [8, 8, 8, 8, 8]
            Heapify result:   [8, 8, 8, 8, 8]
            Insertion: PASS
            Heapify: PASS

            Test 8: Negative values
            Insertion result: [-1, -2, -3, -4, -5, -6]
            Heapify result:   [-1, -2, -3, -4, -5, -6]
            Insertion: PASS
            Heapify: PASS

            Test 9: Mixed values
            Insertion result: [10, 7, 3, -2, -5, -8]
            Heapify result:   [10, 7, 3, -2, -5, -8]
            Insertion: PASS
            Heapify: PASS

            Test 10: Integer boundaries
            Insertion result: [2147483647, 100, 0, -10, -2147483648, -2147483648]
            Heapify result:   [2147483647, 100, 0, -10, -2147483648, -2147483648]
            Insertion: PASS
            Heapify: PASS

            Test 11: Unequal heap sizes
            Insertion result: [50, 40, 30, 20, 15, 10, 5, 2]
            Heapify result:   [50, 40, 30, 20, 15, 10, 5, 2]
            Insertion: PASS
            Heapify: PASS

            Test 12: Second heap larger
            Insertion result: [100, 90, 80, 70, 60, 50, 20]
            Heapify result:   [100, 90, 80, 70, 60, 50, 20]
            Insertion: PASS
            Heapify: PASS

            Test 13: Identical heaps
            Insertion result: [20, 20, 15, 15, 10, 10]
            Heapify result:   [20, 20, 15, 15, 10, 10]
            Insertion: PASS
            Heapify: PASS

            Test 14: Different heap structures
            Insertion result: [100, 95, 90, 85, 80, 50, 30, 20, 10]
            Heapify result:   [100, 95, 90, 85, 80, 50, 30, 20, 10]
            Insertion: PASS
            Heapify: PASS
        */
    }
}
