package Queue;

import LinkedLists.ListNode;

import java.util.NoSuchElementException;
/*
Operation	Time	Space
-------------------------
Enqueue	    O(1)	O(1)
Dequeue	    O(1)	O(1)
getFront	O(1)	O(1)
getRear	    O(1)	O(1)
isEmpty	    O(1)	O(1)
size	    O(1)	O(1)
printQueue	O(n)	O(1)
* */
public class MyQueue {
    private ListNode front;
    private ListNode rear;
    private int size;
    public void enqueue(int data){
        ListNode temp = new ListNode(data);
        size++;
        if(rear == null){
            front = rear = temp;
            return;
        }
        rear.setNext(temp);
        rear = rear.getNext();
    }
    public int dequeue(){
        if(front == null){
            throw new NoSuchElementException("Queue is empty");
        }
        int val = front.getVal();
        front = front.getNext();
        size--;
        if (front == null) {
            rear = null;
        }
        return val;
    }
    public int getFront(){
        if(front == null){
            throw new NoSuchElementException("Queue is empty");
        }
        return front.getVal();
    }
    public int getRear(){
        if(rear == null){
            throw new NoSuchElementException("Queue is empty");
        }
        return rear.getVal();
    }
    public boolean isEmpty(){
        return front == null;
    }
    public int size(){
        return size;
    }
    public void printQueue(){
        ListNode temp = front;
        while(temp != null){
            System.out.print(temp.getVal() + " ");
            temp = temp.getNext();
        }
        System.out.println();
    }

    static void main() {
        MyQueue myQueue = new MyQueue();
        myQueue.enqueue(1);
        System.out.println("front : "+myQueue.getFront());
        System.out.println("rear : "+myQueue.getRear());
        myQueue.enqueue(2);
        System.out.println("front : "+myQueue.getFront());
        System.out.println("rear : "+myQueue.getRear());
        myQueue.enqueue(3);
        System.out.println("front : "+myQueue.getFront());
        System.out.println("rear : "+myQueue.getRear());
        System.out.println("isEmpty? "+myQueue.isEmpty());
        System.out.println("size of the queue: "+myQueue.size());
        myQueue.printQueue();
        myQueue.dequeue();
        System.out.println("front : "+myQueue.getFront());
        System.out.println("rear : "+myQueue.getRear());
        myQueue.dequeue();
        System.out.println("front : "+myQueue.getFront());
        System.out.println("rear : "+myQueue.getRear());
        myQueue.printQueue();
        myQueue.dequeue();
        System.out.println("isEmpty? "+myQueue.isEmpty());
        System.out.println("rear : "+myQueue.getRear());
        /*
        * console output :
            front : 1
            rear : 1
            front : 1
            rear : 2
            front : 1
            rear : 3
            isEmpty? false
            size of the queue: 3
            1 2 3
            front : 2
            rear : 3
            front : 3
            rear : 3
            3
            isEmpty? true
            Exception in thread "main" java.util.NoSuchElementException: Queue is empty
	            at Queue.MyQueue.getRear(MyQueue.java:51)
	            at Queue.MyQueue.main(MyQueue.java:93)
          * */

    }
}
