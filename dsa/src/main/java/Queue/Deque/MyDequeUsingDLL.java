package Queue.Deque;

import LinkedLists.ListNodeDll;

import java.util.NoSuchElementException;

public class MyDequeUsingDLL {

    private ListNodeDll head;
    private ListNodeDll tail;
    private int size;

    public MyDequeUsingDLL() {
        // Initialize your deque
    }

    public void insertFront(int value) {
        ListNodeDll node = new ListNodeDll(value);
        if (head == null) {
            head = node;
            tail = node;
        }
        else {
            head.setPrev(node);
            node.setNext(head);
            head = node;
        }
        size++;
    }

    public void insertRear(int value) {
        ListNodeDll node = new ListNodeDll(value);
        if (tail == null) {
            tail = node;
            head = node;
        }
        else {
            tail.setNext(node);
            node.setPrev(tail);
            tail = node;
        }
        size++;
    }

    public int deleteFront() {
        if(head == null){
            throw new NoSuchElementException("deque is empty");
        }
        ListNodeDll node = head;
        head=head.getNext();
        if(head!=null) {
            head.setPrev(null);
        }
        else {
            tail= null;
        }
        size--;
        return node.getData();
    }

    public int deleteRear() {
        if(tail == null){
            throw new NoSuchElementException("deque is empty");
        }
        ListNodeDll node = tail;
        tail=tail.getPrev();
        if(tail!=null) {
            tail.setNext(null);
        }
        else {
            head= null;
        }
        size--;
        return node.getData();
    }

    public int getFront() {
        if(head == null){
            throw new NoSuchElementException("deque is empty");
        }
        return head.getData();
    }

    public int getRear() {
        if(tail == null){
            throw new NoSuchElementException("deque is empty");
        }
        return tail.getData();
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    static void main(String[] args) {

        MyDequeUsingDLL deque = new MyDequeUsingDLL();

        // Test 1: Insert at rear
        deque.insertRear(10);
        deque.insertRear(20);
        deque.insertRear(30);

        System.out.println(deque.getFront()); // Expected: 10
        System.out.println(deque.getRear());  // Expected: 30
        System.out.println(deque.size());     // Expected: 3

        // Test 2: Insert at front
        deque.insertFront(5);
        deque.insertFront(1);

        System.out.println(deque.getFront()); // Expected: 1
        System.out.println(deque.getRear());  // Expected: 30
        System.out.println(deque.size());     // Expected: 5

        // Test 3: Mixed insertions
        deque.insertRear(40);
        deque.insertFront(0);

        System.out.println(deque.getFront()); // Expected: 0
        System.out.println(deque.getRear());  // Expected: 40
        System.out.println(deque.size());     // Expected: 7

        // Test 4: Delete from both ends
        System.out.println(deque.deleteFront()); // Expected: 0
        System.out.println(deque.deleteRear());  // Expected: 40

        System.out.println(deque.getFront()); // Expected: 1
        System.out.println(deque.getRear());  // Expected: 30
        System.out.println(deque.size());     // Expected: 5

        // Test 5: Delete until one element remains
        deque.deleteFront();
        deque.deleteFront();
        deque.deleteFront();
        deque.deleteFront();

        System.out.println(deque.size());     // Expected: 1
        System.out.println(deque.getFront()); // Expected: 30
        System.out.println(deque.getRear());  // Expected: 30

        // Test 6: Delete the only element
        System.out.println(deque.deleteRear()); // Expected: 30
        System.out.println(deque.isEmpty());    // Expected: true
        System.out.println(deque.size());       // Expected: 0

        // Test 7: Reuse after becoming empty
        deque.insertFront(100);
        deque.insertRear(200);

        System.out.println(deque.getFront()); // Expected: 100
        System.out.println(deque.getRear());  // Expected: 200
        System.out.println(deque.size());     // Expected: 2

        // Test 8: Duplicates and negative values
        deque.insertFront(-10);
        deque.insertRear(100);

        System.out.println(deque.getFront()); // Expected: -10
        System.out.println(deque.getRear());  // Expected: 100
        System.out.println(deque.size());     // Expected: 4

        // Test 9: Delete everything
        while (!deque.isEmpty()) {
            System.out.println("Deleted: " + deque.deleteFront());
        }

        System.out.println(deque.isEmpty()); // Expected: true

        // Test 10: Empty-deque exceptions
        try {
            deque.deleteFront();
        } catch (NoSuchElementException e) {
            System.out.println("deleteFront: Exception caught");
        }

        try {
            deque.deleteRear();
        } catch (NoSuchElementException e) {
            System.out.println("deleteRear: Exception caught");
        }

        try {
            deque.getFront();
        } catch (NoSuchElementException e) {
            System.out.println("getFront: Exception caught");
        }

        try {
            deque.getRear();
        } catch (NoSuchElementException e) {
            System.out.println("getRear: Exception caught");
        }
        /* console o/p:
            10
            30
            3
            1
            30
            5
            0
            40
            7
            0
            40
            1
            30
            5
            1
            30
            30
            30
            true
            0
            100
            200
            2
            -10
            100
            4
            Deleted: -10
            Deleted: 100
            Deleted: 200
            Deleted: 100
            true
            deleteFront: Exception caught
            deleteRear: Exception caught
            getFront: Exception caught
            getRear: Exception caught
        */
    }
}
