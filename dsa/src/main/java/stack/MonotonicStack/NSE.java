package stack.MonotonicStack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
/*
Problem	                Pop condition   	Stack top gives
============================================================
Next Greater Element	peek() <= current	Greater element
Next Smaller Element	peek() >= current	Smaller element
*/
public class NSE {
    //Complexity: O(n²) time, O(1) auxiliary space.
    /*
    - Starts searching from i + 1.
    - Uses nums[i] > nums[j] for strictly smaller.
    - Breaks on the first smaller element.
    - Defaults to -1.
    */
    public int[] nextSmallerElement(int[] nums) {
        int[] res = new int[nums.length];
        Arrays.fill(res, -1);
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] > nums[j]) {
                    res[i] = nums[j];
                    break;
                }
            }
        }
        return res;
    }
    //Complexity: O(n) time, O(n) auxiliary space.
    /*
    - Traverse right to left.
    - Pop while stack.peek() >= nums[i].
    - If the stack isn't empty, its top is the next smaller element.
    - Push the current element.
     */
    public int[] nextSmallerElementUsingStack(int[] nums) {
        int[] res = new int[nums.length];
        Arrays.fill(res, -1);
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = nums.length-1; i >=0; i--) {
            //1.pop elements in stack which are greater than current element
            while (!stack.isEmpty() && stack.peek() >= nums[i]) {
                stack.pop();
            }
            //2. if stack is not empty update result
            if (!stack.isEmpty()) {
                res[i] = stack.peek();
            }
            //3. push current element on to the stack
            stack.push(nums[i]);
        }
        return res;
    }
    static void main(String[] args) {
        NSE nse = new NSE();
        int[] res =nse.nextSmallerElement(new int[]{4, 5, 2, 10, 8});
        display(res);
        res =nse.nextSmallerElement(new int[]{12, 5, 2, 1, 0});
        display(res);
        res =nse.nextSmallerElement(new int[]{1,2, 3, 4, 5});
        display(res);
        res =nse.nextSmallerElement(new int[]{});
        display(res);
        res =nse.nextSmallerElement(new int[]{3, 3, 2, 4, 4, 5});
        display(res);
        res =nse.nextSmallerElement(new int[]{3, 3, 3, 3, 3, 3});
        display(res);

        System.out.println("Using stack : ");
        res =nse.nextSmallerElementUsingStack(new int[]{4, 5, 2, 10, 8});
        display(res);
        res =nse.nextSmallerElementUsingStack(new int[]{12, 5, 2, 1, 0});
        display(res);
        res =nse.nextSmallerElementUsingStack(new int[]{1,2, 3, 4, 5});
        display(res);
        res =nse.nextSmallerElementUsingStack(new int[]{});
        display(res);
        res =nse.nextSmallerElementUsingStack(new int[]{3, 3, 2, 4, 4, 5});
        display(res);
        res =nse.nextSmallerElementUsingStack(new int[]{3, 3, 3, 3, 3, 3});
        display(res);
        /*
        * console o/p:
            2 2 -1 8 -1
            5 2 1 0 -1
            -1 -1 -1 -1 -1

            2 2 -1 -1 -1 -1
            -1 -1 -1 -1 -1 -1
            Using stack :
            2 2 -1 8 -1
            5 2 1 0 -1
            -1 -1 -1 -1 -1

            2 2 -1 -1 -1 -1
            -1 -1 -1 -1 -1 -1

        * */
    }
    static void display(int[] res){
        for(int val:res){
            System.out.print(val+" ");
        }
        System.out.println();
    }
}
