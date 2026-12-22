package stack.MonotonicStack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class NGECircular {
    //Time - O(n2), Auxiliary space -O(1)
    public int[] nextGreaterElement(int[] nums) {
        if(nums == null || nums.length == 0) return new int[0];
        int[] res = new int[nums.length];
        Arrays.fill(res, -1);
        //System.out.println(nums.length);
        for(int i = 0; i < nums.length; i++){
            int j = i + 1;
            while(j!=i){
                if(j>=nums.length){
                   j=0;
                   continue;
                }
                if(nums[i]<nums[j]){
                    res[i] = nums[j];
                    break;
                }
                j++;
            }
        }
        return res;
    }
    public int[] nextGreaterElementUsingStack(int[] nums) {
        if(nums == null || nums.length == 0) return new int[0];
        int[] res = new int[nums.length];
        Deque<Integer> stack = new ArrayDeque<>();
        Arrays.fill(res, -1);
        for(int i=nums.length-1; i>=0; i--){
            while(!stack.isEmpty() && stack.peek()<=nums[i]){
                stack.pop();
            }
            stack.push(nums[i]);
        }
        //display(res);
       // System.out.println(stack);
        for(int i=nums.length-1; i>=0; i--){
            while(!stack.isEmpty() && stack.peek()<=nums[i]){
                stack.pop();
            }
            if(!stack.isEmpty()){
                res[i] = stack.peek();
            }
            stack.push(nums[i]);
        }
        return res;
    }
    /*
    - Traverse this virtual array from right to left.
    - Use modulo (% n) to map each virtual index back to the original array.
    - Update the result only when you're processing the original array's indices (the second half of this virtual traversal).
     */
    public int[] nextGreaterElementUsingStack2(int[] nums) {
        if(nums == null || nums.length == 0) return new int[0];
        int[] res = new int[nums.length];
        Deque<Integer> stack = new ArrayDeque<>();
        Arrays.fill(res, -1);
        int n = nums.length;
        int m=n * 2;
        for(int i=m-1; i>=0; i--){
            int index = i%n;
            while(!stack.isEmpty() && stack.peek()<=nums[index]){
                stack.pop();
            }
            if(i==index && !stack.isEmpty()){
                res[index] = stack.peek();
            }
            stack.push(nums[index]);
        }
        return res;
    }

    static void main(String[] args) {
        NGECircular ngeCircular = new NGECircular();
        int[] res =ngeCircular.nextGreaterElement(new int[]{4, 5, 2, 10, 8});
        display(res);
        res =ngeCircular.nextGreaterElement(new int[]{12, 5, 2, 1, 0});
        display(res);
        res =ngeCircular.nextGreaterElement(new int[]{1,2, 3, 4, 5});
        display(res);
        res =ngeCircular.nextGreaterElement(new int[]{});
        display(res);
        System.out.println("Using Stack 2 pass");
        res =ngeCircular.nextGreaterElementUsingStack(new int[]{4, 5, 2, 10, 8});
        display(res);
        res =ngeCircular.nextGreaterElementUsingStack(new int[]{12, 5, 2, 1, 0});
        display(res);
        res =ngeCircular.nextGreaterElementUsingStack(new int[]{1,2, 3, 4, 5});
        display(res);
        res =ngeCircular.nextGreaterElementUsingStack(new int[]{});
        display(res);
        res =ngeCircular.nextGreaterElementUsingStack(new int[]{3, 3, 2, 4, 4, 5});
        display(res);

        System.out.println("Using Stack 1 pass");
        res =ngeCircular.nextGreaterElementUsingStack2(new int[]{4, 5, 2, 10, 8});
        display(res);
        res =ngeCircular.nextGreaterElementUsingStack2(new int[]{12, 5, 2, 1, 0});
        display(res);
        res =ngeCircular.nextGreaterElementUsingStack2(new int[]{1,2, 3, 4, 5});
        display(res);
        res =ngeCircular.nextGreaterElementUsingStack2(new int[]{});
        display(res);
        res =ngeCircular.nextGreaterElementUsingStack2(new int[]{3, 3, 2, 4, 4, 5});
        display(res);
        /*
        * console o/p:
            5 10 10 -1 10
            -1 12 12 12 12
            2 3 4 5 -1

            Using Stack 2 pass
            5 10 10 -1 10
            -1 12 12 12 12
            2 3 4 5 -1

            4 4 4 5 5 -1
            Using Stack 1 pass
            5 10 10 -1 10
            -1 12 12 12 12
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
