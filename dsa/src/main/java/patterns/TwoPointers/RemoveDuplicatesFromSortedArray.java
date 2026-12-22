package patterns.TwoPointers;

/*
===============================================================================
PROBLEM: 26. REMOVE DUPLICATES FROM SORTED ARRAY
===============================================================================

PATTERN:
    Two Pointers

DIFFICULTY:
    Easy

SOURCE PROBLEM:
    Given an integer array nums sorted in non-decreasing order, remove the
    duplicates in-place so that each unique element appears only once.

    The relative order of the elements should remain the same.

    Return the number of unique elements k.

    After the operation:
        nums[0 ... k-1]
    must contain the unique elements in sorted order.

    Elements after index k - 1 can be ignored.

===============================================================================
1. WHAT DOES "IN-PLACE" MEAN?
===============================================================================

"In-place" means we should modify the existing nums array instead of creating
another array containing the answer.

For example:

    nums = [0,0,1,1,1,2,2,3,3,4]

After processing:

    nums = [0,1,2,3,4, ...ignored values...]

and:

    k = 5

Only the first k elements matter.

IMPORTANT:
    We do NOT actually need to physically shrink the Java array.

Java arrays have fixed length.

We simply overwrite the beginning of the existing array and return k.

===============================================================================
2. WHY DOES SORTED INPUT MATTER?
===============================================================================

This is the key observation.

Because nums is sorted, equal values are next to each other.

Example:

    [0,0,1,1,1,2,2,3,3,4]

If nums[i] == nums[j], then we know nums[j] is a duplicate of the
unique value already stored at i.

If nums[i] != nums[j], then nums[j] is a NEW unique value.

Therefore, we do not need a HashSet or HashMap.

The sorted property gives us the information we need.

This is a very important two-pointer pattern:

    SORTED ARRAY + REMOVE / COMPRESS DUPLICATES
                         |
                         v
                  TWO POINTERS

===============================================================================
3. THE TWO POINTERS
===============================================================================

We use:

    i = slow pointer
    j = fast pointer

Their jobs are different.

    i -> points to the position of the last unique element
    j -> scans through the array looking for the next unique element

Initially:

    i = 0
    j = 1

Why?

The first element is automatically unique.

So we start with:

    nums[0] = first unique element

and j starts checking from the second element.

Example:

    nums = [0,0,1,1,2]

             i
             |
             v
    [0, 0, 1, 1, 2]
                ^
                j

===============================================================================
4. CORE LOGIC
===============================================================================

For every nums[j]:

CASE 1:
    nums[i] == nums[j]

    The current value is a duplicate.

    Do nothing.

    Move j forward.

CASE 2:
    nums[i] != nums[j]

    We found a new unique value.

    First move i forward:

        ++i

    Then copy nums[j] into nums[i]:

        nums[i] = nums[j]

    Then move j forward.

The key operation is:

    nums[++i] = nums[j];

This means:

    1. Increase i
    2. Put the new unique value at that position

===============================================================================
5. DRY RUN
===============================================================================

Input:

    nums = [0,0,1,1,1,2,2,3,3,4]

Initial:

    i = 0
    j = 1

    [0,0,1,1,1,2,2,3,3,4]
     i
       j

--------------------------------------------------
j = 1

nums[i] = 0
nums[j] = 0

0 == 0

Duplicate.

Do nothing.

j++

--------------------------------------------------
j = 2

nums[i] = 0
nums[j] = 1

0 != 1

New unique value.

i++

i = 1

nums[1] = nums[2]

Array becomes:

    [0,1,1,1,1,2,2,3,3,4]

Now:

    i = 1
    j = 3

--------------------------------------------------
j = 3

nums[i] = 1
nums[j] = 1

1 == 1

Duplicate.

Do nothing.

j++

--------------------------------------------------
j = 4

nums[i] = 1
nums[j] = 1

1 == 1

Duplicate.

Do nothing.

j++

--------------------------------------------------
j = 5

nums[i] = 1
nums[j] = 2

1 != 2

New unique.

i = 2

nums[2] = nums[5]

Array:

    [0,1,2,1,1,2,2,3,3,4]

--------------------------------------------------
j = 6

nums[i] = 2
nums[j] = 2

Duplicate.

j++

--------------------------------------------------
j = 7

nums[i] = 2
nums[j] = 3

New unique.

i = 3

nums[3] = nums[7]

Array:

    [0,1,2,3,1,2,2,3,3,4]

--------------------------------------------------
j = 8

nums[i] = 3
nums[j] = 3

Duplicate.

j++

--------------------------------------------------
j = 9

nums[i] = 3
nums[j] = 4

New unique.

i = 4

nums[4] = nums[9]

Array:

    [0,1,2,3,4,2,2,3,3,4]

--------------------------------------------------

Loop ends.

i = 4

Therefore:

    k = i + 1
      = 5

The first 5 elements are:

    [0,1,2,3,4]

Everything after that can be ignored.

===============================================================================
6. WHY RETURN i + 1?
===============================================================================

This is an extremely common place to make an off-by-one mistake.

i represents the INDEX of the last unique element.

Indexes:

    0   1   2   3   4
    |   |   |   |   |
    0   1   2   3   4

There are 5 elements.

Therefore:

    number of unique elements = last index + 1

So:

    return i + 1;

NOT:

    return i;

===============================================================================
7. YOUR SOLUTION
===============================================================================

The solution shown in the screenshot is:

    int i = 0, j = 1;

    if (nums.length < 1)
        return 0;

    while (j < nums.length) {
        if (nums[i] != nums[j]) {
            nums[++i] = nums[j];
        }
        j++;
    }

    return i + 1;

This is correct and was accepted by the judge.

The important part is that you are using the sorted property correctly.

===============================================================================
8. CODE EXPLANATION LINE BY LINE
===============================================================================

    int i = 0, j = 1;

i starts at the first element.

j starts at the second element because the first element is already unique.

--------------------------------------------------

    if (nums.length < 1)
        return 0;

Handles an empty array.

Note:
    In Java, nums.length == 0 is the only possible empty-array case.

--------------------------------------------------

    while (j < nums.length)

j scans the entire array.

--------------------------------------------------

    if (nums[i] != nums[j])

If the current scanning value is different from the most recently stored
unique value, we found a new unique element.

--------------------------------------------------

    nums[++i] = nums[j];

Move the slow pointer forward and overwrite that position with the
new unique value.

--------------------------------------------------

    j++;

Always move the scanning pointer forward.

--------------------------------------------------

    return i + 1;

i is the index of the last unique element, so i + 1 is the number of
unique elements.

===============================================================================
9. WHY WE DON'T NEED TO SHIFT ELEMENTS ONE BY ONE
===============================================================================

A common beginner approach might be:

    Find duplicate
    Remove it
    Shift every element after it to the left

That can become O(n^2).

Instead, we simply overwrite positions using the slow pointer.

Example:

    [0,0,1,1,2]

When we find 1:

    nums[++i] = nums[j]

We directly write 1 into the next required position.

We don't care about the old values beyond k.

This is the main reason the solution is O(n).

===============================================================================
10. BRUTE FORCE APPROACH
===============================================================================

A brute-force approach could repeatedly remove duplicates and shift the
remaining elements.

Conceptually:

    [0,0,1,1,2]

Remove one 0:

    [0,1,1,2]

Then remove another duplicate:

    [0,1,2]

The shifting/removal operation can cost O(n), and we may perform it many
times.

Worst-case complexity can become:

    Time:  O(n^2)
    Space: O(1)

This is unnecessary because the input is sorted.

===============================================================================
11. HASHSET APPROACH
===============================================================================

Another possible approach is:

    Use a HashSet to remember values already seen.

For every value:

    if it is not in the set:
        keep it
        add it to the set

This works for detecting duplicates.

But it is not the best solution for THIS problem because:

    1. The array is already sorted.
    2. We can exploit the ordering directly.
    3. HashSet requires extra memory.
    4. The problem explicitly asks for an in-place solution.

Complexity:

    Time:  O(n) average
    Space: O(n)

Two pointers is better here:

    Time:  O(n)
    Space: O(1)

===============================================================================
12. TWO POINTERS VS HASHSET
===============================================================================

                    Two Pointers       HashSet
---------------------------------------------------------
Sorted required?    YES                NO
Time                O(n)               O(n) average
Extra space         O(1)               O(n)
In-place            YES                Can be
Uses sortedness     YES                NO
Best here?          YES                Usually no

The important lesson is:

    Do not automatically choose HashSet just because the problem says
    "remove duplicates."

First ask:

    "Is the input sorted?"

If YES, a two-pointer compression pattern is often the intended solution.

===============================================================================
13. PATTERN RECOGNITION
===============================================================================

When you see:

    "sorted array"
    +
    "remove duplicates"
    +
    "in-place"
    +
    "return the new length"

Think immediately:

                    TWO POINTERS

Typical structure:

    int i = 0;

    for (int j = 1; j < nums.length; j++) {

        if (nums[i] != nums[j]) {

            i++;
            nums[i] = nums[j];

        }
    }

    return i + 1;

This is a template worth memorizing.

===============================================================================
14. THE BIG IDEA: READ POINTER + WRITE POINTER
===============================================================================

A useful way to think about this problem is:

    j = READ pointer
    i = WRITE pointer

j reads every element.

i determines where the next valid/unique element should be written.

This idea is broader than just duplicate removal.

It appears in problems such as:

    - Remove duplicates from sorted array
    - Remove element
    - Move zeroes
    - Filter elements in-place
    - Compact valid elements
    - Partition an array based on a condition

General mental model:

    FAST POINTER
        |
        | scans / reads
        v

    [ input input input input input ]

              |
              v

        SLOW POINTER
        writes valid elements

===============================================================================
15. IMPORTANT DIFFERENCE: TWO POINTERS DOES NOT ALWAYS MEAN
    LEFT + RIGHT
===============================================================================

This problem is a good reminder that "two pointers" is a family of patterns.

There are several common forms.

1. LEFT + RIGHT

    left = 0
    right = n - 1

Used for:
    - pair problems in sorted arrays
    - palindrome
    - container with most water
    - reversing arrays

2. SLOW + FAST

    slow = 0
    fast = 1

Used for:
    - remove duplicates
    - remove elements
    - move zeroes
    - compact/filter data

3. TWO POINTERS ON TWO ARRAYS

    i -> array A
    j -> array B

Used for:
    - merge sorted arrays
    - intersection
    - comparison of two sequences

So:

    TWO POINTERS != ONLY LEFT + RIGHT

===============================================================================
16. WHY SORTEDNESS MAKES THIS EASY
===============================================================================

Consider an unsorted array:

    [2,1,2,3,1]

If we see another 2, we cannot conclude that it is adjacent to the
previous 2 or that comparing with one previous position is enough.

But in a sorted array:

    [1,1,2,2,2,3,3]

All copies of the same value are grouped together.

Therefore:

    nums[i] == nums[j]

is enough to determine that nums[j] is a duplicate of the current
unique value.

This is the property the algorithm exploits.

===============================================================================
17. COMMON MISTAKES
===============================================================================

MISTAKE 1:
    Starting j at 0.

Why wrong?

    We already use nums[0] as the first unique value.

Start:

    i = 0
    j = 1

--------------------------------------------------

MISTAKE 2:
    Returning i instead of i + 1.

Remember:

    i = index
    i + 1 = count

--------------------------------------------------

MISTAKE 3:
    Incrementing i for every j.

Wrong:

    i++;
    nums[i] = nums[j];

for every element.

That would copy duplicates too.

Only increment i when:

    nums[i] != nums[j]

--------------------------------------------------

MISTAKE 4:
    Moving j only when a unique element is found.

j must scan every element.

Therefore:

    j++

happens on every iteration.

--------------------------------------------------

MISTAKE 5:
    Creating another array.

The problem explicitly asks for in-place modification.

--------------------------------------------------

MISTAKE 6:
    Using HashSet without recognizing the sorted property.

HashSet can solve duplicate detection, but it ignores the most important
clue in the problem:

    SORTED ARRAY

===============================================================================
18. EDGE CASES
===============================================================================

CASE 1: Empty array

    []

Answer:

    k = 0

--------------------------------------------------

CASE 2: One element

    [5]

Answer:

    k = 1

--------------------------------------------------

CASE 3: No duplicates

    [1,2,3,4]

Nothing needs to be changed.

Answer:

    k = 4

--------------------------------------------------

CASE 4: All duplicates

    [2,2,2,2]

Only one unique value.

Answer:

    k = 1

Array prefix:

    [2]

--------------------------------------------------

CASE 5: Negative numbers

    [-3,-3,-2,-1,-1]

Works exactly the same.

Answer:

    [-3,-2,-1]

k = 3

--------------------------------------------------

CASE 6: Large duplicate groups

    [1,1,1,1,1,2,2,2,3]

Still O(n).

We simply scan once.

===============================================================================
19. COMPLEXITY
===============================================================================

Let n = nums.length.

TIME:

    O(n)

Why?

j moves from 1 to n - 1 exactly once.

i only moves forward and never moves backward.

Therefore total work is linear.

SPACE:

    O(1)

Why?

Only two integer variables are used:

    i
    j

No additional array, HashSet, HashMap, etc.

This is optimal for the in-place requirement.

===============================================================================
20. INTERVIEW EXPLANATION
===============================================================================

A concise interview explanation:

"I use two pointers because the array is sorted, so duplicates are adjacent.
The slow pointer i stores the index of the last unique element, while the
fast pointer j scans the array. Whenever nums[j] differs from nums[i], I
increment i and write nums[j] at nums[i]. At the end, i + 1 is the number
of unique elements. This runs in O(n) time and O(1) extra space."

===============================================================================
21. RECOGNITION CHEAT SHEET
===============================================================================

If the problem says:

    SORTED ARRAY
        +
    REMOVE DUPLICATES
        +
    IN-PLACE

Think:

    SLOW + FAST POINTERS

Template:

    int i = 0;

    for (int j = 1; j < nums.length; j++) {

        if (nums[i] != nums[j]) {
            nums[++i] = nums[j];
        }
    }

    return i + 1;

--------------------------------------------------

If the problem says:

    UNSORTED ARRAY
        +
    FIND DUPLICATES

Think about:

    HashSet / HashMap

--------------------------------------------------

If the problem says:

    SORTED ARRAY
        +
    FIND A PAIR WITH TARGET SUM

Think:

    LEFT + RIGHT TWO POINTERS

--------------------------------------------------

If the problem says:

    ARRAY
        +
    MOVE/COMPACT/FILTER ELEMENTS
        +
    IN-PLACE

Think:

    SLOW + FAST TWO POINTERS

===============================================================================
22. RELATED PROBLEMS TO PRACTICE
===============================================================================

After this problem, closely related patterns include:

    1. Remove Element
       -> slow + fast pointer

    2. Move Zeroes
       -> slow + fast pointer

    3. Remove Duplicates from Sorted Array II
       -> slow + fast pointer with a modified condition

    4. Merge Sorted Array
       -> two pointers, often from the end

    5. Remove Duplicates from Sorted List
       -> similar duplicate-removal idea on linked lists

The important part is not memorizing the names.

Recognize the underlying operation:

    SCAN -> CHECK -> WRITE VALID ELEMENT

===============================================================================
23. FINAL TAKEAWAY
===============================================================================

The problem is not really about "deleting" elements.

It is about:

    SCANNING the array
          +
    IDENTIFYING unique values
          +
    COMPACTING them toward the beginning

Because the input is sorted:

    duplicates are adjacent

Because duplicates are adjacent:

    nums[i] == nums[j]

is enough to detect the duplicate.

Because the answer only cares about the first k positions:

    we can overwrite the array instead of physically deleting elements.

Therefore:

    SORTED + IN-PLACE + REMOVE DUPLICATES
                    |
                    v
             SLOW + FAST POINTERS

Complexity:

    Time  = O(n)
    Space = O(1)

===============================================================================
24. JAVA CODE
===============================================================================
*/

class RemoveDuplicatesFromSortedArray {

    public int removeDuplicates(int[] nums) {

        int i = 0;
        int j = 1;

        if (nums.length < 1) {
            return 0;
        }

        while (j < nums.length) {

            if (nums[i] != nums[j]) {
                nums[++i] = nums[j];
            }

            j++;
        }

        return i + 1;
    }
}
