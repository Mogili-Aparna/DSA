package Queue;

import java.util.*;
//This is the enqueue-expensive, dequeue-efficient approach.
/*
Operation	Complexity
enqueue	    O(n)
dequeue	    O(1)
peek	    O(1)
isEmpty	    O(1)
size	    O(1)
 */
public class QueueUsingStacks {
   Stack<Integer> stack1 = new Stack<>();
   Stack<Integer> stack2 = new Stack<>();
   int size = 0;

    public void enqueue(int data) {
        Stack<Integer> s1,s2;
        if(stack1.isEmpty()){
            s1=stack1;
            s2=stack2;
        }
        else{
            s1=stack2;
            s2=stack1;
        }
        while(!s2.isEmpty()){
            s1.push(s2.pop());
        }
        s2.push(data);
        while(!s1.isEmpty()){
            s2.push(s1.pop());
        }
        size++;
    }
    public Stack<Integer> getNonEmptyStack(){
        Stack<Integer> s;
        if(!stack1.isEmpty()){
            s = stack1;
        }
        else{
            s = stack2;
        }
        return s;
    }
    public int dequeue() {
        Stack<Integer> s = getNonEmptyStack();
        if(s.isEmpty()){
            throw new NoSuchElementException("Queue is empty");
        }
        int data = s.pop();
        size--;
        return data;
    }

    public int peek() {
        Stack<Integer> s = getNonEmptyStack();
        if(s.isEmpty()){
            throw new NoSuchElementException("Queue is empty");
        }
        return s.peek();
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        Stack<Integer> s = getNonEmptyStack();
        return s.isEmpty();
    }
    static void main() {
        QueueUsingStacks queue = new QueueUsingStacks();

        // 1. Initially empty
        System.out.println("Empty: " + queue.isEmpty());
        System.out.println("Size: " + queue.size());

        // 2. Enqueue multiple elements
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("\nAfter enqueue:");
        System.out.println("Front: " + queue.peek()); // 10
        System.out.println("Size: " + queue.size());   // 3

        // 3. Consecutive dequeues
        System.out.println("\nDequeue:");
        System.out.println(queue.dequeue()); // 10
        System.out.println(queue.dequeue()); // 20

        // 4. Enqueue after dequeues
        queue.enqueue(40);
        queue.enqueue(50);

        System.out.println("\nAfter enqueue again:");
        System.out.println("Front: " + queue.peek()); // 30
        System.out.println("Size: " + queue.size());  // 3

        // 5. Drain the queue
        System.out.println("\nDrain queue:");
        while (!queue.isEmpty()) {
            System.out.println(queue.dequeue());
        }

        System.out.println("Empty: " + queue.isEmpty()); // true
        System.out.println("Size: " + queue.size());     // 0

        // 6. Enqueue after completely emptying
        queue.enqueue(-10);
        queue.enqueue(0);
        queue.enqueue(-10);

        System.out.println("\nNegative and duplicate values:");
        System.out.println(queue.dequeue()); // -10
        System.out.println(queue.peek());   // 0
        System.out.println(queue.dequeue()); // 0
        System.out.println(queue.dequeue()); // -10

        // 7. Empty queue exception tests
        try {
            queue.dequeue();
        } catch (NoSuchElementException e) {
            System.out.println("\nDequeue: " + e.getMessage());
        }

        try {
            queue.peek();
        } catch (NoSuchElementException e) {
            System.out.println("Peek: " + e.getMessage());
        }

        System.out.println("Final size: " + queue.size()); // 0
        System.out.println("Final empty: " + queue.isEmpty()); // true
        /*
        *   Empty: true
            Size: 0

            After enqueue:
            Front: 10
            Size: 3

            Dequeue:
            10
            20

            After enqueue again:
            Front: 30
            Size: 3

            Drain queue:
            30
            40
            50
            Empty: true
            Size: 0

            Negative and duplicate values:
            -10
            0
            0
            -10

            Dequeue: Queue is empty
            Peek: Queue is empty
            Final size: 0
            Final empty: true
*/
    }

}
