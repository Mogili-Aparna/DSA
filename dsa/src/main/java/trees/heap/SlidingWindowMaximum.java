
package trees.heap;

import java.util.*;

public class SlidingWindowMaximum {
    record HeapNode(int val,int index){}
    /*
        - Time: O(N × K)
        - Auxiliary space: O(1), excluding result.
    */
    static int[] bruteForce(int[] nums, int k) {
        if(nums == null || nums.length == 0){
            throw new IllegalArgumentException("nums should not be null or empty");
        }
        if(k<=0 || k>nums.length){
            throw new IllegalArgumentException("k should be greater than 0");
        }
        int[] result = new int[nums.length-k+1];
        //Window :[left = 0, right = k - 1].
        for(int j=0;j<=nums.length-k;j++){
            int max=Integer.MIN_VALUE;
            //- Find maximum in the current window.
            for(int i = j; i<j+k; i++){
                max=Math.max(max,nums[i]);
            }
            //- Store it in the result.
            result[j]=max;
        }
        System.out.println("BruteForce result:"+Arrays.toString(result));
        return result;
    }
    /*
        - Time: O(N log N)
        - Auxiliary space: O(N) worst case.
    */
    static int[] maxHeap(int[] nums, int k) {
        if(nums == null || nums.length == 0){
            throw new IllegalArgumentException("nums should not be null or empty");
        }
        if(k<=0 || k>nums.length){
            throw new IllegalArgumentException("k should be greater than 0");
        }
        PriorityQueue<HeapNode> maxHeap = new PriorityQueue<>((a,b)->Integer.compare(b.val,a.val));
        int[] result = new int[nums.length-k+1];
        int index = 0;
        int j=0;
        while(j<nums.length){
            //1. Insert the incoming element with its index.
            maxHeap.add(new HeapNode(nums[j],j));
            j++;
            if(j>=k){
                //2. Remove expired elements when they reach the heap root.
                while(!maxHeap.isEmpty() && maxHeap.peek().index<j-k){
                    maxHeap.poll();
                }
                //3. Heap root gives the maximum.Store it in the result
                if(!maxHeap.isEmpty()){
                    result[index]=maxHeap.peek().val;
                    index++;
                }
            }
        }
        System.out.println("Max Heap result:"+Arrays.toString(result));
        return result;
    }
    /*
        - Time: O(N)
        - Auxiliary space: O(K)
    */
    static int[] monotonicDeque(int[] nums, int k) {
        if(nums == null || nums.length == 0){
            throw new IllegalArgumentException("nums should not be null or empty");
        }
        if(k<=0 || k>nums.length){
            throw new IllegalArgumentException("k should be greater than 0");
        }
        Deque<Integer> deque = new ArrayDeque<>();
        int[]  result = new int[nums.length-k+1];
        int index = 0;
        for(int j=0;j<nums.length;j++){
            //1. Removing indices from the front if they are outside the current window.
            while(!deque.isEmpty() && deque.peekFirst()<=j-k){
                deque.pollFirst();
            }
            //2. Removing indices from the back while their values are smaller than or equal to the incoming value.
            while(!deque.isEmpty() && nums[deque.peekLast()]<=nums[j]){
                deque.pollLast();
            }
            //3. Adding the incoming index at the back.
            deque.addLast(j);
            //4. Once the first complete window is formed, the front starts holding the maximum for every sliding window
            if(j>=k-1 && !deque.isEmpty()){
                result[index]=nums[deque.peekFirst()];
                index++;
            }
        }
        System.out.println("Monotonic deque result:"+Arrays.toString(result));
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Starting Test 1");
        // Test 1: Standard example
        int[] a = {1, 3, -1, -3, 5, 3, 6, 7};
        int[] expected1 = {3, 3, 5, 5, 6, 7};

        assert Arrays.equals(bruteForce(a, 3), expected1);
        assert Arrays.equals(maxHeap(a, 3), expected1);
        assert Arrays.equals(monotonicDeque(a, 3), expected1);
        System.out.println("Completed Test 1");
        // Test 2: Decreasing array
        int[] b = {9, 7, 5, 3, 1};
        int[] expected2 = {9, 7, 5};

        assert Arrays.equals(bruteForce(b, 3), expected2);
        assert Arrays.equals(maxHeap(b, 3), expected2);
        assert Arrays.equals(monotonicDeque(b, 3), expected2);

        // Test 3: Increasing array
        int[] c = {1, 2, 3, 4, 5};
        int[] expected3 = {3, 4, 5};

        assert Arrays.equals(bruteForce(c, 3), expected3);
        assert Arrays.equals(maxHeap(c, 3), expected3);
        assert Arrays.equals(monotonicDeque(c, 3), expected3);

        // Test 4: Duplicate values
        int[] d = {4, 4, 4, 4, 4};
        int[] expected4 = {4, 4, 4};

        assert Arrays.equals(bruteForce(d, 3), expected4);
        assert Arrays.equals(maxHeap(d, 3), expected4);
        assert Arrays.equals(monotonicDeque(d, 3), expected4);

        // Test 5: All negative numbers
        int[] e = {-5, -2, -8, -1, -3};
        int[] expected5 = {-2, -1, -1};

        assert Arrays.equals(bruteForce(e, 3), expected5);
        assert Arrays.equals(maxHeap(e, 3), expected5);
        assert Arrays.equals(monotonicDeque(e, 3), expected5);

        // Test 6: Window size one
        int[] f = {4, 9, 2, 7};
        int[] expected6 = {4, 9, 2, 7};

        assert Arrays.equals(bruteForce(f, 1), expected6);
        assert Arrays.equals(maxHeap(f, 1), expected6);
        assert Arrays.equals(monotonicDeque(f, 1), expected6);

        // Test 7: Window equals array length
        int[] g = {2, 8, 1, 5};
        int[] expected7 = {8};

        assert Arrays.equals(bruteForce(g, 4), expected7);
        assert Arrays.equals(maxHeap(g, 4), expected7);
        assert Arrays.equals(monotonicDeque(g, 4), expected7);

        // Test 8: Invalid window size
        try {
            monotonicDeque(a, 0);
            assert false : "Expected IllegalArgumentException";
        } catch (IllegalArgumentException expected) {
            // Expected
        }

        try {
            maxHeap(a, 9);
            assert false : "Expected IllegalArgumentException";
        } catch (IllegalArgumentException expected) {
            // Expected
        }

        System.out.println("All tests passed!");
    }
}
