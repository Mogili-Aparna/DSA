package stack.MonotonicStack;

import java.util.ArrayDeque;
import java.util.Deque;
/*
Next Greater Element	              ||  Daily Temperatures
============================================================================
Stack stores indices (or values)	  ||  Stack stores indices
Result is the greater element's value ||  Result is the distance between indices
res[i] = nums[stack.peek()]	          ||  res[i] = stack.peek() - i

<= because the problem asks for a strictly warmer day. Equal temperatures don't qualify.
- Time: O(n)
- Auxiliary space: O(n)
- Result array: O(n)
Every index is pushed once and popped at most once.
*/
public class DailyTemperatures {
    public int[] dailyTemperatures(int[] temperatures) {
        if(temperatures == null || temperatures.length == 0) return new int[0];
        int[] res = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i=temperatures.length-1;i>=0;i--){
            while(!stack.isEmpty() && temperatures[stack.peek()] <= temperatures[i]){
                stack.pop();
            }
            if(!stack.isEmpty()){
                res[i]=stack.peek()-i;
            }
            stack.push(i);
        }
        return res;
    }
    static void main(String[] args) {
        DailyTemperatures dailyTemperatures = new DailyTemperatures();
        int[] res = dailyTemperatures.dailyTemperatures(new int[]{73,74,75,71,69,72,76,73});
        display(res);
        res = dailyTemperatures.dailyTemperatures(new int[]{30,40,50,60});
        display(res);
        res = dailyTemperatures.dailyTemperatures(new int[]{30,60,90});
        display(res);
        res = dailyTemperatures.dailyTemperatures(new int[]{});
        display(res);
        res = dailyTemperatures.dailyTemperatures(new int[]{30,31,30,32,32,35,29,36,35});
        display(res);
        /*
        * console o/p:
            1 1 4 2 1 1 0 0
            1 1 1 0
            1 1 0

            1 2 1 2 1 2 1 0 0
        * */
    }
    static void display(int[] res){
        for(int val:res){
            System.out.print(val+" ");
        }
        System.out.println();
    }
}
