package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ReverseKElements {
    public void reverseFirstK(Queue<Integer> queue, int k)
    {
        if(queue == null || queue.isEmpty())return ;
        if(k == 0 || k==1) return;
        if(k <0 || k>queue.size()) throw new IllegalArgumentException("k value should lie between 0 and "+queue.size());
        Stack<Integer> stack = new Stack<>();
        int i = 0;
        int m =queue.size()-k;
        while(i<k){
            stack.push(queue.poll());
            i++;
        }
        while(!stack.isEmpty()){
            queue.offer(stack.pop());
        }
        i =0;
        while(i<m){
            queue.offer(queue.poll());
            i++;
        }
    }
    static void main(String[] args) {
        ReverseKElements rk = new ReverseKElements();
        Queue<Integer> queue = rk.getQueue(new int[]{10,20,30,40,50});

        System.out.println("Original Queue: " + queue);

        int k = 3;
        rk.reverseFirstK(queue, k);

        System.out.println("After reversing first " + k + " elements: " + queue);

        queue = rk.getQueue(new int[]{1,2,3,4,5});

        System.out.println("Original Queue: " + queue);

        k = 2;
        rk.reverseFirstK(queue, k);

        System.out.println("After reversing first " + k + " elements: " + queue);

        queue = rk.getQueue(new int[]{1,2,3,4});

        System.out.println("Original Queue: " + queue);

        k = 4;
        rk.reverseFirstK(queue, k);

        System.out.println("After reversing first " + k + " elements: " + queue);

        queue = rk.getQueue(new int[]{1,2,3});

        System.out.println("Original Queue: " + queue);

        k = 1;
        rk.reverseFirstK(queue, k);

        System.out.println("After reversing first " + k + " elements: " + queue);

        queue = rk.getQueue(new int[]{1,2,3});

        System.out.println("Original Queue: " + queue);

        k = 0;
        rk.reverseFirstK(queue, k);

        System.out.println("After reversing first " + k + " elements: " + queue);
        queue = rk.getQueue(new int[]{1,2,3});

        System.out.println("Original Queue: " + queue);

        k = 3;
        rk.reverseFirstK(queue, k);

        System.out.println("After reversing first " + k + " elements: " + queue);

        queue = rk.getQueue(new int[]{1});

        System.out.println("Original Queue: " + queue);

        k = 0;
        rk.reverseFirstK(queue, k);

        System.out.println("After reversing first " + k + " elements: " + queue);
        queue = rk.getQueue(new int[]{1,2,3});

        System.out.println("Original Queue: " + queue);

        k = 5;
        try {
            rk.reverseFirstK(queue, k);
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        /*
            Original Queue: [10, 20, 30, 40, 50]
            After reversing first 3 elements: [30, 20, 10, 40, 50]
            Original Queue: [1, 2, 3, 4, 5]
            After reversing first 2 elements: [2, 1, 3, 4, 5]
            Original Queue: [1, 2, 3, 4]
            After reversing first 4 elements: [4, 3, 2, 1]
            Original Queue: [1, 2, 3]
            After reversing first 1 elements: [1, 2, 3]
            Original Queue: [1, 2, 3]
            After reversing first 0 elements: [1, 2, 3]
            Original Queue: [1, 2, 3]
            After reversing first 3 elements: [3, 2, 1]
            Original Queue: [1]
            After reversing first 0 elements: [1]
            Original Queue: [1, 2, 3]
            k value should lie between 0 and 3
         */
    }
    Queue getQueue(int[] arr){
        Queue<Integer> queue = new LinkedList<>();
        for(int i=0;i<arr.length;i++){
            queue.add(arr[i]);
        }
        return queue;
    }
}
