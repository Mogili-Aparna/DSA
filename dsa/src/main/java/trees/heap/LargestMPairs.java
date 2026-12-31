
package trees.heap;

import java.util.*;

public class LargestMPairs {
    record HeapNode(int a,int b,long sum){}
    record VisitedPair(int a,int b){}
    /*
        T-N1LogN1+N2LogN2+MLogM
        S-O(N1 + N2)+O(M)
        1. Sort both arrays in descending order.
        2. Insert (0,0) into the Max Heap.
        3. Add (0,0) to the visited HashSet.
        4. Repeat until you have extracted M pairs:
           - Poll the maximum-sum pair.
           - Add it to the result.
           - Generate its right neighbour (i, j+1), if valid and not visited.
           - Generate its bottom neighbour (i+1, j), if valid and not visited.
           - Insert valid new pairs into the heap and mark them visited.
    */
    static List<int[]> largestMPairs(int[] a, int[] b, int m) {
        if(a == null || b == null ) throw new IllegalArgumentException(" either a or b is null");
        long totalPairs = (long) a.length * b.length;
        if(m <= 0 || m > totalPairs){
            throw new IllegalArgumentException("either m is less than or equal to zero or its's value exceeds the possible no. of pairs");
        }
        if(a.length == 0 || b.length == 0) return new ArrayList<>();
        //sort i/p arrays
        int[] a_sorted = sort(a);//T-O(N1LogN1),S-O(N1)
        int[] b_sorted = sort(b);//T-O(N2LogN2),S-O(N2)
        System.out.println("a sorted: " + Arrays.toString(a_sorted));
        System.out.println("b sorted: " + Arrays.toString(b_sorted));
        System.out.println("M : "+m);
        ArrayList<int[]> res = new ArrayList<>();
        largestMPairs(a_sorted, b_sorted, m, res);
        System.out.println("Largest MPairs: " );
        res.forEach(arr-> System.out.println(Arrays.toString(arr)));
        return res;
    }
    //Time -O(MLogM)
    /*
        Data structure	Space
        Max Heap	    O(M)
        HashSet	        O(M)
        Result	        O(M)


    */
    private static void largestMPairs(int[] a, int[] b, int m, ArrayList<int[]> res) {
        PriorityQueue<HeapNode> maxHeap = new PriorityQueue<>((n1,n2)->Long.compare(n2.sum,n1.sum));
        int index = 0;
        int i =0;
        int j =0;
        HashSet<VisitedPair> visited = new HashSet<>();
        maxHeap.offer(new HeapNode(i,j,((long)a[i]+ b[j])));//Start from (0,0)
        visited.add(new VisitedPair(i,j));//space -O(M) bounded
        while(index < m){//M-Stop after extracting M pairs.
            //System.out.println("Visited: "+visited);
            HeapNode hn =maxHeap.poll();//O(logM)
            if(hn == null) break;
            res.add(new int[]{a[hn.a],b[hn.b]});
            i= hn.a+1;
            j= hn.b+1;
            //Explore right and bottom neighbours.
            if(i<a.length && visited.add(new VisitedPair(i,hn.b))) {//Check array boundaries.,Use the visited set before insertion.
                maxHeap.offer(new HeapNode(i,hn.b, (long)a[i]+ b[hn.b]));//O(logM)
            }
            if(j< b.length &&visited.add(new VisitedPair(hn.a,j))) {//Check array boundaries.,Use the visited set before insertion.
                maxHeap.offer(new HeapNode(hn.a,j, (long)a[hn.a]+ b[j]));//O(logM)
            }
            /*
                     20   10
                2    22   12   [00 01]
                1    21   11   [10 11]
             */
            index++;
        }
    }

    private static int[] sort(int[] a) {
        PriorityQueue<Integer> maxHeap_integer = new PriorityQueue<>((num1,num2)->Integer.compare(num2,num1));
        for(int num : a){
            maxHeap_integer.offer(num);
        }
        int[] a_sorted = new int[a.length];
        int a_i=0;
        while(!maxHeap_integer.isEmpty()){
            a_sorted[a_i]=maxHeap_integer.poll();
            a_i+=1;
        }
        return a_sorted;
    }

    // Compares pairs without requiring a particular order.
    static void assertPairs(int[][] expected, List<int[]> actual) {
        if (actual == null || expected.length != actual.size()) {
            throw new AssertionError("Pair count mismatch");
        }

        Map<String, Integer> expectedCount = new HashMap<>();
        Map<String, Integer> actualCount = new HashMap<>();

        for (int[] pair : expected) {
            String key = pair[0] + "," + pair[1];
            expectedCount.merge(key, 1, Integer::sum);
        }

        for (int[] pair : actual) {
            String key = pair[0] + "," + pair[1];
            actualCount.merge(key, 1, Integer::sum);
        }

        if (!expectedCount.equals(actualCount)) {
            throw new AssertionError(
                    "Expected: " + expectedCount +
                            ", Actual: " + actualCount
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

        runTest("Basic example", () ->
                assertPairs(
                        new int[][]{{4, 5}, {4, 3}, {2, 5}},
                        largestMPairs(
                                new int[]{1, 4, 2},
                                new int[]{3, 5, 1}, 3
                        )
                )
        );

        runTest("M equals one", () ->
                assertPairs(
                        new int[][]{{8, 6}},
                        largestMPairs(
                                new int[]{2, 8},
                                new int[]{3, 6}, 1
                        )
                )
        );

        runTest("M equals total possible pairs", () ->
                assertPairs(
                        new int[][]{
                                {2, 20}, {1, 20},
                                {2, 10}, {1, 10}
                        },
                        largestMPairs(
                                new int[]{1, 2},
                                new int[]{10, 20}, 4
                        )
                )
        );

        runTest("Negative numbers", () ->
                assertPairs(
                        new int[][]{{-2, -1}, {-2, -3}},
                        largestMPairs(
                                new int[]{-10, -5, -2, -8},
                                new int[]{-1, -3}, 2
                        )
                )
        );

        runTest("Mixed positive and negative", () ->
                assertPairs(
                        new int[][]{{4, 5}, {-2, 5}, {4, -3}},
                        largestMPairs(
                                new int[]{-2, 4},
                                new int[]{-3, 5}, 3
                        )
                )
        );

        runTest("Duplicate values", () ->
                assertPairs(
                        new int[][]{{5, 2}, {5, 2}, {5, 2}},
                        largestMPairs(
                                new int[]{5, 5},
                                new int[]{2, 2}, 3
                        )
                )
        );

        runTest("Different array lengths", () ->
                assertPairs(
                        new int[][]{{9, 8}, {9, 2}, {3, 8}},
                        largestMPairs(
                                new int[]{1, 9, 3},
                                new int[]{2, 8}, 3
                        )
                )
        );

        runTest("Single element in each array", () ->
                assertPairs(
                        new int[][]{{10, 20}},
                        largestMPairs(
                                new int[]{10},
                                new int[]{20}, 1
                        )
                )
        );

        runTest("Integer boundaries", () ->
                assertPairs(
                        new int[][]{{Integer.MAX_VALUE, Integer.MAX_VALUE}},
                        largestMPairs(
                                new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE},
                                new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, 1
                        )
                )
        );

        runTest("Unsorted input arrays", () ->
                assertPairs(
                        new int[][]{{9, 8}, {9, 2}, {3, 8}},
                        largestMPairs(
                                new int[]{1, 9, 3},
                                new int[]{2, 8}, 3
                        )
                )
        );

        runTest("M is zero", () -> {
            try {
                largestMPairs(new int[]{1, 2}, new int[]{3, 4}, 0);
                throw new AssertionError("Expected IllegalArgumentException");
            } catch (IllegalArgumentException expected) {
                // Expected
            }
        });

        runTest("M is negative", () -> {
            try {
                largestMPairs(new int[]{1, 2}, new int[]{3, 4}, -1);
                throw new AssertionError("Expected IllegalArgumentException");
            } catch (IllegalArgumentException expected) {
                // Expected
            }
        });

        runTest("M exceeds total possible pairs", () -> {
            try {
                largestMPairs(new int[]{1, 2}, new int[]{3, 4}, 5);
                throw new AssertionError("Expected IllegalArgumentException");
            } catch (IllegalArgumentException expected) {
                // Expected
            }
        });

        runTest("First array is empty", () -> {
            try {
                largestMPairs(new int[]{}, new int[]{1, 2}, 1);
                throw new AssertionError("Expected IllegalArgumentException");
            } catch (IllegalArgumentException expected) {
                // Expected
            }
        });

        runTest("Second array is empty", () -> {
            try {
                largestMPairs(new int[]{1, 2}, new int[]{}, 1);
                throw new AssertionError("Expected IllegalArgumentException");
            } catch (IllegalArgumentException expected) {
                // Expected
            }
        });

        runTest("Null first array", () -> {
            try {
                largestMPairs(null, new int[]{1, 2}, 1);
                throw new AssertionError("Expected IllegalArgumentException");
            } catch (IllegalArgumentException expected) {
                // Expected
            }
        });

        runTest("Null second array", () -> {
            try {
                largestMPairs(new int[]{1, 2}, null, 1);
                throw new AssertionError("Expected IllegalArgumentException");
            } catch (IllegalArgumentException expected) {
                // Expected
            }
        });
        runTest("Integer overflow with M = 2", () ->
                assertPairs(
                        new int[][]{
                                {Integer.MAX_VALUE, Integer.MAX_VALUE},
                                {Integer.MIN_VALUE, Integer.MAX_VALUE}
                        },
                        largestMPairs(
                                new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE},
                                new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, 2
                        )
                )
        );
        /*
            console o/p:
                a sorted: [4, 2, 1]
                b sorted: [5, 3, 1]
                M : 3
                Largest MPairs:
                [4, 5]
                [2, 5]
                [4, 3]
                PASS: Basic example
                a sorted: [8, 2]
                b sorted: [6, 3]
                M : 1
                Largest MPairs:
                [8, 6]
                PASS: M equals one
                a sorted: [2, 1]
                b sorted: [20, 10]
                M : 4
                Largest MPairs:
                [2, 20]
                [1, 20]
                [2, 10]
                [1, 10]
                PASS: M equals total possible pairs
                a sorted: [-2, -5, -8, -10]
                b sorted: [-1, -3]
                M : 2
                Largest MPairs:
                [-2, -1]
                [-2, -3]
                PASS: Negative numbers
                a sorted: [4, -2]
                b sorted: [5, -3]
                M : 3
                Largest MPairs:
                [4, 5]
                [-2, 5]
                [4, -3]
                PASS: Mixed positive and negative
                a sorted: [5, 5]
                b sorted: [2, 2]
                M : 3
                Largest MPairs:
                [5, 2]
                [5, 2]
                [5, 2]
                PASS: Duplicate values
                a sorted: [9, 3, 1]
                b sorted: [8, 2]
                M : 3
                Largest MPairs:
                [9, 8]
                [3, 8]
                [9, 2]
                PASS: Different array lengths
                a sorted: [10]
                b sorted: [20]
                M : 1
                Largest MPairs:
                [10, 20]
                PASS: Single element in each array
                a sorted: [2147483647, -2147483648]
                b sorted: [2147483647, -2147483648]
                M : 1
                Largest MPairs:
                [2147483647, 2147483647]
                PASS: Integer boundaries
                a sorted: [9, 3, 1]
                b sorted: [8, 2]
                M : 3
                Largest MPairs:
                [9, 8]
                [3, 8]
                [9, 2]
                PASS: Unsorted input arrays
                PASS: M is zero
                PASS: M is negative
                PASS: M exceeds total possible pairs
                PASS: First array is empty
                PASS: Second array is empty
                PASS: Null first array
                PASS: Null second array
                a sorted: [2147483647, -2147483648]
                b sorted: [2147483647, -2147483648]
                M : 2
                Largest MPairs:
                [2147483647, 2147483647]
                [-2147483648, 2147483647]
                PASS: Integer overflow with M = 2
        */
    }
}
