
package Queue.Deque;

import LinkedLists.ListNodeDll;

import java.util.Arrays;

public class SlidingWindowMaximum {
    /*
        Time - O(n*k)
        space -O(1)
    */
    public int[] maxSlidingWindow(int[] nums, int k) {
        if(nums == null || nums.length == 0) return new int[0];
        if(k == 1) return nums;
        if(k == 0 || k>nums.length){
            throw new IllegalArgumentException("invalid k");
        }
        int[] maxNums = new int[nums.length - k + 1];
        int index = 0;
        for(int i=0,j=k;i<=nums.length-k;i++,j++){
            maxNums[index++]=findMax(nums,i,j);
        }
        return maxNums;
    }
    /*
    * deque maintains:
        - Indices in an order that allows expired elements to be removed.
        - Values in decreasing order from rear to front.
        - The maximum at the rear.
        - Each index is inserted and removed at most once.
      time complexity is O(n) rather than O(n × k).
      O(k) auxiliary space.
      *
     * */
    public int[] maxSlidingWindow2(int[] nums, int k) {
        if(nums == null || nums.length == 0) return new int[0];
        if(k == 1) return nums;
        if(k == 0 || k>nums.length){
            throw new IllegalArgumentException("invalid k");
        }
        int[] maxNums = new int[nums.length - k + 1];
        int index = 0;
        MyDequeUsingDLL deque = new MyDequeUsingDLL();
        for(int i=0;i<nums.length;i++){
            while(!deque.isEmpty() && nums[deque.getRear()]<=nums[i]){
                deque.deleteRear();
            }
            deque.insertFront(i);
            if(!deque.isEmpty() && i>=k-1){
                maxNums[index++]=nums[deque.getRear()];
                if(deque.getRear() == i-(k-1)){
                    deque.deleteRear();
                }
            }
        }
        return maxNums;
    }
    private int findMax(int[] nums, int i, int j) {
        int max = Integer.MIN_VALUE;
        for(int k=i;k<j;k++){
            max=Math.max(max,nums[k]);
        }
        return max;
    }

    static void main(String[] args) {

        SlidingWindowMaximum solution = new SlidingWindowMaximum();

        int[] nums1 = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println(Arrays.toString(
                solution.maxSlidingWindow2(nums1, 3)
        ));

        int[] nums2 = {1};
        System.out.println(Arrays.toString(
                solution.maxSlidingWindow2(nums2, 1)
        ));

        int[] nums3 = {4, 4, 4, 4};
        System.out.println(Arrays.toString(
                solution.maxSlidingWindow2(nums3, 2)
        ));

        int[] nums4 = {-7, -8, -6, -5, -9};
        System.out.println(Arrays.toString(
                solution.maxSlidingWindow2(nums4, 2)
        ));

        int[] nums5 = {9, 8, 7, 6, 5};
        System.out.println(Arrays.toString(
                solution.maxSlidingWindow2(nums5, 3)
        ));

        int[] nums6 = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(
                solution.maxSlidingWindow2(nums6, 5)
        ));

        int[] nums7 = {5, 5, 1, 5, 5};
        System.out.println(Arrays.toString(
                solution.maxSlidingWindow2(nums7, 3)
        ));
        /*console o/p:
            [3, 3, 5, 5, 6, 7]
            [1]
            [4, 4, 4]
            [-7, -6, -5, -5]
            [9, 8, 7]
            [5]
            [5, 5, 5]
        */
    }
}
