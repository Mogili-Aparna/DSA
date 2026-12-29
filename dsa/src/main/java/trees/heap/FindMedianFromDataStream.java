package trees.heap;

import java.util.Collections;
import java.util.PriorityQueue;

/*
============================================================
Problem: 295. Find Median from Data Stream
Pattern: Two Heaps | Design | Streaming Data
Difficulty: Hard
============================================================

------------------------------------------------------------
1. PROBLEM
------------------------------------------------------------

Design a data structure that supports:

1. addNum(int num)
2. findMedian()

The median should always be returned in O(1).

------------------------------------------------------------
2. OBSERVATION
------------------------------------------------------------

Sorting after every insertion is expensive.

Median only depends on the middle element(s).

Instead of maintaining the whole array in sorted order,
we only need to know:

• Largest element in the left half
• Smallest element in the right half

------------------------------------------------------------
3. INTUITION
------------------------------------------------------------

Imagine the sorted array.

1 2 3 | 4 5 6
      ↑
    Median Boundary

Everything left of the boundary belongs to one heap.

Everything right belongs to another heap.

Need quick access to

Largest element of left
→ Max Heap

Smallest element of right
→ Min Heap

------------------------------------------------------------
4. APPROACHES
------------------------------------------------------------

Approach 1

Store all numbers
Sort after every insertion

Insertion
O(n log n)

Median
O(1)

Not efficient.

------------------------------------------------------------

Approach 2 (Optimal)

Use Two Heaps.

Max Heap
Stores left half.

Min Heap
Stores right half.

Maintain two invariants.

------------------------------------------------------------
5. INVARIANTS
------------------------------------------------------------

Invariant 1

Every element in

maxHeap

<=

Every element in

minHeap

------------------------------------------------------------

Invariant 2

|maxHeap.size() - minHeap.size()| <= 1

Reason

Even elements

1 2 | 3 4

Both heaps same size.

Odd elements

1 2 3 | 4 5

One heap may contain exactly
ONE extra element.

------------------------------------------------------------
6. INSERTION LOGIC
------------------------------------------------------------

Step 1

Compare with

maxHeap.peek()

If

maxHeap is empty

OR

num <= maxHeap.peek()

Insert into maxHeap.

Else

Insert into minHeap.

------------------------------------------------------------

Step 2

Rebalance.

If left heap has two extra elements

Move root of maxHeap
to
minHeap.

If right heap has two extra elements

Move root of minHeap
to
maxHeap.

------------------------------------------------------------
7. FIND MEDIAN
------------------------------------------------------------

If both heaps have equal size

Median

(maxHeap.peek() + minHeap.peek()) / 2.0

Else

Median

Root of the larger heap.

------------------------------------------------------------
8. VISUALIZATION
------------------------------------------------------------

Insert

5

Left

5

Right

-

----------------------

Insert

10

Left

5

Right

10

----------------------

Insert

3

Left

5 3

Right

10

----------------------

Insert

8

Left

5 3

Right

8 10

Median

(5 + 8) / 2

------------------------------------------------------------
9. DRY RUN
------------------------------------------------------------

Input

5
10
3
8

After 5

Left
5

Right
-

Median = 5

----------------------

After 10

Left
5

Right
10

Median = 7.5

----------------------

After 3

Left
5 3

Right
10

Median = 5

----------------------

After 8

Left
5 3

Right
8 10

Median = 6.5

------------------------------------------------------------
10. CODE
------------------------------------------------------------

- Max Heap
- Min Heap
- Insert into correct heap
- Rebalance
- Return median using heap roots

------------------------------------------------------------
11. TIME COMPLEXITY ANALYSIS
------------------------------------------------------------

addNum()

Heap insertion

O(log n)

Rebalancing

O(log n)

Total

O(log n)

Reason

A heap insertion/removal takes logarithmic time because
the element may travel from a leaf to the root (or vice versa),
whose height is log n.

------------------------------------------------------------

findMedian()

O(1)

Reason

Only reading one or two heap roots using peek().

------------------------------------------------------------
12. SPACE COMPLEXITY ANALYSIS
------------------------------------------------------------

O(n)

Reason

Every inserted element is stored in one of the two heaps.

------------------------------------------------------------
13. IMPORTANT LEARNINGS
------------------------------------------------------------

✓ Median divides data into two halves.

✓ Left Half → Max Heap

✓ Right Half → Min Heap

✓ Compare only with maxHeap.peek().

✓ Maintain both invariants after every insertion.

------------------------------------------------------------
14. COMMON MISTAKES
------------------------------------------------------------

❌ Comparing with both heap roots unnecessarily.

❌ Forgetting to rebalance.

❌ Allowing size difference > 1.

❌ Integer division instead of double division.

❌ Violating

maxHeap.peek() <= minHeap.peek()

------------------------------------------------------------
15. PATTERN RECOGNITION
------------------------------------------------------------

Use Two Heaps when

✓ Running Median

✓ Online Median

✓ Streaming Data

✓ Dynamic Median

✓ Continuously inserting numbers while querying median

------------------------------------------------------------
16. INTERVIEW QUESTIONS
------------------------------------------------------------

Q1

Why is the left heap a Max Heap?

Q2

Why compare only with maxHeap.peek()?

Q3

Why must the size difference never exceed one?

Q4

Can insertion be O(1)?

Q5

Why is finding the median O(1)?

------------------------------------------------------------
17. RELATED PROBLEMS
------------------------------------------------------------

✓ 703. Kth Largest Element in a Stream

✓ 215. Kth Largest Element in an Array

✓ 347. Top K Frequent Elements

✓ Sliding Window Median

------------------------------------------------------------
18. RECOGNITION CHEAT SHEET
------------------------------------------------------------

Keywords

Running Median

Streaming Numbers

Dynamic Median

Online Queries

Continuous Insertions

↓

Think

Two Heaps

(Max Heap + Min Heap)

------------------------------------------------------------
19. BIG IDEA
------------------------------------------------------------

We never maintain the entire array in sorted order.

We only maintain the boundary around the median.

Max Heap stores the left half.

Min Heap stores the right half.

The heap roots are enough to compute the median instantly.

============================================================
------------------------------------------------------------
        10. IMPLEMENTATION
------------------------------------------------------------
*/
public class FindMedianFromDataStream {

    // Stores the smaller half of the numbers.
    // Root = Largest element of left half.
    PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>(Collections.reverseOrder());

    // Stores the larger half of the numbers.
    // Root = Smallest element of right half.
    PriorityQueue<Integer> minHeap =
            new PriorityQueue<>();

    public void addNum(int num) {

        // Step 1:
        // Decide which half the number belongs to.

        if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
            maxHeap.offer(num);
        } else {
            minHeap.offer(num);
        }

        // Step 2:
        // Rebalance the heaps if one heap has
        // more than one extra element.

        if (maxHeap.size() > minHeap.size() + 1) {
            minHeap.offer(maxHeap.poll());
        }
        else if (minHeap.size() > maxHeap.size() + 1) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {

        // Even number of elements.
        if (maxHeap.size() == minHeap.size()) {
            return (maxHeap.peek() + minHeap.peek()) / 2.0;
        }

        // Odd number of elements.
        return (maxHeap.size() > minHeap.size())
                ? maxHeap.peek()
                : minHeap.peek();
    }
}
