package patterns.TwoPointers;/*
===============================================================================
                            TWO SUM — DSA NOTES
===============================================================================

===
PROBLEM DESCRIPTION
===

Given an integer array nums and an integer target, return the indices of the
two numbers whose sum is equal to target.

Example:
nums = [2, 7, 11, 15]
target = 9

Answer:
[0, 1]

Because:
nums[0] + nums[1] = 2 + 7 = 9


IMPORTANT:
There are TWO common versions of Two Sum:

1. UNSORTED ARRAY
   -> HashMap is the standard O(n) solution.

2. SORTED ARRAY
   -> Two Pointers is the standard O(n), O(1) extra-space solution.

So:

Two Sum != automatically Two Pointers.

The correct pattern depends on the input constraints.


===
SAMPLE TESTS
===

Test 1:
nums   = [2, 7, 11, 15]
target = 9

Output:
[0, 1]


Test 2:
nums   = [3, 2, 4]
target = 6

Output:
[1, 2]


Test 3:
nums   = [3, 3]
target = 6

Output:
[0, 1]


Test 4:
nums   = [1, 5, 8, 12]
target = 13

Output:
[0, 3]


===============================================================================
                            OBSERVATION
===============================================================================

We need to find:

    nums[i] + nums[j] == target

Rearrange:

    nums[j] = target - nums[i]

This gives us the idea of a COMPLEMENT.

For every number:

    complement = target - currentNumber

Then ask:

    "Have I already seen this complement?"

This leads directly to the HashMap solution.


===============================================================================
                         SOLUTION 1: BRUTE FORCE
===============================================================================

IDEA
----

Check every possible pair.

For every i:
    check every j > i

If:

    nums[i] + nums[j] == target

return [i, j].


Example:

nums = [2, 7, 11, 15]
target = 9

Check:

2 + 7  = 9  -> FOUND


TIME COMPLEXITY
---------------

O(n^2)

There can be approximately n * n pairs.


SPACE COMPLEXITY
----------------

O(1)

Only a few variables are used.


ADVANTAGES
----------

- Very simple.
- No extra data structure.
- Works for sorted and unsorted input.
- Good baseline solution.


DISADVANTAGES
-------------

- Slow for large input.
- Does unnecessary comparisons.


WHEN TO USE
-----------

- Very small input.
- As a baseline.
- When first explaining the problem.


JAVA CODE
---------

public static int[] twoSumBruteForce(int[] nums, int target) {

    for (int i = 0; i < nums.length; i++) {

        for (int j = i + 1; j < nums.length; j++) {

            if (nums[i] + nums[j] == target) {
                return new int[]{i, j};
            }
        }
    }

    return new int[]{-1, -1};
}


===============================================================================
                     SOLUTION 2: HASHMAP — O(n)
===============================================================================

IDEA
----

Use a HashMap to store:

    number -> index

For every current number:

    complement = target - nums[i]

If complement already exists in the map:

    we found the answer.

Otherwise:

    store the current number and its index.


DRY RUN
-------

nums = [3, 2, 4]
target = 6


i = 0

current = 3

complement = 6 - 3
           = 3

Is 3 in map?

NO

Store:

3 -> 0


Map:

{3=0}


---------------------------------------------------------

i = 1

current = 2

complement = 6 - 2
           = 4

Is 4 in map?

NO

Store:

2 -> 1


Map:

{3=0, 2=1}


---------------------------------------------------------

i = 2

current = 4

complement = 6 - 4
           = 2

Is 2 in map?

YES

Map says:

2 -> index 1

Current index = 2

Answer:

[1, 2]


TIME COMPLEXITY
---------------

O(n) average

Each element is processed once.

HashMap lookup:

    O(1) average

HashMap insertion:

    O(1) average


SPACE COMPLEXITY
----------------

O(n)

In the worst case, we may store almost every element.


ADVANTAGES
----------

- Works for sorted AND unsorted arrays.
- No sorting required.
- Preserves original indices naturally.
- Usually the best solution for standard unsorted Two Sum.


DISADVANTAGES
-------------

- Uses O(n) extra space.
- HashMap has more overhead than simple array indexing.
- O(1) lookup is average-case, not an absolute guarantee.


IMPORTANT
---------

HashMap is NOT a two-pointer technique.

It is a HASHING pattern.

The reason it works is:

    complement lookup -> O(1) average


JAVA CODE
---------

import java.util.HashMap;
import java.util.Map;

public static int[] twoSumHashMap(int[] nums, int target) {

    Map<Integer, Integer> map = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {

        int complement = target - nums[i];

        if (map.containsKey(complement)) {
            return new int[]{
                    map.get(complement),
                    i
            };
        }

        map.put(nums[i], i);
    }

    return new int[]{-1, -1};
}


===============================================================================
                  SOLUTION 3: TWO POINTERS — SORTED ARRAY
===============================================================================

IMPORTANT:

Two pointers works naturally when the array is SORTED.

Example:

nums = [2, 7, 11, 15]
target = 9


Initial:

2   7   11   15
^             ^
L             R


sum = 2 + 15 = 17

17 > 9

We need a smaller sum.

Move right:

2   7   11   15
^        ^
L        R


sum = 2 + 11 = 13

13 > 9

Move right again:

2   7   11   15
^    ^
L    R


sum = 2 + 7 = 9

FOUND!


WHY DOES THIS WORK?
-------------------

Because the array is sorted.

If:

    nums[left] + nums[right] > target

then nums[right] is too large.

Moving right leftward gives us a smaller/equal value.

If:

    nums[left] + nums[right] < target

then nums[left] is too small.

Moving left rightward gives us a larger/equal value.


This logic DOES NOT work on an arbitrary unsorted array.


TIME COMPLEXITY
---------------

O(n)

Each pointer moves only forward/inward through the array.


SPACE COMPLEXITY
----------------

O(1)

No extra data structure is required.


ADVANTAGES
----------

- O(n) time.
- O(1) extra space.
- Very clean.
- Excellent when input is already sorted.


DISADVANTAGES
-------------

- Requires sorted order.
- If the original problem requires original indices and the input is not
  sorted, simply sorting the array destroys the index positions.


JAVA CODE — SORTED ARRAY
------------------------

public static int[] twoSumSorted(int[] nums, int target) {

    int left = 0;
    int right = nums.length - 1;

    while (left < right) {

        int sum = nums[left] + nums[right];

        if (sum == target) {
            return new int[]{left, right};
        }

        if (sum < target) {
            left++;
        } else {
            right--;
        }
    }

    return new int[]{-1, -1};
}


===============================================================================
           SOLUTION 4: SORT + TWO POINTERS — UNSORTED INPUT
===============================================================================

Sometimes we want to use two pointers even though the original array is
unsorted.

We can sort the values first.

BUT:

The problem asks for ORIGINAL INDICES.

So we cannot simply sort nums[].

Instead, store:

    value + original index


Example:

Original:

index:  0  1  2
value:  3  2  4


Create pairs:

(3,0)
(2,1)
(4,2)


Sort by value:

(2,1)
(3,0)
(4,2)


Now use two pointers.

2 + 4 = 6

Answer:

original indices = [1, 2]


TIME COMPLEXITY
---------------

O(n log n)

because of sorting.


SPACE COMPLEXITY
----------------

O(n)

because we need to preserve the original indices.


ADVANTAGES
----------

- Allows two-pointer logic on originally unsorted input.
- Useful when you specifically want an ordered/two-pointer approach.


DISADVANTAGES
-------------

- Slower than HashMap in asymptotic time:
      O(n log n) vs O(n)
- Requires O(n) extra storage for value/index pairs.
- More code.


JAVA CODE
---------

static class Pair {
    int value;
    int index;

    Pair(int value, int index) {
        this.value = value;
        this.index = index;
    }
}

public static int[] twoSumSortAndTwoPointers(int[] nums, int target) {

    Pair[] pairs = new Pair[nums.length];

    for (int i = 0; i < nums.length; i++) {
        pairs[i] = new Pair(nums[i], i);
    }

    Arrays.sort(pairs, (a, b) ->
            Integer.compare(a.value, b.value));

    int left = 0;
    int right = pairs.length - 1;

    while (left < right) {

        int sum = pairs[left].value + pairs[right].value;

        if (sum == target) {

            return new int[]{
                    pairs[left].index,
                    pairs[right].index
            };
        }

        if (sum < target) {
            left++;
        } else {
            right--;
        }
    }

    return new int[]{-1, -1};
}


===============================================================================
                       SOLUTION COMPARISON
===============================================================================

+---------------------------+------------+-------------+----------------------+
| Approach                  | Time       | Extra Space | Input Requirement    |
+---------------------------+------------+-------------+----------------------+
| Brute Force               | O(n^2)     | O(1)        | Any                  |
| HashMap                   | O(n)       | O(n)        | Any                  |
| Two Pointers              | O(n)       | O(1)        | Already sorted       |
| Sort + Two Pointers       | O(n log n) | O(n)        | Any                  |
+---------------------------+------------+-------------+----------------------+


===============================================================================
                         TRADE-OFFS
===============================================================================

BRUTE FORCE
------------

Time:
    O(n^2)

Space:
    O(1)

Choose when:
    Simplicity matters or input is tiny.


HASHMAP
-------

Time:
    O(n)

Space:
    O(n)

Choose when:
    Input is unsorted and you want the fastest general solution.


TWO POINTERS
------------

Time:
    O(n)

Space:
    O(1)

Choose when:
    Input is already sorted.


SORT + TWO POINTERS
-------------------

Time:
    O(n log n)

Space:
    O(n) if original indices must be preserved.

Choose when:
    Input is unsorted, but you specifically want an ordered/two-pointer
    strategy, or sorting is useful for a broader problem.


===============================================================================
                     IMPORTANT INTERVIEW TRADE-OFF
===============================================================================

Suppose:

nums = [2, 7, 11, 15]
target = 9

If nums is already sorted:

Two pointers:

    O(n) time
    O(1) space

HashMap:

    O(n) average time
    O(n) space


So HashMap is NOT automatically faster.

Both are O(n) in time in this case.

Two pointers uses much less memory.

Therefore:

    SORTED + Two Sum
        -> Prefer Two Pointers


    UNSORTED + Two Sum
        -> Prefer HashMap


===============================================================================
                         WHEN TO CHOOSE WHICH?
===============================================================================

ASK THESE QUESTIONS:

1. Is the array already sorted?

YES
 |
 +---> Two Pointers is a strong candidate.


NO
 |
 +---> Is this a direct complement / pair-sum lookup problem?
       |
       +---> HashMap is usually the best O(n) solution.


---------------------------------------------------------

2. Does the problem require original indices?

YES
 |
 +---> Be careful before sorting.

Sorting nums[] directly changes the indices.

Use:
    HashMap

OR:

    value + original index
    + sort
    + two pointers


---------------------------------------------------------

3. Is extra space restricted?

YES
 |
 +---> Two pointers becomes especially attractive
       when the input is already sorted.


---------------------------------------------------------

4. Is the array unsorted but sorting is allowed?

YES
 |
 +---> Sort + Two Pointers is possible.

But compare it with HashMap:

HashMap:
    O(n) average
    O(n) space

Sort + Two Pointers:
    O(n log n)
    O(n) space if indices must be preserved


===============================================================================
                         PATTERN RECOGNITION
===============================================================================

PATTERN 1:
"Find two numbers whose sum is X"

Think:

    TWO SUM FAMILY


Then check:

    Is input sorted?


YES
 |
 +---> Two Pointers


NO
 |
 +---> HashMap


---------------------------------------------------------

PATTERN 2:
"Find a pair with target sum"

Think:

    complement = target - current


This should immediately make you consider:

    HashMap


---------------------------------------------------------

PATTERN 3:
"Array is sorted + pair relationship"

Think:

    TWO POINTERS


Typical examples:

- Two Sum II
- 3Sum
- 4Sum
- Container With Most Water
- Remove duplicates from sorted array
- Pair with a given sum in sorted array


---------------------------------------------------------

PATTERN 4:
"Need to repeatedly ask: have I seen X?"

Think:

    HASHMAP / HASHSET


Examples:

- Two Sum
- Contains Duplicate
- Frequency counting
- Anagram-related problems
- Subarray sum variants


---------------------------------------------------------

PATTERN 5:
"Need O(1) extra space and input has useful order"

Think:

    TWO POINTERS


The important question is not:

    "Can I use two pointers?"

Instead ask:

    "What property lets me safely move one pointer?"


For classic Two Sum:

    SORTED ORDER


===============================================================================
                         WHY UNSORTED TWO SUM
                         BREAKS TWO POINTERS
===============================================================================

Consider:

nums = [3, 2, 4]
target = 6


Start:

3   2   4
^       ^
L       R


sum = 7

If we apply sorted-array logic:

sum > target
therefore move R left.


Now:

3   2   4
^   ^
L   R


sum = 5

sum < target
therefore move L right.


Pointers cross.

But the answer exists:

2 + 4 = 6


The problem is that the array has no ordering.

Moving a pointer does not tell us whether the next value will be larger
or smaller in the required direction.


===============================================================================
                         COMMON MISTAKES
===============================================================================

1. Assuming every Two Sum problem uses two pointers.

Wrong.

First check whether the array is sorted.


---------------------------------------------------------

2. Using two pointers on an unsorted array.

The movement logic is not valid without ordering.


---------------------------------------------------------

3. Sorting the array and returning sorted indices.

Wrong when the problem asks for original indices.


---------------------------------------------------------

4. Forgetting the complement.

For current value x:

    complement = target - x


---------------------------------------------------------

5. Checking the current value after inserting it.

Usually check the complement FIRST, then insert current value.

This prevents using the same element twice.


---------------------------------------------------------

6. Thinking HashMap is always faster.

Not necessarily.

Sorted array:

    Two pointers = O(n), O(1)

HashMap:

    O(n) average, O(n)


The choice depends on constraints.


===============================================================================
                         DUPLICATES
===============================================================================

Example:

nums = [3, 3]
target = 6


At i = 0:

current = 3
complement = 3

3 is not yet in map.

Store:

3 -> 0


At i = 1:

current = 3
complement = 3

3 IS in map.

Return:

[0, 1]


This is why we normally:

    check complement
    THEN put current value into map.


===============================================================================
                       JAVA IMPLEMENTATION NOTES
===============================================================================

HashMap imports:

import java.util.HashMap;
import java.util.Map;


Sorting imports:

import java.util.Arrays;


Common HashMap operation:

map.getOrDefault(key, defaultValue)


Example:

map.put(nums[i], i);


Lookup:

map.containsKey(complement)


Get index:

map.get(complement)


===============================================================================
                       INTERVIEW EXPLANATION
===============================================================================

If asked:

"How would you solve Two Sum?"

A strong answer is:

"First I would check whether the input is sorted.

If it is sorted, I can use two pointers in O(n) time and O(1) extra space.

If it is unsorted, I would use a HashMap. For each number I calculate its
complement as target - nums[i]. If that complement is already in the map,
I return the stored index and the current index. Otherwise I store the
current number and index.

This gives O(n) average time and O(n) extra space."


===============================================================================
                         BIG IDEA
===============================================================================

TWO SUM IS REALLY A "PAIR + TARGET" PROBLEM.

The key transformation is:

    a + b = target

becomes:

    b = target - a


Then choose the data structure/pattern based on the input:

    SORTED
       |
       v
    TWO POINTERS
    O(n) time
    O(1) space


    UNSORTED
       |
       v
    HASHMAP
    O(n) average time
    O(n) space


    UNSORTED + WANT TWO POINTERS
       |
       v
    SORT + PRESERVE INDICES
    O(n log n) time
    O(n) space


===============================================================================
                       QUICK REVISION CHEAT SHEET
===============================================================================

Two Sum?

        |
        v
Is array sorted?
   /            \
 YES             NO
  |               |
  v               v
Two Pointers    HashMap
O(n)            O(n) average
O(1)            O(n)


If sorting is allowed:

Unsorted
   |
   v
Sort + preserve original indices
   |
   v
Two Pointers


Remember:

    Two Pointers = movement based on order/structure.

    HashMap = fast lookup based on complement.


===============================================================================
                         RELATED PROBLEMS
===============================================================================

Two Sum II — Input Array Is Sorted
    -> Two Pointers

3Sum
    -> Sorting + Two Pointers

4Sum
    -> Sorting + Two Pointers

Container With Most Water
    -> Two Pointers

3Sum Closest
    -> Sorting + Two Pointers

Contains Duplicate
    -> HashSet

Subarray Sum Equals K
    -> Prefix Sum + HashMap

Two Sum with frequency/count variants
    -> HashMap / Frequency Counting


===============================================================================
                    FINAL PATTERN RECOGNITION RULE
===============================================================================

DO NOT memorize:

    "Two Sum = Two Pointers"

MEMORIZE:

    "Two Sum = Find a pair whose sum is target."

Then inspect the constraints.

    Sorted?
        -> Two Pointers

    Unsorted?
        -> HashMap

    Need original indices?
        -> Don't blindly sort.

    Space restricted + sorted?
        -> Two Pointers is especially attractive.

===============================================================================
*/


import java.util.*;

public class TwoSum {

    /*
     * -------------------------------------------------------------------------
     * 1. BRUTE FORCE
     * -------------------------------------------------------------------------
     *
     * Time  : O(n^2)
     * Space : O(1)
     *
     * Works for both sorted and unsorted arrays.
     */
    public static int[] twoSumBruteForce(int[] nums, int target) {

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }

        return new int[]{-1, -1};
    }


    /*
     * -------------------------------------------------------------------------
     * 2. HASHMAP
     * -------------------------------------------------------------------------
     *
     * Best general solution for UNSORTED Two Sum.
     *
     * Time  : O(n) average
     * Space : O(n)
     */
    public static int[] twoSumHashMap(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{
                        map.get(complement),
                        i
                };
            }

            map.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }


    /*
     * -------------------------------------------------------------------------
     * 3. TWO POINTERS
     * -------------------------------------------------------------------------
     *
     * ONLY use this direct version when nums is already sorted.
     *
     * Time  : O(n)
     * Space : O(1)
     */
    public static int[] twoSumSorted(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {

            int sum = nums[left] + nums[right];

            if (sum == target) {
                return new int[]{left, right};
            }

            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[]{-1, -1};
    }


    /*
     * -------------------------------------------------------------------------
     * 4. SORT + TWO POINTERS
     * -------------------------------------------------------------------------
     *
     * For unsorted input when we want to use two pointers.
     *
     * IMPORTANT:
     * Store original indices before sorting.
     *
     * Time  : O(n log n)
     * Space : O(n)
     */
    static class Pair {

        int value;
        int index;

        Pair(int value, int index) {
            this.value = value;
            this.index = index;
        }
    }


    public static int[] twoSumSortAndTwoPointers(
            int[] nums,
            int target) {

        Pair[] pairs = new Pair[nums.length];

        for (int i = 0; i < nums.length; i++) {
            pairs[i] = new Pair(nums[i], i);
        }

        Arrays.sort(
                pairs,
                (a, b) -> Integer.compare(a.value, b.value)
        );

        int left = 0;
        int right = pairs.length - 1;

        while (left < right) {

            int sum = pairs[left].value + pairs[right].value;

            if (sum == target) {

                return new int[]{
                        pairs[left].index,
                        pairs[right].index
                };
            }

            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[]{-1, -1};
    }


    /*
     * -------------------------------------------------------------------------
     * SAMPLE MAIN
     * -------------------------------------------------------------------------
     */
    public static void main(String[] args) {

        int[] nums1 = {2, 7, 11, 15};

        System.out.println(
                Arrays.toString(
                        twoSumBruteForce(nums1, 9)
                )
        );

        System.out.println(
                Arrays.toString(
                        twoSumHashMap(nums1, 9)
                )
        );

        // Direct two-pointer solution:
        // nums1 is sorted.
        System.out.println(
                Arrays.toString(
                        twoSumSorted(nums1, 9)
                )
        );


        int[] nums2 = {3, 2, 4};

        // HashMap handles unsorted input directly.
        System.out.println(
                Arrays.toString(
                        twoSumHashMap(nums2, 6)
                )
        );

        // Sort + two pointers while preserving original indices.
        System.out.println(
                Arrays.toString(
                        twoSumSortAndTwoPointers(nums2, 6)
                )
        );
    }
}
