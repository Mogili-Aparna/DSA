package Queue.Deque;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class MyDequeUsingCircularArray {

    private int[] deque;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public MyDequeUsingCircularArray(int capacity) {
        // Initialize your deque
        if(capacity<=0){
            throw new IllegalArgumentException("capacity of deque can't be less than 0");
        }
        this.capacity = capacity;
        deque = new int[capacity];
        Arrays.fill(deque, -1);
        front = -1;
        rear = -1;
        size = 0;
    }

    public void insertFront(int value) {
        if(size == capacity){
            throw new IllegalStateException("Deque is full");
        }
        int index = (front - 1 + capacity) % capacity;
        size++;
        deque[index] = value;
        front = index;
        if(rear ==-1){
            rear = index;
        }
    }

    public void insertRear(int value) {
        if(size == capacity){
            throw new IllegalStateException("Deque is full");
        }
        int index = (rear + 1) % capacity;
        size++;
        deque[index] = value;
        rear = index;
        if(front ==-1){
            front = index;
        }
    }

    public int deleteFront() {
        if(size == 0){
            throw new NoSuchElementException("Deque is empty");
        }
        int tmp = deque[front];
        front = (front + 1) % capacity;
        size--;
        return tmp;
    }

    public int deleteRear() {
        if(size == 0){
            throw new NoSuchElementException("Deque is empty");
        }
        int tmp = deque[rear];
        rear = (rear - 1 + capacity) % capacity;
        size--;
        return tmp;
    }

    public int getFront() {
        if(size == 0){
            throw new NoSuchElementException("Deque is empty");
        }
        return deque[front];
    }

    public int getRear() {
        if(size == 0){
            throw new NoSuchElementException("Deque is empty");
        }
        return deque[rear];
    }

    public boolean isEmpty() {

        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }
    /*public boolean isFull() {
        return size > 0 &&
                (front - 1 + capacity) % capacity == (rear + 1) % capacity;
    }*/

    public int size() {
        return size;
    }

    public static void main(String[] args) {

        MyDequeUsingCircularArray deque = new MyDequeUsingCircularArray(5);

        // Test insertRear
        deque.insertRear(10);
        deque.insertRear(20);
        deque.insertRear(30);

        System.out.println("Size: " + deque.size());
        System.out.println("Front: " + deque.getFront());
        System.out.println("Rear: " + deque.getRear());

        // Test insertFront
        deque.insertFront(5);
        deque.insertFront(1);

        System.out.println("Is Full: " + deque.isFull());

        // Test deletion from both ends
        System.out.println("Delete Front: " + deque.deleteFront());
        System.out.println("Delete Rear: " + deque.deleteRear());

        System.out.println("Front: " + deque.getFront());
        System.out.println("Rear: " + deque.getRear());
        System.out.println("Size: " + deque.size());

        // Test wraparound
        deque.deleteFront();
        deque.insertRear(40);
        deque.insertFront(2);

        System.out.println("Front after wraparound: " + deque.getFront());
        System.out.println("Rear after wraparound: " + deque.getRear());

        // Test empty deque
        while (!deque.isEmpty()) {
            System.out.println("Removing: " + deque.deleteFront());
        }

        System.out.println("Is Empty: " + deque.isEmpty());

        // Test capacity 1
        MyDequeUsingCircularArray single = new MyDequeUsingCircularArray(1);
        single.insertRear(100);

        System.out.println("Single element: " + single.getFront());
        System.out.println("Delete: " + single.deleteRear());
        System.out.println("Is Empty: " + single.isEmpty());
        //inserting front on empty queue
        MyDequeUsingCircularArray que = new MyDequeUsingCircularArray(10);
        que.insertFront(50);
        System.out.println("Front :"+que.getFront());
        System.out.println("Rear :"+que.getRear());
        que.insertFront(60);
        System.out.println("Front :"+que.getFront());
        System.out.println("Rear :"+que.getRear());
        que.insertRear(70);
        System.out.println("Front :"+que.getFront());
        System.out.println("Rear :"+que.getRear());
        //Delete the only element, then insert at rear
        MyDequeUsingCircularArray d = new MyDequeUsingCircularArray(5);

        d.insertRear(10);
        d.deleteFront();

        d.insertRear(20);

        System.out.println(d.getFront()); // Expected: 20
        System.out.println(d.getRear());  // Expected: 20
        System.out.println(d.size());     // Expected: 1
        //Delete the only element, then insert at front
        d = new MyDequeUsingCircularArray(5);

        d.insertRear(10);
        d.deleteRear();

        d.insertFront(20);

        System.out.println(d.getFront()); // Expected: 20
        System.out.println(d.getRear());  // Expected: 20
        //Fill the deque using both ends
        d = new MyDequeUsingCircularArray(5);

        d.insertRear(10);
        d.insertRear(20);
        d.insertFront(5);
        d.insertFront(1);
        d.insertRear(30);

        System.out.println(d.isFull()); // Expected: true
        System.out.println(d.size());   // Expected: 5
        //Full deque after wraparound
        d = new MyDequeUsingCircularArray(5);

        d.insertRear(10);
        d.insertRear(20);
        d.insertRear(30);

        d.deleteFront();
        d.deleteFront();

        d.insertRear(40);
        d.insertRear(50);
        d.insertRear(60);

        System.out.println(d.isFull()); // Expected: true
        System.out.println(d.size());   // Expected: 4
        //Delete everything and reuse
        d = new MyDequeUsingCircularArray(3);

        d.insertRear(10);
        d.insertRear(20);
        d.insertRear(30);

        d.deleteFront();
        d.deleteFront();
        d.deleteFront();

        d.insertFront(100);
        d.insertRear(200);

        System.out.println(d.getFront()); // Expected: 100
        System.out.println(d.getRear());  // Expected: 200
        System.out.println(d.size());     // Expected: 2
        // Full insertion must throw the correct exception
        d = new MyDequeUsingCircularArray(2);

        d.insertRear(10);
        d.insertRear(20);
        d.insertFront(30); // Expected: IllegalStateException
        /*
        console o/p:
            Size: 3
            Front: 10
            Rear: 30
            Is Full: true
            Delete Front: 1
            Delete Rear: 30
            Front: 5
            Rear: 20
            Size: 3
            Front after wraparound: 2
            Rear after wraparound: 40
            Removing: 2
            Removing: 10
            Removing: 20
            Removing: 40
            Is Empty: true
            Single element: 100
            Delete: 100
            Is Empty: true
            Front :50
            Rear :50
            Front :60
            Rear :50
            Front :60
            Rear :70
            20
            20
            1
            20
            20
            true
            5
            false
            4
            100
            200
            2
            Exception in thread "main" java.lang.IllegalStateException: Deque is full
                at Queue.Deque.MyDeque.insertFront(MyDeque.java:29)
                at Queue.Deque.MyDeque.main(MyDeque.java:230)

        */
    }
}