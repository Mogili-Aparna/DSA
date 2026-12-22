package Queue;

import LinkedLists.ListNode;

import java.util.ArrayDeque;
import java.util.Deque;

public class ReverseQueue {
    //Time: O(n),Auxiliary Space : O(n)
    public void reverseQueue(MyQueue queue){
        if(queue ==null || queue.isEmpty())return;
        Deque<Integer> stack = new ArrayDeque<>();
        while(!queue.isEmpty()){
            stack.push(queue.dequeue());
        }
        while(!stack.isEmpty()){
            queue.enqueue(stack.pop());
        }
    }
    //Time: O(n),Auxiliary Space : O(n)-recursive stack
    public void reverseQueueRecursive(MyQueue queue){
        if(queue ==null || queue.isEmpty())return;
        int temp = queue.dequeue();
        reverseQueueRecursive(queue);
        queue.enqueue(temp);
    }
    static void main() {
        ReverseQueue reverseQueue = new ReverseQueue();
        MyQueue queue = new MyQueue();

        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(4);
        queue.enqueue(5);

        System.out.println("Original Queue:");
        queue.printQueue();

        reverseQueue.reverseQueue(queue);

        System.out.println("Reversed Queue:");
        queue.printQueue();

        System.out.println("Front: " + queue.getFront());
        System.out.println("Rear: " + queue.getRear());
        System.out.println("Size: " + queue.size());

        System.out.println("Using Recursion:");
        reverseQueue.reverseQueueRecursive(queue);
        System.out.println("Reversed Queue:");
        queue.printQueue();

        System.out.println("Front: " + queue.getFront());
        System.out.println("Rear: " + queue.getRear());
        System.out.println("Size: " + queue.size());

        /*
          Original Queue:
            1 2 3 4 5
            Reversed Queue:
            5 4 3 2 1
            Front: 5
            Rear: 1
            Size: 5
            Using Recursion:
            Reversed Queue:
            1 2 3 4 5
            Front: 1
            Rear: 5
            Size: 5
        */
    }
}
