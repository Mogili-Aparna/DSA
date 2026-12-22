package stack.MonotonicStack;

import java.util.ArrayDeque;
import java.util.Deque;

public class StockSpan {
    //Time -O(n²), space -O(1)
    public int[] getStockSpan(int[] nums) {
        if(nums == null || nums.length == 0) return new int[0];
        int[] res = new int[nums.length];
        for(int i=nums.length-1;i>=0;i--){
            int count=1;
            for(int j=i-1;j>=0;j--){
                if(nums[j]<=nums[i]){
                    count++;
                }
                else {
                    break;
                }
            }
            res[i]=count;
        }
        return res;
    }
    //reuse the span of every popped element instead of counting its individual days again.
    //time -O(n),span -O(n)
    public int[] getStockSpanUsingStack(int[] nums) {
        if(nums == null || nums.length == 0) return new int[0];
        Deque<Integer> stack = new ArrayDeque<>();
        int[] res = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            int span = 1;
            while(!stack.isEmpty() && nums[stack.peek()]<=nums[i]){
                int top = stack.pop();
                span=span+res[top];
            }
            res[i]=span;
            stack.push(i);
        }
        return res;
    }
    static void main() {
        StockSpan stockSpan = new StockSpan();
        int[] res =stockSpan.getStockSpan(new int[]{100, 80, 60, 70, 60, 75, 85});
        display(res);
        res =stockSpan.getStockSpan(new int[]{120, 100, 80, 60, 40});
        display(res);
        res =stockSpan.getStockSpan(new int[]{40,60, 80, 100, 120});
        display(res);
        res =stockSpan.getStockSpan(new int[]{});
        display(res);
        System.out.println("Using Stack ");
        res =stockSpan.getStockSpanUsingStack(new int[]{100, 80, 60, 70, 60, 75, 85});
        display(res);
        res =stockSpan.getStockSpanUsingStack(new int[]{120, 100, 80, 60, 40});
        display(res);
        res =stockSpan.getStockSpanUsingStack(new int[]{40,60, 80, 100, 120});
        display(res);
        res =stockSpan.getStockSpanUsingStack(new int[]{});
        display(res);
        res =stockSpan.getStockSpanUsingStack(new int[]{30, 30, 20, 40, 40, 50});
        display(res);
        /*
        * console o/p:
            1 1 1 2 1 4 6
            1 1 1 1 1
            1 2 3 4 5

            Using Stack
            1 1 1 2 1 4 6
            1 1 1 1 1
            1 2 3 4 5

            1 2 1 4 5 6
        * */

    }
    static void display(int[] res){
        for(int val:res){
            System.out.print(val+" ");
        }
        System.out.println();
    }
}
