package Queue;

import java.util.NoSuchElementException;
/*
two-queue approach:
1. Keep one queue empty.
2. Insert the new element into that empty queue.
3. Transfer all elements from the other queue into it.
4. Swap the roles of the two queues.

following is push-expensive, pop-efficient implementation
Operation	Time complexity
push()	    O(n)
pop()	    O(1)
peek()	    O(1)
isEmpty()	O(1)
size()	    O(1)
push-efficient, pop-expensive - on revision

push(1)
Q1: [1]
Q2: []
push(2)
- Enqueue 2 into empty Q2.
- Transfer Q1 into Q2.
Q1: []
Q2: [2, 1]
push(3)
- Enqueue 3 into empty Q1.
- Transfer Q2 into Q1.
Q1: [3, 2, 1]
Q2: []
Notice that the front of the active queue is always the stack's top.
Pop operation
For pop():
1. Dequeue directly from the active queue.
2. Return that element.
3. No transfer is needed!
Before pop:

Q1: [3, 2, 1]
Q2: []

After pop():

Q1: [2, 1]
Q2: []
The returned value is 3.
That's the key difference: We rearrange elements during push(), so pop() becomes a simple dequeue.
* */
public class StackUsingQueues {
    MyQueue queue1 = new MyQueue();
    MyQueue queue2 = new MyQueue();
    int size = 0;

    public void push(int data)	{
        size++;
        MyQueue q1 ,q2;
        if(queue1.isEmpty()){
            q1=queue1;
            q2=queue2;
        }
        else{
            q1=queue2;
            q2=queue1;
        }
        q1.enqueue(data);
        while(!q2.isEmpty()){
            q1.enqueue(q2.dequeue());
        }
    }
    public int pop(){
        MyQueue q =getNonEmptyQueue();
        if(q.isEmpty()){
            throw new NoSuchElementException("Queue is empty");
        }
        int tmp =q.dequeue();
        size--;
        return tmp;
    }
    private MyQueue getNonEmptyQueue(){
        MyQueue q;
        if(queue1.isEmpty()){
            q=queue2;
        }
        else{
            q=queue1;
        }
        return q;
    }
    public int peek(){
        MyQueue q =getNonEmptyQueue();
        if(q.isEmpty()){
            throw new NoSuchElementException("Queue is empty");
        }
        return q.getFront();
    }
    public boolean isEmpty(){
        MyQueue q =getNonEmptyQueue();
        return q.isEmpty();
    }
    public int size(){
        return size;
    }

    static void main() {
        StackUsingQueues stack = new StackUsingQueues();
        System.out.println(stack.isEmpty());
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println(stack.peek());
        System.out.println(stack.isEmpty());
        System.out.println(stack.size());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.peek());
        System.out.println(stack.isEmpty());
        System.out.println(stack.size());
        System.out.println(stack.pop());
        System.out.println(stack.size());
        stack.push(4);
        try
        {
            System.out.println(stack.pop());
            stack.pop();
        }
        catch(NoSuchElementException e){
            System.out.println(e.getMessage());
        }
        try{
            stack.push(10);
            stack.push(20);
            stack.push(10);
            System.out.println(stack.pop());
            System.out.println(stack.pop());
            System.out.println(stack.pop());
            System.out.println(stack.isEmpty());
            System.out.println(stack.peek());
        }
        catch(NoSuchElementException e){
            System.out.println(e.getMessage());
        }
        stack.push(10);
        System.out.println(stack.pop());
        System.out.println(stack.isEmpty());
        /*console o/p:
            true
            3
            false
            3
            3
            2
            1
            false
            1
            1
            0
            4
            Queue is empty
            10
            20
            10
            true
            Queue is empty
            10
            true
        * */
    }
}
