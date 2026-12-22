package Queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class PrintInReverseOrder {
    //Time -O(n),Space -O(n)
    public void printInReverseOrder(MyQueue myQueue){
        if(myQueue==null || myQueue.isEmpty())return;
        Deque<Integer> stack = new ArrayDeque<>();
        while(!myQueue.isEmpty()){
            int val = myQueue.dequeue();
            stack.push(val);
        }
        while(!stack.isEmpty()){
            int val = stack.pop();
            System.out.print(val+" ");
            myQueue.enqueue(val);
        }
        System.out.println();
        ReverseQueue reverseQueue = new ReverseQueue();
        reverseQueue.reverseQueue(myQueue);
    }

    static void main() {
        PrintInReverseOrder printInReverseOrder = new PrintInReverseOrder();
        MyQueue queue = new MyQueue();

        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(4);
        queue.enqueue(5);

        System.out.println("Original Queue:");
        queue.printQueue();
        System.out.println("Print in Reverse Order:");
        printInReverseOrder.printInReverseOrder(queue);

        System.out.println("Original Queue after printing:");
        queue.printQueue();

        System.out.println("Front: " + queue.getFront());
        System.out.println("Rear: " + queue.getRear());
        System.out.println("Size: " + queue.size());

        /*
        * console o/p:
            Original Queue:
            1 2 3 4 5
            Print in Reverse Order:
            5 4 3 2 1
            Original Queue after printing:
            1 2 3 4 5
            Front: 1
            Rear: 5
            Size: 5
        * */

    }
}
