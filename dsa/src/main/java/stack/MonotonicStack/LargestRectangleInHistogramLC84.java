package stack.MonotonicStack;


import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class LargestRectangleInHistogramLC84 {
    /*
*brute-force solution considers every possible contiguous range
* The height of a rectangle spanning multiple bars is limited by the shortest bar in that range.
* Area = minimum height * number of bars
* don't need to compare only adjacent pairs. A rectangle can span 3, 4, or more bars.
* It's a contiguous subarray.The bars must be next to each other without skipping any bar.
*

- Fix the starting index i.
- Expand the range using j.
- Maintain the minimum height instead of recalculating it.
- Increment width.
- Calculate area and update maximum.
Time	O(n²)
Auxiliary space	O(1)
* */
    public int largestRectangleArea(int[] heights) {
        if(heights==null || heights.length==0)return 0;
        int maxArea = 0;//histogram heights are non negative, so initialize to non-negative number
        for(int i=0;i<heights.length;i++){
            int minHeight = Integer.MAX_VALUE;
            int width =0;
            for(int j=i;j<heights.length;j++){
                minHeight = Math.min(minHeight,heights[j]);
                width++;
                int area = minHeight * width;
                maxArea = Math.max(maxArea,area);
            }
        }
        return maxArea;
    }
    public int largestRectangleAreaUsingStacks(int[] heights) {
        if(heights==null || heights.length==0)return 0;
        int[] smallestRightIndices =nextSmallestNumberRight(heights);
        int[] smallestLeftIndices = nextSmallestNumberLeft(heights);
        int maxArea = 0;
        for(int i=0;i<heights.length;i++){
            int width = smallestRightIndices[i] - smallestLeftIndices[i]-1;
            maxArea = Math.max(maxArea,width*heights[i]);
        }
        return maxArea;
    }
    public int[] nextSmallestNumberLeft(int[] heights) {
        if(heights==null || heights.length==0)return new int[0];
        Deque<Integer> stack = new ArrayDeque<>();
        int[] res = new int[heights.length];
        Arrays.fill(res,-1);
        for(int i=0;i<heights.length;i++){
            while(!stack.isEmpty() && heights[stack.peek()]>=heights[i]){
                stack.pop();
            }
            if(!stack.isEmpty()){
                res[i] = stack.peek();
            }
            stack.push(i);
        }
        return res;
    }
    public int[] nextSmallestNumberRight(int[] heights) {
        if(heights==null || heights.length==0)return new int[0];
        Deque<Integer> stack = new ArrayDeque<>();
        int[] res = new int[heights.length];
        Arrays.fill(res,heights.length);
        for(int i=heights.length-1;i>=0;i--){
            while(!stack.isEmpty() && heights[stack.peek()]>=heights[i]){
                stack.pop();
            }
            if(!stack.isEmpty()){
                res[i] = stack.peek();
            }
            stack.push(i);
        }
        return res;
    }
    static void main(String[] args) {
        LargestRectangleInHistogramLC84 histogram =
                new LargestRectangleInHistogramLC84();

        int[] arr;

        arr = new int[]{2, 1, 5, 6, 2, 3};
        System.out.println(histogram.largestRectangleArea(arr)); // 10

        arr = new int[]{2, 4};
        System.out.println(histogram.largestRectangleArea(arr)); // 4

        arr = new int[]{1, 1, 1, 1};
        System.out.println(histogram.largestRectangleArea(arr)); // 4

        arr = new int[]{5, 4, 3, 2, 1};
        System.out.println(histogram.largestRectangleArea(arr)); // 9

        arr = new int[]{6};
        System.out.println(histogram.largestRectangleArea(arr)); // 6

        arr = new int[]{};
        System.out.println(histogram.largestRectangleArea(arr)); // 0

        System.out.println(histogram.largestRectangleArea(null)); // 0

        System.out.println("Using monotonic stack:");

        arr = new int[]{2, 1, 5, 6, 2, 3};
        System.out.println(histogram.largestRectangleAreaUsingStacks(arr)); // 10

        arr = new int[]{2, 4};
        System.out.println(histogram.largestRectangleAreaUsingStacks(arr)); // 4

        arr = new int[]{1, 1, 1, 1};
        System.out.println(histogram.largestRectangleAreaUsingStacks(arr)); // 4

        arr = new int[]{5, 4, 3, 2, 1};
        System.out.println(histogram.largestRectangleAreaUsingStacks(arr)); // 9

        arr = new int[]{6};
        System.out.println(histogram.largestRectangleAreaUsingStacks(arr)); // 6

        arr = new int[]{};
        System.out.println(histogram.largestRectangleAreaUsingStacks(arr)); // 0

        System.out.println(histogram.largestRectangleAreaUsingStacks(null)); // 0

        arr = new int[]{9,0};
        System.out.println(histogram.largestRectangleAreaUsingStacks(arr));//9

        arr = new int[]{2,3};
        System.out.println(histogram.largestRectangleAreaUsingStacks(arr));//4

        arr = new int[]{2,2,2};
        System.out.println(histogram.largestRectangleAreaUsingStacks(arr));//6

        /*
        * console o/p:
            10
            4
            4
            9
            6
            0
            0
            Using monotonic stack:
            10
            4
            4
            9
            6
            0
            0
            9
            4
            6
*/
    }
}
