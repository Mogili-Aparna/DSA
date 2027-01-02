package trees.heap;

import java.util.*;
/*
Operation	                        Complexity
Constructor with N initial values	O(N log K)
add()	                            O(log K)
Heap space	                        O(K)
*/
class KthLargestInStream {

    static class KthLargest {

        // Your fields here
        PriorityQueue<Integer> minHeap;
        int k;
        /*
            - Validates k.
            - Initialises the Min Heap.
            - Handles nums == null.
            - Uses add() to populate the heap while maintaining its size.
        */
        KthLargest(int k, int[] nums) {
            if(k<=0){
                throw new IllegalArgumentException("k should be greater than 0");
            }
            minHeap = new PriorityQueue<>();
            this.k=k;
            if(nums == null){
                return;
            }
            for (int num : nums) {
                add(num);
            }
        }
        /*
        - If the heap has fewer than k elements, inserts the value.
        - If full and the incoming value is greater than or equal to the root, replaces the root.
        - Otherwise, ignores the incoming value.
        - Returns the root.
        */
        int add(int val) {
            if(!minHeap.isEmpty() && minHeap.size()>=k && minHeap.peek() <= val){
                minHeap.poll();
            }
            if(minHeap.size()<k || (!minHeap.isEmpty() && val > minHeap.peek())){
                minHeap.offer(val);
            }
            return minHeap.peek();
        }
    }

    static void main() {

        // Test 1: Standard example
        KthLargest kth1 = new KthLargest(
                3, new int[]{4, 5, 8, 2}
        );

        runTest("Standard - add 3", 4, () -> kth1.add(3));
        runTest("Standard - add 5", 5, () -> kth1.add(5));
        runTest("Standard - add 10", 5, () -> kth1.add(10));
        runTest("Standard - add 9", 8, () -> kth1.add(9));
        runTest("Standard - add 4", 8, () -> kth1.add(4));

        // Test 2: k = 1
        KthLargest kth2 = new KthLargest(
                1, new int[]{-5, -2, -10}
        );
        runTest("K=1", -2, () -> kth2.add(-3));
        runTest("K=1 new maximum", 0, () -> kth2.add(0));

        // Test 3: Duplicate values
        KthLargest kth3 = new KthLargest(
                2, new int[]{5, 5, 5}
        );
        runTest("Duplicates", 5, () -> kth3.add(5));
        runTest("Duplicates - smaller", 5, () -> kth3.add(2));

        // Test 4: Negative values
        KthLargest kth4 = new KthLargest(
                3, new int[]{-10, -5, -8}
        );
        runTest("Negative values", -8, () -> kth4.add(-7));
        runTest("Negative values - new largest", -7, () -> kth4.add(-1));

        // Test 5: Initial elements fewer than k
        KthLargest kth5 = new KthLargest(
                3, new int[]{4, 5}
        );
        runTest("Fewer than k initially", 3, () -> kth5.add(3));
        runTest("Fills heap", 4, () -> kth5.add(10));

        // Test 6: Incoming value smaller than heap root
        KthLargest kth6 = new KthLargest(
                3, new int[]{10, 20, 30}
        );
        runTest("Smaller incoming value", 10, () -> kth6.add(1));

        // Test 7: Incoming value equal to heap root
        KthLargest kth7 = new KthLargest(
                3, new int[]{10, 20, 30}
        );
        runTest("Equal to root", 10, () -> kth7.add(10));

        // Test 8: Large integer values
        KthLargest kth8 = new KthLargest(
                2, new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}
        );
        runTest("Large values", Integer.MIN_VALUE,
                () -> kth8.add(Integer.MIN_VALUE));

    }

    static void runTest(String name, int expected,
                        java.util.function.IntSupplier actualSupplier) {

        try {
            int actual = actualSupplier.getAsInt();
            if (actual != expected) {
                System.out.println("FAIL: " + name
                        + " | Expected: " + expected
                        + " | Actual: " + actual);
            } else {
                System.out.println("PASS: " + name);
            }
        } catch (Exception e) {
            System.out.println("FAIL: " + name
                    + " | Exception: " + e);
        }
    }
}