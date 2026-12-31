package trees.heap;

import java.util.*;

/*
Operation	    Time
push	        O(log N)
pop	            O(log N)
top	            O(1)
isEmpty	        O(1)
size	        O(1)
*/
//Stack using Max Heap → Latest insertion gets highest priority.
public class StackUsingHeap {

    // Custom entry: stores value and insertion priority
    record HeapNode(int value, long insertionOrder){}

    static class MyStack {

        // Max Heap based on insertion order
        private final PriorityQueue<HeapNode> maxHeap =
                new PriorityQueue<>(
                        (a, b) -> Long.compare(
                                b.insertionOrder, a.insertionOrder)
                );

        private long counter = 0;

        // Insert element
        void push(int value) {
            counter+=1;
            maxHeap.offer(new HeapNode(value, counter));
        }

        // Remove and return most recently inserted element
        int pop() {
            if(maxHeap.isEmpty()){
                throw new NoSuchElementException("Stack is empty");
            }
            int value = maxHeap.poll().value;
            counter-=1;
            return value;
        }

        // Return most recently inserted element without removing
        int top() {
            if(maxHeap.isEmpty()){
                throw new NoSuchElementException("Stack is empty");
            }
            return maxHeap.peek().value;
        }

        // Check whether stack is empty
        boolean isEmpty() {
            return maxHeap.isEmpty();
        }

        // Return current stack size
        int size() {
            return maxHeap.size();
        }
    }

    static void runTest(String testName, Runnable test) {
        System.out.println("\n" + testName);
        try {
            test.run();
            System.out.println("PASS");
        } catch (Exception e) {
            System.out.println("FAIL: " + e.getMessage());
        }
    }

    static void assertEquals(int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(
                    "Expected: " + expected + ", Actual: " + actual);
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

    public static void main(String[] args) {

        // 1. Basic push and pop
        runTest("Test 1: Basic LIFO", () -> {
            MyStack stack = new MyStack();

            stack.push(10);
            stack.push(20);
            stack.push(30);

            assertEquals(30, stack.pop());
            assertEquals(20, stack.pop());
            assertEquals(10, stack.pop());
        });

        // 2. Top without removing
        runTest("Test 2: Top operation", () -> {
            MyStack stack = new MyStack();

            stack.push(10);
            stack.push(20);

            assertEquals(20, stack.top());
            assertEquals(20, stack.top());
            assertEquals(2, stack.size());
        });

        // 3. Single element
        runTest("Test 3: Single element", () -> {
            MyStack stack = new MyStack();

            stack.push(100);

            assertEquals(100, stack.pop());
            assertTrue(stack.isEmpty());
        });

        // 4. Duplicate values
        runTest("Test 4: Duplicate values", () -> {
            MyStack stack = new MyStack();

            stack.push(10);
            stack.push(20);
            stack.push(10);

            assertEquals(10, stack.pop());
            assertEquals(20, stack.pop());
            assertEquals(10, stack.pop());
            assertTrue(stack.isEmpty());
        });

        // 5. Negative values
        runTest("Test 5: Negative values", () -> {
            MyStack stack = new MyStack();

            stack.push(-10);
            stack.push(-20);
            stack.push(-5);

            assertEquals(-5, stack.pop());
            assertEquals(-20, stack.pop());
            assertEquals(-10, stack.pop());
            assertTrue(stack.isEmpty());
        });

        // 6. Integer boundary values
        runTest("Test 6: Integer boundaries", () -> {
            MyStack stack = new MyStack();

            stack.push(Integer.MIN_VALUE);
            stack.push(Integer.MAX_VALUE);
            stack.push(0);

            assertEquals(0, stack.pop());
            assertEquals(Integer.MAX_VALUE, stack.pop());
            assertEquals(Integer.MIN_VALUE, stack.pop());
            assertTrue(stack.isEmpty());
        });

        // 7. Push after pop
        runTest("Test 7: Push after pop", () -> {
            MyStack stack = new MyStack();

            stack.push(10);
            stack.push(20);
            assertEquals(20, stack.pop());
            assertFalse(stack.isEmpty());
            stack.push(30);

            assertEquals(30, stack.pop());
            assertEquals(10, stack.pop());
            assertTrue(stack.isEmpty());
        });

        // 8. Multiple push-pop cycles
        runTest("Test 8: Multiple cycles", () -> {
            MyStack stack = new MyStack();

            stack.push(1);
            assertEquals(1, stack.pop());

            stack.push(2);
            stack.push(3);
            assertEquals(3, stack.pop());

            stack.push(4);
            assertEquals(4, stack.pop());
            assertEquals(2, stack.pop());
        });

        // 9. Empty stack state
        runTest("Test 9: Empty state", () -> {
            MyStack stack = new MyStack();

            assertTrue(stack.isEmpty());
            assertEquals(0, stack.size());

            stack.push(10);
            stack.pop();

            assertTrue(stack.isEmpty());
        });

        // 10. Pop from empty stack
        runTest("Test 10: Pop empty stack", () -> {
            MyStack stack = new MyStack();

            try {
                stack.pop();
                throw new AssertionError("Expected exception");
            } catch (NoSuchElementException expected) {
                // Expected behaviour
                System.out.println(expected.getMessage());
            }
        });

        // 11. Top from empty stack
        runTest("Test 11: Top empty stack", () -> {
            MyStack stack = new MyStack();

            try {
                stack.top();
                throw new AssertionError("Expected exception");
            } catch (NoSuchElementException expected) {
                // Expected behaviour
                System.out.println(expected.getMessage());
            }
        });

        // 12. Large number of operations
        runTest("Test 12: Large number of pushes and pops", () -> {
            MyStack stack = new MyStack();

            for (int i = 1; i <= 1000; i++) {
                stack.push(i);
            }

            assertEquals(1000, stack.size());

            for (int i = 1000; i >= 1; i--) {
                assertEquals(i, stack.pop());
            }

            assertTrue(stack.isEmpty());
        });
        /*
            console o/p:
                Test 1: Basic LIFO
                PASS

                Test 2: Top operation
                PASS

                Test 3: Single element
                PASS

                Test 4: Duplicate values
                PASS

                Test 5: Negative values
                PASS

                Test 6: Integer boundaries
                PASS

                Test 7: Push after pop
                PASS

                Test 8: Multiple cycles
                PASS

                Test 9: Empty state
                PASS

                Test 10: Pop empty stack
                Stack is empty
                PASS

                Test 11: Top empty stack
                Stack is empty
                PASS

                Test 12: Large number of pushes and pops
                PASS
        */
    }
}
