package trees.heap;
/*
Time complexity	O(N)
Auxiliary space	O(1)
*/
public class MaximumSumSlidingWindow {

    static long slidingWindow(int[] nums, int k) {
        if(nums == null || nums.length == 0){
            throw new IllegalArgumentException("nums should not be null or empty");
        }
        if(k<=0 || k>nums.length){
            throw new IllegalArgumentException("k should be greater than 0");
        }

        int j=0;
        int i=0;
        long sum =0,maxSum=Long.MIN_VALUE;
        while(j<nums.length){
            sum+=nums[j];
            j++;
            if(j>=k){
                if(maxSum<sum){
                    maxSum=sum;
                }
                sum-=nums[i];
                i++;
            }
        }
        return maxSum;
    }

    public static void main(String[] args) {

        // Test 1: Basic example
        int[] a = {2, 1, 5, 1, 3, 2};
        assert slidingWindow(a, 3) == 9;

        // Test 2: All negative numbers
        int[] b = {-5, -2, -8, -1};
        assert slidingWindow(b, 2) == -7;

        // Test 3: Window equals array length
        int[] c = {1, 2, 3, 4};
        assert slidingWindow(c, 4) == 10;

        // Test 4: Window size one
        int[] d = {4, 9, 2, 7};
        assert slidingWindow(d, 1) == 9;

        // Test 5: Mixed positive and negative
        int[] e = {-2, 5, -1, 3, -4};
        assert slidingWindow(e, 2) == 4;

        // Test 6: Repeated values
        int[] f = {3, 3, 3, 3, 3};
        assert slidingWindow(f, 2) == 6;

        // Test 7: Large values
        int[] g = {Integer.MAX_VALUE, Integer.MAX_VALUE, 1};
        assert slidingWindow(g, 2) == 4294967294L;

        // Test 8: Invalid window size
        try {
            slidingWindow(a, 0);
            assert false : "Expected IllegalArgumentException";
        } catch (IllegalArgumentException expected) {
            // Expected
        }
        // Test 9: Invalid window size
        try {
            slidingWindow(new int[]{1, 2, 3}, 4);
            assert false : "Expected IllegalArgumentException";
        } catch (IllegalArgumentException expected) {
            // Expected
        }
        //Test 10: sum < Integer.MIN_VALUE
        int[] h = {Integer.MIN_VALUE, Integer.MIN_VALUE};
        assert slidingWindow(h, 2) == -4294967296L;


        System.out.println("All tests passed!");
    }
}
