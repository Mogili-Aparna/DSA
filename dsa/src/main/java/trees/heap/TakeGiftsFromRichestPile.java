package trees.heap;
/**
 =========================================================
 PROBLEM
 =========================================================

 2558. Take Gifts From the Richest Pile

 You are given an integer array gifts where gifts[i]
 represents the number of gifts in the ith pile.

 You perform exactly k operations.

 In one operation:

 1. Choose the pile having the maximum number of gifts.
 2. Leave behind floor(sqrt(maxPile)) gifts.
 3. Put the reduced pile back.

 Return the total number of gifts remaining
 after k operations.

 =========================================================
 OBSERVATION
 =========================================================

 At every step, we need:

 1. Largest element.
 2. Remove it.
 3. Modify it.
 4. Insert it back.
 5. Repeat k times.

 Keywords:

 Repeatedly
 +
 Maximum Element
 +
 Insertion Again

 This immediately hints towards:

 MAX HEAP

 =========================================================
 INTUITION
 =========================================================

 Sorting once is NOT enough.

 Example:

 gifts = [25,64,9,4,100]

 Sorted:

 [4,9,25,64,100]

 Take 100:

 sqrt(100)=10

 Now array becomes:

 [4,9,25,64,10]

 10 is not in its proper position.

 To continue finding maximum efficiently,
 we would need to sort again.

 Repeated sorting is expensive.

 A heap allows:

 Get Max  -> O(log n)
 Insert   -> O(log n)

 without maintaining complete sorting.

 =========================================================
 YOUR INITIAL APPROACH
 =========================================================

 1. Insert all elements into a Max Heap.
 2. Repeat k times:
 - Remove maximum element.
 - Compute floor(sqrt(value)).
 - Insert reduced value back.
 3. Sum remaining elements.

 Code idea:

 PriorityQueue<Integer> maxHeap =
 new PriorityQueue<>(Collections.reverseOrder());

 =========================================================
 MULTIPLE APPROACHES
 =========================================================

 Approach 1:
 Sort every iteration.

 Time Complexity:
 O(k * n log n)

 Space Complexity:
 O(1)

 ---------------------------------------------------------

 Approach 2:
 Maintain sorted array/list.

 Finding position:
 O(log n)

 Insertion:
 O(n)

 Time Complexity:
 O(kn)

 Space Complexity:
 O(n)

 ---------------------------------------------------------

 Optimal Approach:
 Max Heap / Priority Queue

 Building Heap:
 O(n log n) using add()

 Each operation:
 poll() + offer()
 =
 O(log n)

 Time Complexity:
 O((n+k) log n)

 Space Complexity:
 O(n)

 =========================================================
 VISUALIZATION
 =========================================================

 gifts = [25,64,9,4,100]
 k = 4

 Heap:

 100
 /   \
 64     25
 /  \
 4    9

 ---------------------------------------------------------

 Iteration 1:

 Remove:

 100

 sqrt(100)=10

 Insert 10.

 Heap now contains:

 64,25,10,9,4

 ---------------------------------------------------------

 Iteration 2:

 Remove:

 64

 sqrt(64)=8

 Heap:

 25,10,9,8,4

 ---------------------------------------------------------

 Iteration 3:

 Remove:

 25

 sqrt(25)=5

 Heap:

 10,9,8,5,4

 ---------------------------------------------------------

 Iteration 4:

 Remove:

 10

 sqrt(10)=3

 Heap:

 9,8,5,4,3

 Answer:

 9+8+5+4+3 = 29

 =========================================================
 DRY RUN
 =========================================================

 gifts = [25,64,9,4,100]
 k = 4

 Initial Heap:

 [100,64,25,9,4]

 i=1:

 poll() = 100

 sqrt = 10

 Heap:

 [64,25,10,9,4]

 -----------------------------------------

 i=2:

 poll() = 64

 sqrt = 8

 Heap:

 [25,10,9,8,4]

 -----------------------------------------

 i=3:

 poll() = 25

 sqrt = 5

 Heap:

 [10,9,8,5,4]

 -----------------------------------------

 i=4:

 poll() = 10

 sqrt = 3

 Heap:

 [9,8,5,4,3]

 Final Sum:

 29

 =========================================================
 CODE EXPLANATION
 =========================================================

 Create Max Heap:

 PriorityQueue<Integer> maxHeap =
 new PriorityQueue<>(Collections.reverseOrder());

 Insert all piles.

 Repeat k times:

 1. Remove maximum pile.

 int val = maxHeap.poll();

 2. Reduce gifts.

 int sqrt = (int)Math.sqrt(val);

 3. Put reduced pile back.

 maxHeap.offer(sqrt);

 Finally:

 Remove every element and compute sum.

 =========================================================
 TIME COMPLEXITY ANALYSIS
 =========================================================

 Building Heap:

 n insertions.

 Each insertion:

 O(log n)

 Therefore:

 O(n log n)

 ---------------------------------------------------------

 For k operations:

 poll()
 +
 offer()

 =
 O(log n)

 Repeated k times:

 k × O(log n)

 =
 O(k log n)

 ---------------------------------------------------------

 Total:

 O(n log n + k log n)

 =

 O((n+k)log n)

 ---------------------------------------------------------

 NOTE:

 Java PriorityQueue constructor does NOT create
 a heap from an array automatically here.

 Hence:

 for(int x : gifts)
 add(x);

 takes O(n log n).

 =========================================================
 SPACE COMPLEXITY ANALYSIS
 =========================================================

 Heap stores all elements.

 Size:

 n

 Therefore:

 Space Complexity:

 O(n)

 =========================================================
 IMPORTANT LEARNINGS
 =========================================================

 1. Sorting once is insufficient when elements
 are continuously modified.

 2. Heap does NOT maintain complete sorting.

 3. Heap only guarantees:

 Maximum element at root.

 4. Priority Queue is ideal for:

 Repeated extraction of min/max.

 5. (int)Math.sqrt(x)

 already performs floor operation.

 No need:

 Math.floor(Math.sqrt(x))

 =========================================================
 COMMON MISTAKES
 =========================================================

 1. Using default PriorityQueue.

 Default PQ is MIN HEAP.

 Need:

 new PriorityQueue<>(Collections.reverseOrder())

 ---------------------------------------------------------

 2. Sorting every iteration.

 Very expensive.

 ---------------------------------------------------------

 3. Forgetting to insert reduced value back.

 ---------------------------------------------------------

 4. Using:

 (int)Math.floor(Math.sqrt(x))

 Extra unnecessary operation.
 int will truncate decimal digits. so floor is unnecessary

 =========================================================
 PATTERN RECOGNITION
 =========================================================

 Whenever you see:

 Repeat K times:

 1. Take min/max.
 2. Modify.
 3. Insert again.

 Think:

 HEAP / PRIORITY QUEUE

 Keywords:

 Repeatedly
 +
 Largest/Smallest
 +
 Dynamic Updates

 =========================================================
 INTERVIEW QUESTIONS
 =========================================================

 1. Why is sorting once insufficient?

 Because after replacing the maximum
 with sqrt(max), ordering breaks.

 ---------------------------------------------------------

 2. Why is heap better?

 Insertion and deletion are:

 O(log n)

 instead of:

 O(n)
 or
 O(n log n)

 ---------------------------------------------------------

 3. Why are heap operations O(log n)?

 Heap is a Complete Binary Tree.

 Height:

 O(log n)

 Heapify travels at most one root-leaf path.

 =========================================================
 RELATED PROBLEMS
 =========================================================

 1. 1046 Last Stone Weight
 2. 215 Kth Largest Element
 3. 703 Kth Largest Stream
 4. 1167 Minimum Cost to Connect Sticks
 5. 295 Find Median from Data Stream
 6. IPO Problem
 7. Task Scheduler variants

 =========================================================
 RECOGNITION CHEAT SHEET
 =========================================================

 Need maximum/minimum once?

 → Sorting may work.

 ---------------------------------------------------------

 Need maximum/minimum repeatedly?

 → Heap.

 ---------------------------------------------------------

 Need dynamic insertion + max/min queries?

 → Heap.

 ---------------------------------------------------------

 Need kth largest/smallest repeatedly?

 → Heap.

 =========================================================
 BIG IDEA
 =========================================================

 Heap is useful when complete sorting
 is unnecessary.

 Instead of keeping all elements sorted,
 we only maintain enough structure so that
 the maximum (or minimum) element is always
 available efficiently.

 Repeated:

 Remove
 +
 Modify
 +
 Insert

 is one of the strongest indicators
 for using a Priority Queue.
 =========================================================
 */

import java.util.*;

public class TakeGiftsFromRichestPile {

    public int remainingGifts(int[] gifts, int k) {

        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(Collections.reverseOrder());

        for (int gift : gifts) {
            maxHeap.offer(gift);
        }

        while (k-- > 0) {

            int val = maxHeap.poll();

            int reduced =
                    (int) Math.sqrt(val);

            maxHeap.offer(reduced);
        }

        int answer = 0;

        while (!maxHeap.isEmpty()) {
            answer += maxHeap.poll();
        }

        return answer;
    }
}
