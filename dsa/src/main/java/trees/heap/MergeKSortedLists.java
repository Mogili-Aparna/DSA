package trees.heap;

import LinkedLists.ListNode;

import java.util.*;

public class MergeKSortedLists {

    // Merge k individually sorted linked lists into one sorted linked list.
    // The heap tracks the smallest unprocessed node from each non-empty list.
    static ListNode mergeKLists(ListNode[] lists) {
        // Order nodes by value so poll() returns the smallest available node.
        // Integer.compare() avoids overflow risks from subtraction-based comparators.
        PriorityQueue<ListNode> min_heap = new PriorityQueue<>((a,b)->Integer.compare(a.getVal(),b.getVal()));
        // Dummy head makes appending simple; current tracks the result's last node.
        // The dummy node itself is excluded from the returned list.
        ListNode dummy = new ListNode(Integer.MIN_VALUE),current=dummy;
        // Seed the heap with the head node of every non-empty input list.
        // At most one node from each list is held in the heap at a time.
        for(int index = 0; index < lists.length; index++) {
            ListNode node = lists[index];
            if (node!=null) {
                min_heap.offer(node);
            }
        }
        // Repeatedly select the smallest node among the current candidates.
        while(!min_heap.isEmpty()){
            // Remove the smallest currently available node.
            ListNode node = min_heap.poll();
            // Append the existing node to the result; no replacement data node is created.
            current.setNext(node);
            current=current.getNext();
            // The successor is the next candidate from this same input list.
            // Add it so the heap continues to hold that list's smallest unprocessed node.
            if(node.getNext()!=null) {
                min_heap.offer(node.getNext());
            }
        }
        // Skip the dummy head. If all lists were empty, dummy.getNext() is null.
        return dummy.getNext()==null?null:dummy.getNext();
    }

    // Test helper: build a linked list in the same order as the input array.
    static ListNode createList(int[] values) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for (int value : values) {
            current.setNext(new ListNode(value));
            current = current.getNext();
        }

        return dummy.getNext();
    }

    // Test helper: collect node values for comparison with the expected output.
    static List<Integer> toList(ListNode head) {
        List<Integer> result = new ArrayList<>();

        while (head != null) {
            result.add(head.getVal());
            head = head.getNext();
        }

        return result;
    }

    // Test helper: execute a case, print expected and actual values, and report PASS/FAIL.
    static void runTest(
            String testName,
            ListNode[] input,
            List<Integer> expected) {

        ListNode result = mergeKLists(input);
        List<Integer> actual = toList(result);

        System.out.println(testName);
        System.out.println("Expected: " + expected);
        System.out.println("Actual:   " + actual);

        if (actual.equals(expected)) {
            System.out.println("PASS\n");
        } else {
            System.out.println("FAIL\n");
        }
    }

    // Run the standard example and edge cases to validate the merge implementation.
    public static void main(String[] args) {

        // 1. Standard example: Three sorted lists
        runTest(
                "Test 1: Standard case",
                new ListNode[]{
                        createList(new int[]{1, 4, 5}),
                        createList(new int[]{1, 3, 4}),
                        createList(new int[]{2, 6})
                },
                Arrays.asList(1, 1, 2, 3, 4, 4, 5, 6)
        );

        // 2. No lists
        runTest(
                "Test 2: Empty array",
                new ListNode[]{},
                Arrays.asList()
        );

        // 3. One empty list
        runTest(
                "Test 3: One empty list",
                new ListNode[]{null},
                Arrays.asList()
        );

        // 4. All lists empty
        runTest(
                "Test 4: All lists empty",
                new ListNode[]{null, null, null},
                Arrays.asList()
        );

        // 5. Only one non-empty list
        runTest(
                "Test 5: Single list",
                new ListNode[]{
                        createList(new int[]{1, 2, 3, 4})
                },
                Arrays.asList(1, 2, 3, 4)
        );

        // 6. Lists with duplicate values
        runTest(
                "Test 6: Duplicate values",
                new ListNode[]{
                        createList(new int[]{1, 1, 1}),
                        createList(new int[]{1, 1}),
                        createList(new int[]{1, 1, 1, 1})
                },
                Arrays.asList(1, 1, 1, 1, 1, 1, 1, 1,1)
        );

        // 7. Lists containing negative values
        runTest(
                "Test 7: Negative values",
                new ListNode[]{
                        createList(new int[]{-10, -5, 0}),
                        createList(new int[]{-8, -3, 2}),
                        createList(new int[]{-6, -1, 4})
                },
                Arrays.asList(-10, -8, -6, -5, -3, -1, 0, 2, 4)
        );

        // 8. Unequal list lengths
        runTest(
                "Test 8: Unequal lengths",
                new ListNode[]{
                        createList(new int[]{1}),
                        createList(new int[]{2, 3, 4, 5, 6}),
                        createList(new int[]{7, 8})
                },
                Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8)
        );

        // 9. Mixed empty and non-empty lists
        runTest(
                "Test 9: Mixed empty lists",
                new ListNode[]{
                        null,
                        createList(new int[]{1, 5}),
                        null,
                        createList(new int[]{2, 4}),
                        createList(new int[]{3, 6})
                },
                Arrays.asList(1, 2, 3, 4, 5, 6)
        );

        // 10. Lists already containing INT boundary values
        runTest(
                "Test 10: Integer boundaries",
                new ListNode[]{
                        createList(new int[]{Integer.MIN_VALUE, 0}),
                        createList(new int[]{-1, Integer.MAX_VALUE})
                },
                Arrays.asList(
                        Integer.MIN_VALUE, -1, 0, Integer.MAX_VALUE
                )
        );

        // 11. Two lists with interleaved values
        runTest(
                "Test 11: Interleaved values",
                new ListNode[]{
                        createList(new int[]{1, 3, 5, 7}),
                        createList(new int[]{2, 4, 6, 8})
                },
                Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8)
        );

        // 12. One list has all smaller values
        runTest(
                "Test 12: Non-overlapping ranges",
                new ListNode[]{
                        createList(new int[]{1, 2, 3}),
                        createList(new int[]{10, 20, 30}),
                        createList(new int[]{40, 50, 60})
                },
                Arrays.asList(1, 2, 3, 10, 20, 30, 40, 50, 60)
        );
    }
    /*
        console o/p:
            Test 1: Standard case
            Expected: [1, 1, 2, 3, 4, 4, 5, 6]
            Actual:   [1, 1, 2, 3, 4, 4, 5, 6]
            PASS

            Test 2: Empty array
            Expected: []
            Actual:   []
            PASS

            Test 3: One empty list
            Expected: []
            Actual:   []
            PASS

            Test 4: All lists empty
            Expected: []
            Actual:   []
            PASS

            Test 5: Single list
            Expected: [1, 2, 3, 4]
            Actual:   [1, 2, 3, 4]
            PASS

            Test 6: Duplicate values
            Expected: [1, 1, 1, 1, 1, 1, 1, 1, 1]
            Actual:   [1, 1, 1, 1, 1, 1, 1, 1, 1]
            PASS

            Test 7: Negative values
            Expected: [-10, -8, -6, -5, -3, -1, 0, 2, 4]
            Actual:   [-10, -8, -6, -5, -3, -1, 0, 2, 4]
            PASS

            Test 8: Unequal lengths
            Expected: [1, 2, 3, 4, 5, 6, 7, 8]
            Actual:   [1, 2, 3, 4, 5, 6, 7, 8]
            PASS

            Test 9: Mixed empty lists
            Expected: [1, 2, 3, 4, 5, 6]
            Actual:   [1, 2, 3, 4, 5, 6]
            PASS

            Test 10: Integer boundaries
            Expected: [-2147483648, -1, 0, 2147483647]
            Actual:   [-2147483648, -1, 0, 2147483647]
            PASS

            Test 11: Interleaved values
            Expected: [1, 2, 3, 4, 5, 6, 7, 8]
            Actual:   [1, 2, 3, 4, 5, 6, 7, 8]
            PASS

            Test 12: Non-overlapping ranges
            Expected: [1, 2, 3, 10, 20, 30, 40, 50, 60]
            Actual:   [1, 2, 3, 10, 20, 30, 40, 50, 60]
            PASS

    */
}
