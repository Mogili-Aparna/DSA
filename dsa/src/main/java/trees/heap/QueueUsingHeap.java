
package trees.heap;

import java.util.*;
/*
Suppose the queue stays non-empty for an extremely long time.

Even if front keeps advancing, rear never resets until the queue becomes empty. Eventually, rear could overflow.

For this Design, I'm using long and resetting when empty .
If we wanted to support indefinite operation without that assumption, we'd need a more advanced sequence-number strategy.

Complexity
----------------------------
Operation	        Time
enqueue	            O(log N)
dequeue	            O(log N)
peek	            O(1)
isEmpty	            O(1)
size	            O(1)
*/
//Queue using Min Heap → Earliest insertion gets highest priority.
public class QueueUsingHeap {
    //custom record to store and order data
    record HeapNode(int data,long insertionOrder){}

    static class MyQueue {
        //Maintain a Min Heap ordered by insertion order.
        PriorityQueue<HeapNode> minHeap = new PriorityQueue<>((a, b) ->Long.compare(a.insertionOrder,b.insertionOrder));
        //Maintain two counters: front and rear, initially 0.
        private long front = 0L,rear=0L;
        /*
            1. Increment rear.
            2. Create a new record with the given value and rear as its insertion order.
            3. Insert the record into the Min Heap.
        */
        void enqueue(int value) {
            rear+=1;
            minHeap.offer(new HeapNode(value,rear));
        }

        /*
            1. Check whether the heap is empty.
            2. If empty, throw NoSuchElementException.
            3. Remove the minimum element from the heap.
            4. Store and return its data.
            5. Increment front.
            6. If the queue becomes empty, reset both front and rear to 0.
        */
        int dequeue() {
            if(minHeap.isEmpty()) throw new NoSuchElementException("Queue is empty");
            int value = minHeap.poll().data;
            front+=1;
            if(front == rear){
                front = rear=0L;
            }
            return value;
        }
        /*
        1. Check whether the heap is empty.
        2. If empty, throw NoSuchElementException.
        3. Return the data of the heap's minimum element without removing it.
        */
        int peek() {
            if(minHeap.isEmpty()) throw new NoSuchElementException("Queue is empty");
            return minHeap.peek().data;
        }

        //Return whether the heap is empty.
        boolean isEmpty() {
            return minHeap.isEmpty();
        }
        //Return the heap size.
        int size() {
            return minHeap.size();
        }
    }

    static void assertEquals(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(
                    "Expected: " + expected + ", Actual: " + actual
            );
        }
    }

    static void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Expected true");
        }
    }

    static void assertFalse(boolean condition) {
        if (condition) {
            throw new AssertionError("Expected false");
        }
    }

    static void runTest(String name, Runnable test) {
        try {
            test.run();
            System.out.println("PASS: " + name);
        } catch (Throwable e) {
            System.out.println("FAIL: " + name + " - " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        runTest("Basic FIFO order", () -> {
            MyQueue q = new MyQueue();
            q.enqueue(10);
            q.enqueue(20);
            q.enqueue(30);

            assertEquals(10, q.dequeue());
            assertEquals(20, q.dequeue());
            assertEquals(30, q.dequeue());
        });

        runTest("Peek without removing", () -> {
            MyQueue q = new MyQueue();
            q.enqueue(10);
            q.enqueue(20);

            assertEquals(10, q.peek());
            assertEquals(10, q.peek());
            assertEquals(2, q.size());
        });

        runTest("Single element", () -> {
            MyQueue q = new MyQueue();
            q.enqueue(42);

            assertEquals(42, q.peek());
            assertEquals(42, q.dequeue());
            assertTrue(q.isEmpty());
        });

        runTest("Duplicate values", () -> {
            MyQueue q = new MyQueue();
            q.enqueue(5);
            q.enqueue(5);
            q.enqueue(5);

            assertEquals(5, q.dequeue());
            assertEquals(5, q.dequeue());
            assertEquals(5, q.dequeue());
            assertTrue(q.isEmpty());
        });

        runTest("Negative values", () -> {
            MyQueue q = new MyQueue();
            q.enqueue(-10);
            q.enqueue(-30);
            q.enqueue(-20);

            assertEquals(-10, q.dequeue());
            assertEquals(-30, q.dequeue());
            assertEquals(-20, q.dequeue());
        });

        runTest("Integer boundaries", () -> {
            MyQueue q = new MyQueue();
            q.enqueue(Integer.MAX_VALUE);
            q.enqueue(Integer.MIN_VALUE);

            assertEquals(Integer.MAX_VALUE, q.dequeue());
            assertEquals(Integer.MIN_VALUE, q.dequeue());
        });

        runTest("Enqueue after dequeue", () -> {
            MyQueue q = new MyQueue();
            q.enqueue(10);
            q.enqueue(20);

            assertEquals(10, q.dequeue());

            q.enqueue(30);

            assertEquals(20, q.dequeue());
            assertEquals(30, q.dequeue());
        });

        runTest("Multiple enqueue/dequeue cycles", () -> {
            MyQueue q = new MyQueue();

            q.enqueue(1);
            q.enqueue(2);
            assertEquals(1, q.dequeue());

            q.enqueue(3);
            q.enqueue(4);
            assertEquals(2, q.dequeue());
            assertEquals(3, q.dequeue());

            q.enqueue(5);
            assertEquals(4, q.dequeue());
            assertEquals(5, q.dequeue());

            assertTrue(q.isEmpty());
        });

        runTest("Empty queue", () -> {
            MyQueue q = new MyQueue();

            assertTrue(q.isEmpty());
            assertEquals(0, q.size());
        });

        runTest("Dequeue from empty queue", () -> {
            MyQueue q = new MyQueue();

            try {
                q.dequeue();
                throw new AssertionError("Expected NoSuchElementException");
            } catch (NoSuchElementException expected) {
                // Expected
            }
        });

        runTest("Peek on empty queue", () -> {
            MyQueue q = new MyQueue();

            try {
                q.peek();
                throw new AssertionError("Expected NoSuchElementException");
            } catch (NoSuchElementException expected) {
                // Expected
            }
        });

        runTest("Size after multiple operations", () -> {
            MyQueue q = new MyQueue();

            assertEquals(0, q.size());

            q.enqueue(10);
            q.enqueue(20);
            q.enqueue(30);

            assertEquals(3, q.size());

            q.dequeue();
            assertEquals(2, q.size());

            q.dequeue();
            assertEquals(1, q.size());

            q.dequeue();
            assertEquals(0, q.size());
        });

        runTest("1000 elements — FIFO order", () -> {
            MyQueue q = new MyQueue();

            for (int i = 0; i < 1000; i++) {
                q.enqueue(i);
            }

            assertEquals(1000, q.size());

            for (int i = 0; i < 1000; i++) {
                assertEquals(i, q.dequeue());
            }

            assertTrue(q.isEmpty());
        });
        /*
        console o/p:
            PASS: Basic FIFO order
            PASS: Peek without removing
            PASS: Single element
            PASS: Duplicate values
            PASS: Negative values
            PASS: Integer boundaries
            PASS: Enqueue after dequeue
            PASS: Multiple enqueue/dequeue cycles
            PASS: Empty queue
            PASS: Dequeue from empty queue
            PASS: Peek on empty queue
            PASS: Size after multiple operations
            PASS: 1000 elements — FIFO order
        */
    }
}
