
package trees.heap;

import java.util.*;
/*
Metric	            Complexity
Time	            O(N log K)
Auxiliary space	    O(K)
Running sum update	O(1)
*/
public class TopKElementsSum {

    static long sumOfTopK(List<Integer> numbers, int k) {
        if( numbers == null || numbers.isEmpty()){
            throw new IllegalArgumentException("either Number is null or Number is empty");
        }
        if(k <= 0 || k > numbers.size()){
            throw new IllegalArgumentException("k should be greater than or equal to 0 and less than or equal to numbers size");
        }
        return getSum(numbers, k);
    }
    /*
        1. Read numbers one at a time from the file.
        2. Insert the first K elements into the Min Heap.
        3. Once heap size reaches K:
           - If the new number is smaller than or equal to the root, skip it.
           - If the new number is greater than the root:
             - Remove the root.
             - Insert the new number.
        4. Continue until the file ends.
        5. Sum all elements remaining in the heap.
    */
    private static long getSum(List<Integer> numbers, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();//default is min heap so not using any comparator, as numbers has natural ordering.
        int index = 0;
        //Used long for the sum, for handling integer boundaries.
        long sum = 0L;//Maintaining the running sum instead of iterating over the heap at the end.
        for(int num: numbers){
            if(index >= k && !minHeap.isEmpty() ){//Maintain heap size at K after initial insertion.
                if(num<=minHeap.peek()) {//Skip numbers smaller than or equal to the heap root.
                    index++;
                    continue;
                }
                int val = minHeap.poll();//Delete the minimum when a larger number arrives.
                sum-=val;
            }
            minHeap.offer(num);
            sum += num;
            index++;

        }
        return sum;
    }

    static void assertEquals(long expected, long actual) {
        if (expected != actual) {
            throw new AssertionError(
                    "Expected: " + expected + ", Actual: " + actual
            );
        }
    }

    static void runTest(String name, Runnable test) {
        try {
            test.run();
            System.out.println("PASS: " + name);
        } catch (Throwable e) {
            System.out.println("FAIL: " + name + " - " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        runTest("Basic top K", () ->
                assertEquals(65L,
                        sumOfTopK(Arrays.asList(10, 5, 20, 8, 15, 30, 2), 3)
                )
        );

        runTest("K equals total elements", () ->
                assertEquals(60L,
                        sumOfTopK(Arrays.asList(10, 20, 30), 3)
                )
        );

        runTest("K equals one", () ->
                assertEquals(100L,
                        sumOfTopK(Arrays.asList(10, 100, 20, 50), 1)
                )
        );

        runTest("K greater than one", () ->
                assertEquals(90L,
                        sumOfTopK(Arrays.asList(10, 20, 30, 40, 50), 2)
                )
        );

        runTest("Duplicate values", () ->
                assertEquals(20L,
                        sumOfTopK(Arrays.asList(5, 5, 5, 5), 4)
                )
        );

        runTest("Negative numbers", () ->
                assertEquals(-7L,
                        sumOfTopK(Arrays.asList(-10, -5, -2, -8), 2)
                )
        );

        runTest("All negative numbers", () ->
                assertEquals(-6L,
                        sumOfTopK(Arrays.asList(-1, -2, -3, -4), 3)
                )
        );

        runTest("Mixed positive and negative", () ->
                assertEquals(45L,
                        sumOfTopK(Arrays.asList(-10, 20, -5, 15, 10), 3)
                )
        );

        runTest("Integer boundaries", () ->
                assertEquals(4294967294L,
                        sumOfTopK(
                                Arrays.asList(Integer.MAX_VALUE, Integer.MAX_VALUE,
                                        Integer.MIN_VALUE), 2
                        )
                )
        );

        runTest("K is zero", () -> {
            try {
                sumOfTopK(Arrays.asList(1, 2, 3), 0);
                throw new AssertionError("Expected IllegalArgumentException");
            } catch (IllegalArgumentException expected) {
                // Expected
            }
        });

        runTest("K is negative", () -> {
            try {
                sumOfTopK(Arrays.asList(1, 2, 3), -1);
                throw new AssertionError("Expected IllegalArgumentException");
            } catch (IllegalArgumentException expected) {
                // Expected
            }
        });

        runTest("K greater than number of elements", () -> {
            try {
                sumOfTopK(Arrays.asList(1, 2, 3), 4);
                throw new AssertionError("Expected IllegalArgumentException");
            } catch (IllegalArgumentException expected) {
                // Expected
            }
        });

        runTest("Empty input", () -> {
            try {
                sumOfTopK(Collections.emptyList(), 1);
                throw new AssertionError("Expected IllegalArgumentException");
            } catch (IllegalArgumentException expected) {
                // Expected
            }
        });
        /*
          console o/p:
            PASS: Basic top K
            PASS: K equals total elements
            PASS: K equals one
            PASS: K greater than one
            PASS: Duplicate values
            PASS: Negative numbers
            PASS: All negative numbers
            PASS: Mixed positive and negative
            PASS: Integer boundaries
            PASS: K is zero
            PASS: K is negative
            PASS: K greater than number of elements
            PASS: Empty input
        */
    }
}
