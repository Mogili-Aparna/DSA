package stack.MonotonicStack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class NGEPractise {
    //O(n2) ,space -O(1) without o/p array else O(n) with o/p array
    public int[] nextGreaterElement(int[] nums) {
        int[] res = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            res[i] = -1;
        }
        for (int i = 0; i < nums.length; i++) {
            for(int j = i+1; j < nums.length; j++) {
                if(nums[j]>nums[i]){
                    res[i] = nums[j];
                    break;
                }
            }
        }
        return res;
    }
    /*This is a Monotonic Stack — decreasing stack.

    As we process from right to left, we maintain potential next-greater candidates.
     Every element is pushed once and popped at most once, which gives us O(n) time.*/
    /*
    * Monotonic Stack — Next Greater Element to the Right
    - Traverse right to left.
    - Pop elements that are smaller than or equal to the current element.
    - Stack top becomes the NGE, if available.
    - Push the current element.
    - O(n) time because each element is pushed and popped at most once.
    * */
    public int[] nextGreaterElementUsingStack(int[] nums) {
        int[] res = new int[nums.length];
        Deque<Integer> stack = new ArrayDeque<>();

        Arrays.fill(res, -1);

        for (int i = nums.length - 1; i >= 0; i--) {

            // 1: Remove elements that cannot be NGE candidates
            while(!stack.isEmpty() && stack.peek() <= nums[i]) {
                stack.pop();
            }

            // 2: If stack is not empty, update res[i]
            if(!stack.isEmpty()){
                res[i] = stack.peek();
            }

            // 3: Push current element
            stack.push(nums[i]);
        }

        return res;
    }
    static void main(String[] args) {
        NGEPractise ngePractise = new NGEPractise();
        int[] res =ngePractise.nextGreaterElement(new int[]{4, 5, 2, 10, 8});
        display(res);
        res =ngePractise.nextGreaterElement(new int[]{12, 5, 2, 1, 0});
        display(res);
        res =ngePractise.nextGreaterElement(new int[]{1,2, 3, 4, 5});
        display(res);
         res =ngePractise.nextGreaterElement(new int[]{});
        display(res);
        /* console o/p:
            5 10 10 -1 -1
            -1 -1 -1 -1 -1
            2 3 4 5 -1

         */
        System.out.println("Using Stack ");
        res =ngePractise.nextGreaterElementUsingStack(new int[]{4, 5, 2, 10, 8});
        display(res);
        res =ngePractise.nextGreaterElementUsingStack(new int[]{12, 5, 2, 1, 0});
        display(res);
        res =ngePractise.nextGreaterElementUsingStack(new int[]{1,2, 3, 4, 5});
        display(res);
        res =ngePractise.nextGreaterElementUsingStack(new int[]{});
        display(res);
        res =ngePractise.nextGreaterElementUsingStack(new int[]{3, 3, 2, 4, 4, 5});
        display(res);
        /*
        * console o/p:
            Using Stack
            5 10 10 -1 -1
            -1 -1 -1 -1 -1
            2 3 4 5 -1

            4 4 4 5 5 -1
        * */

    }
    static void display(int[] res){
        for(int val:res){
            System.out.print(val+" ");
        }
        System.out.println();
    }
}
