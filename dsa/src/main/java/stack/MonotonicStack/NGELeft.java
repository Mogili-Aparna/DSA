package stack.MonotonicStack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
/*
Pattern	            Traversal	    Pop condition
====================================================
Next Greater Right	Right → Left	peek() <= current
Next Smaller Right	Right → Left	peek() >= current
Next Greater Left	Left → Right	peek() <= current
Next Smaller Left	Left → Right	peek() >= current
*/
public class NGELeft {
    /*
    * For every index i, you search from i - 1 towards the beginning. The first greater element you encounter is the nearest greater element on the left.
    - Time: O(n²)
    - Auxiliary space: O(1)
    * */
    public int[] nextGreaterElement(int[] nums) {
        int[] res = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            res[i] = -1;
        }
        for(int i = nums.length-1; i >= 0; i--){
            for(int j = i-1; j >= 0; j--){
                if(nums[i] < nums[j]){
                    res[i] = nums[j];
                    break;
                }
            }
        }
        return res;
    }
    /*
    * The important details:
    - Traverse left to right.
    - Pop while stack.peek() <= nums[i].
    - If the stack isn't empty, its top is the nearest greater element on the left.
    - Push the current element.
    - Time: O(n)
    - Auxiliary space: O(n)
* */
    static void main(String[] args) {
        NGELeft ngeLeft = new NGELeft();
        int[] res =ngeLeft.nextGreaterElement(new int[]{4, 5, 2, 10, 8});
        display(res);
        res =ngeLeft.nextGreaterElement(new int[]{12, 5, 2, 1, 0});
        display(res);
        res =ngeLeft.nextGreaterElement(new int[]{1,2, 3, 4, 5});
        display(res);
        res =ngeLeft.nextGreaterElement(new int[]{});
        display(res);
        System.out.println("Using Stack ");
        res =ngeLeft.nextGreaterElementUsingStack(new int[]{4, 5, 2, 10, 8});
        display(res);
        res =ngeLeft.nextGreaterElementUsingStack(new int[]{12, 5, 2, 1, 0});
        display(res);
        res =ngeLeft.nextGreaterElementUsingStack(new int[]{1,2, 3, 4, 5});
        display(res);
        res =ngeLeft.nextGreaterElementUsingStack(new int[]{});
        display(res);
        res =ngeLeft.nextGreaterElementUsingStack(new int[]{3, 3, 2, 4, 4, 5});
        display(res);
        /*
        * console o/p:
            -1 -1 5 -1 10
            -1 12 5 2 1
            -1 -1 -1 -1 -1

            Using Stack
            -1 -1 5 -1 10
            -1 12 5 2 1
            -1 -1 -1 -1 -1

            -1 -1 3 -1 -1 -1
        * */

    }

    private int[] nextGreaterElementUsingStack(int[] nums) {
        int[] res = new int[nums.length];
        Arrays.fill(res, -1);
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i = 0; i < nums.length; i++){
            while(!stack.isEmpty() && stack.peek() <= nums[i]){
                stack.pop();
            }
            if(!stack.isEmpty()){
                res[i] = stack.peek();
            }
            stack.push(nums[i]);
        }
        return res;
    }

    static void display(int[] res){
        for(int val:res){
            System.out.print(val+" ");
        }
        System.out.println();
    }
}
