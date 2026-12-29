package trees.heap;
/**
 =========================================================
 PROBLEM
 =========================================================

 1167. Minimum Cost to Connect Sticks

 Given an array of stick lengths.

 You can connect any two sticks.

 Cost of connecting:

 stick1 + stick2

 The newly formed stick has length:

 stick1 + stick2

 This new stick is added back.

 Return the minimum total cost to connect
 all sticks into one stick.

 =========================================================
 OBSERVATION
 =========================================================

 Each merge creates a new stick.

 The new stick participates in future merges.

 Therefore, an early merge affects future costs.

 Keywords:

 Repeatedly
 +
 Choose Two Smallest
 +
 Insert Back
 +
 Repeat Until One Element

 ↓

 Min Heap

 =========================================================
 INTUITION
 =========================================================

 Suppose:

 [2,3,4]

 Option 1:

 2+3=5

 Cost = 5

 Now:

 [4,5]

 4+5=9

 Total:

 5+9=14

 ---------------------------------------------------------

 Option 2:

 2+4=6

 Cost = 6

 Now:

 [3,6]

 3+6=9

 Total:

 6+9=15

 ---------------------------------------------------------

 Choosing different pairs gives different answers.

 The smallest sticks should be merged first.

 Why?

 The merged stick will be reused again.

 Keeping it small initially minimizes future cost.

 =========================================================
 MY INITIAL APPROACH
 =========================================================

 1. Insert all sticks into a Min Heap.

 2. While more than one stick exists:

 Remove smallest stick.

 Remove second smallest stick.

 Merge them.

 Add merge cost to answer.

 Insert merged stick back.

 3. Return total cost.

 =========================================================
 MULTIPLE APPROACHES
 =========================================================

 Approach 1:
 Brute Force

 Every iteration:

 Find smallest
 Find second smallest

 Merge.

 Time Complexity:

 O(n²)

 Space Complexity:

 O(1)

 ---------------------------------------------------------

 Approach 2:
 Sort Every Iteration

 Sort

 Merge

 Insert

 Sort Again

 Time Complexity:

 O(n² log n)

 Space Complexity:

 O(1)

 ---------------------------------------------------------

 Optimal Approach:
 Min Heap

 Time Complexity:

 O(n log n)

 Space Complexity:

 O(n)

 =========================================================
 VISUALIZATION
 =========================================================

 sticks:

 2 3 4 6

 Heap:

 2
 /   \
 3     4
 /
 6

 ---------------------------------------------------------

 Iteration 1

 poll()

 2

 poll()

 3

 Merge:

 5

 Cost:

 5

 Heap:

 4 5 6

 ---------------------------------------------------------

 Iteration 2

 poll()

 4

 poll()

 5

 Merge:

 9

 Cost:

 5+9=14

 Heap:

 6 9

 ---------------------------------------------------------

 Iteration 3

 poll()

 6

 poll()

 9

 Merge:

 15

 Cost:

 14+15=29

 Heap:

 15

 Finished.

 =========================================================
 DRY RUN
 =========================================================

 sticks = [2,4,3]

 Heap:

 2 3 4

 -----------------------------------------

 poll()

 2

 poll()

 3

 Merge:

 5

 Cost:

 5

 Heap:

 4 5

 -----------------------------------------

 poll()

 4

 poll()

 5

 Merge:

 9

 Cost:

 5+9

 =

 14

 Answer:

 14

 =========================================================
 CODE EXPLANATION
 =========================================================

 Create Min Heap.

 PriorityQueue<Integer>

 ---------------------------------------------------------

 Insert all sticks.

 for(int stick : sticks)
 minHeap.offer(stick);

 ---------------------------------------------------------

 While heap has more than one stick:

 Remove two smallest.

 int a = minHeap.poll();

 int b = minHeap.poll();

 Merge:

 int merged = a+b;

 Update answer.

 Insert merged stick back.

 Repeat.

 =========================================================
 TIME COMPLEXITY ANALYSIS
 =========================================================

 Building Heap

 Using repeated offer():

 n insertions

 Each insertion:

 O(log n)

 Total:

 O(n log n)

 ---------------------------------------------------------

 Loop executes:

 n-1

 times.

 Each iteration:

 poll()

 O(log n)

 poll()

 O(log n)

 offer()

 O(log n)

 Total:

 3logn

 =

 O(log n)

 ---------------------------------------------------------

 Overall:

 O(n log n)

 =========================================================
 SPACE COMPLEXITY ANALYSIS
 =========================================================

 Heap stores all sticks.

 Maximum size:

 n

 Therefore:

 Space Complexity:

 O(n)

 =========================================================
 IMPORTANT LEARNINGS
 =========================================================

 1.

 The newly merged stick is reused.

 Therefore early decisions affect
 future costs.

 ---------------------------------------------------------

 2.

 Always merging the two smallest
 is a Greedy Strategy.

 ---------------------------------------------------------

 3.

 Priority Queue efficiently gives:

 Smallest element

 in

 O(log n)

 =========================================================
 COMMON MISTAKES
 =========================================================

 1.

 Sorting every iteration.

 Very expensive.

 ---------------------------------------------------------

 2.

 Connecting arbitrary sticks.

 Does NOT guarantee minimum cost.

 ---------------------------------------------------------

 3.

 Writing unnecessary code.

 Since:

 while(heap.size()>1)

 There are always two elements.

 So simply write:

 int a = heap.poll();

 int b = heap.poll();

 =========================================================
 PATTERN RECOGNITION
 =========================================================

 Whenever you see:

 Repeatedly

 Choose smallest/largest

 Merge

 Insert result back

 Repeat

 ↓

 Priority Queue

 ---------------------------------------------------------

 Whenever you see:

 Need two minimum elements repeatedly

 ↓

 Min Heap

 =========================================================
 INTERVIEW QUESTIONS
 =========================================================

 Q1.

 Why Min Heap?

 Need smallest two elements repeatedly.

 ---------------------------------------------------------

 Q2.

 Why Greedy works?

 Small sticks are reused many times.

 Keeping early merged sticks small
 reduces future costs.

 ---------------------------------------------------------

 Q3.

 Can sorting once solve it?

 No.

 After merging:

 a+b

 is inserted back.

 Array becomes unsorted.

 =========================================================
 RELATED PROBLEMS
 =========================================================

 1046. Last Stone Weight

 2558. Take Gifts From the Richest Pile

 215. Kth Largest Element

 347. Top K Frequent Elements

 23. Merge K Sorted Lists

 Huffman Coding

 Optimal Merge Pattern

 =========================================================
 RECOGNITION CHEAT SHEET
 =========================================================

 Need smallest once?

 ↓

 Sorting

 ---------------------------------------------------------

 Need smallest repeatedly?

 ↓

 Heap

 ---------------------------------------------------------

 Need merge result inserted back?

 ↓

 Heap

 ---------------------------------------------------------

 Need minimum total merge cost?

 ↓

 Greedy + Min Heap

 =========================================================
 BIG IDEA
 =========================================================

 The important insight is NOT the heap.

 The important insight is the Greedy Choice:

 Always merge the two smallest sticks.

 The heap is simply the data structure
 that allows us to perform this greedy
 choice efficiently.

 Greedy decides WHAT to do.

 Heap helps us do it FAST.

 =========================================================
 */

import java.util.PriorityQueue;

public class MinimumCostToConnectStrings {

    public int connectSticks(int[] sticks) {

        int cost = 0;

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int stick : sticks) {
            minHeap.offer(stick);
        }

        while (minHeap.size() > 1) {

            int a = minHeap.poll();
            int b = minHeap.poll();

            int merged = a + b;

            cost += merged;

            minHeap.offer(merged);
        }

        return cost;
    }
}
