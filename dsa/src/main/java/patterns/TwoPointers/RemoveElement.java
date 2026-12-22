package patterns.TwoPointers;

/*
===============================================================================
PROBLEM: 27. REMOVE ELEMENT
===============================================================================

PATTERN:
    Two Pointers
    Slow + Fast / Write + Read

DIFFICULTY:
    Easy

PROBLEM STATEMENT:
    Given an integer array nums and an integer val, remove all occurrences
    of val in nums in-place.

    The order of the elements may be changed.

    Return the number of elements in nums which are not equal to val.

    The first k elements of nums must contain the elements which are not
    equal to val.

    Elements after index k - 1 are not important.

===============================================================================
1. THE FIRST IMPORTANT OBSERVATION
===============================================================================

This problem is very similar to:

    26. Remove Duplicates from Sorted Array

But there is one major difference.

Problem 26:
    The array is sorted.
    We use the sorted property to identify duplicates.

Problem 27:
    The array does NOT need to be sorted.
    We simply need to keep every element that is NOT equal to val.

Example:

    nums = [3,2,2,3]
    val = 3

We want:

    [2,2, ...ignored...]

and:

    k = 2

The actual values after index k - 1 do not matter.

===============================================================================
2. WHAT DOES "IN-PLACE" MEAN?
===============================================================================

We should modify the existing nums array.

We do NOT need to create another array.

Java arrays have fixed length, so we cannot literally shrink:

    int[] nums

Instead, we overwrite the beginning of the existing array.

Example:

    nums = [3,2,2,3]

After processing:

    nums = [2,2,2,3]

The important part is only:

    nums[0] = 2
    nums[1] = 2

So:

    k = 2

The remaining positions are ignored.

===============================================================================
3. THE TWO POINTERS
===============================================================================

We use two pointers:

    i = WRITE pointer
    j = READ / SCAN pointer

Their responsibilities are different.

    j -> scans every element in the original array

    i -> tells us where to write the next valid element

A useful mental model:

        j = READ
        i = WRITE

Example:

    nums = [3,2,2,3]
            ^
            j

Whenever nums[j] is NOT equal to val, we copy it to nums[i].

===============================================================================
4. CORE LOGIC
===============================================================================

For every nums[j]:

    If nums[j] == val:

        Ignore it.

    If nums[j] != val:

        nums[i] = nums[j]
        i++

At the end:

    i = number of elements that are NOT equal to val

So:

    return i;

This is the cleanest version of the algorithm.

===============================================================================
5. DRY RUN
===============================================================================

Input:

    nums = [3,2,2,3]
    val = 3

Initial:

    i = 0
    j = 0

    [3,2,2,3]
     ^
     i,j

--------------------------------------------------
j = 0

nums[j] = 3

3 == val

So we ignore it.

    i = 0
    j = 1

--------------------------------------------------
j = 1

nums[j] = 2

2 != 3

Keep it.

Write:

    nums[i] = nums[j]

    nums[0] = nums[1]

Array becomes:

    [2,2,2,3]

Then:

    i++

    i = 1
    j = 2

--------------------------------------------------
j = 2

nums[j] = 2

2 != 3

Keep it.

Write:

    nums[1] = nums[2]

Array remains:

    [2,2,2,3]

Then:

    i = 2
    j = 3

--------------------------------------------------
j = 3

nums[j] = 3

3 == 3

Ignore it.

    i = 2
    j = 4

Loop ends.

Therefore:

    k = i
      = 2

First k elements:

    [2,2]

Done.

===============================================================================
6. WHY DOES i REPRESENT THE ANSWER?
===============================================================================

This is slightly different from Problem 26.

In Problem 26:

    i = index of the last unique element

Therefore:

    answer = i + 1

Here:

    i = NUMBER OF VALID ELEMENTS WRITTEN

Every time we find an element that is not val:

    nums[i] = nums[j]
    i++

So if we wrote 5 valid elements:

    i = 5

Therefore:

    answer = i

NOT:

    i + 1

This distinction is very important.

===============================================================================
7. YOUR SUBMITTED CODE
===============================================================================

The code in the screenshot is:

    int i = 0, j = 0;

    while (j < nums.length) {

        if (nums[j] != val) {
            nums[i] = nums[j];
            i++;
        }

        j++;
    }

    return i--;

This solution was ACCEPTED.

The main algorithm is correct.

However, there is one small code-quality issue:

    return i--;

The post-decrement does NOT provide any useful benefit here.

Because Java evaluates the value of i first and then decrements the local
variable, the returned value is the current value of i.

For example:

    i = 2

    return i--;

returns:

    2

and then decrements the local variable to 1.

But the method is ending, so that decrement is completely unnecessary.

Prefer:

    return i;

This is clearer and communicates the intent directly.

===============================================================================
8. CLEAN VERSION OF YOUR SOLUTION
===============================================================================

    public int removeElement(int[] nums, int val) {

        int i = 0;
        int j = 0;

        while (j < nums.length) {

            if (nums[j] != val) {
                nums[i] = nums[j];
                i++;
            }

            j++;
        }

        return i;
    }

This is the version I would keep in your notes/repository.

===============================================================================
9. WHY CAN WE OVERWRITE nums[i]?
===============================================================================

This is one of the most important ideas in the problem.

Suppose:

    nums = [3,2,2,3]
    val = 3

At j = 1:

    nums[j] = 2

We know 2 is valid.

So we can safely write:

    nums[i] = nums[j]

which means:

    nums[0] = nums[1]

giving:

    [2,2,2,3]

We do not care that the old value at nums[0] was 3.

Why?

Because the problem only checks the first k elements.

The overwritten value was already invalid because it was equal to val.

===============================================================================
10. THIS IS A "COMPACTION" PROBLEM
===============================================================================

A very useful way to recognize this pattern is:

    Keep valid elements
    +
    discard invalid elements
    +
    modify the array in-place

This is not really a "delete" operation.

We are actually:

    SCANNING
        ->
    FILTERING
        ->
    COMPACTING

Example:

    Original:

    [3,2,2,3,4,3,5]

    Remove:

    3

    Valid values:

    [2,2,4,5]

We compact them toward the beginning:

    [2,2,4,5, ...ignored...]

===============================================================================
11. GENERAL SLOW + FAST TEMPLATE
===============================================================================

This is the reusable template:

    int i = 0;

    for (int j = 0; j < nums.length; j++) {

        if (condition) {

            nums[i] = nums[j];
            i++;
        }
    }

    return i;

Think:

    j -> looks at everything

    i -> writes only what we want to keep

This pattern is extremely reusable.

===============================================================================
12. COMPARISON WITH PROBLEM 26
===============================================================================

Problem 26:
    Remove Duplicates from Sorted Array

Problem 27:
    Remove Element

Both use:

    SLOW + FAST

But the condition is different.

--------------------------------------------------

PROBLEM 26:

    if (nums[i] != nums[j]) {
        nums[++i] = nums[j];
    }

Meaning:

    "Is this a NEW unique value?"

--------------------------------------------------

PROBLEM 27:

    if (nums[j] != val) {
        nums[i] = nums[j];
        i++;
    }

Meaning:

    "Is this value VALID / NOT the value we want to remove?"

--------------------------------------------------

The deeper pattern is:

    READ -> CHECK -> WRITE

The exact condition changes depending on the problem.

===============================================================================
13. IMPORTANT DIFFERENCE FROM PROBLEM 26
===============================================================================

Problem 26 requires:

    SORTED ARRAY

Problem 27 does NOT.

Why?

Because Problem 27 doesn't need to know whether equal values are adjacent.

We simply ask:

    nums[j] != val ?

If yes:

    keep it

If no:

    ignore it

Therefore:

    [3,2,7,3,5,2,3]

works perfectly.

We don't need sorting.

===============================================================================
14. ORDER DOES NOT NEED TO BE PRESERVED
===============================================================================

The problem says:

    "The order of the elements may be changed."

Our solution actually preserves the relative order of the elements we keep.

For example:

    [3,5,2,3,7]
    val = 3

Our solution gives:

    [5,2,7,...]

The order:

    5 -> 2 -> 7

is preserved.

That is completely valid.

But the problem allows us to change the order, meaning there is another
possible two-pointer approach.

===============================================================================
15. ALTERNATIVE: LEFT + RIGHT TWO POINTERS
===============================================================================

Because the problem allows the order to change, we can use:

    left = 0
    right = nums.length - 1

When:

    nums[left] == val

we can replace it with nums[right], then decrease right.

Example:

    [3,2,2,3]
     L       R

nums[left] == val

Replace:

    nums[left] = nums[right]

Array becomes conceptually:

    [3,2,2,3]

Then:

    right--

Now check left again.

This approach can avoid writing every valid element and can be useful when
the problem explicitly allows order changes.

However, the write/read approach is usually simpler and naturally preserves
order.

===============================================================================
16. TWO VALID APPROACHES
===============================================================================

APPROACH A: WRITE + READ

    i = write
    j = read

Condition:

    if nums[j] != val:
        nums[i] = nums[j]
        i++

Complexity:

    Time:  O(n)
    Space: O(1)

Advantages:

    - Very simple
    - Preserves relative order
    - Easy to reason about
    - Excellent general filtering template

--------------------------------------------------

APPROACH B: LEFT + RIGHT

    left = 0
    right = n - 1

If:

    nums[left] == val

replace it with:

    nums[right]

then:

    right--

Otherwise:

    left++

Complexity:

    Time:  O(n)
    Space: O(1)

Advantages:

    - Exploits the fact that order does not matter
    - Can reduce unnecessary writes

Disadvantage:

    - Slightly more complicated
    - Must be careful when replacing and checking the same left position

===============================================================================
17. WHICH APPROACH SHOULD YOU CHOOSE?
===============================================================================

If the problem says:

    "relative order should be preserved"

Choose:

    WRITE + READ

If the problem says:

    "order may be changed"

Both can work.

For this problem, I would generally choose:

    WRITE + READ

because it is simpler and less error-prone.

If an interviewer specifically asks:

    "Can you exploit the fact that order doesn't matter?"

Then discuss the LEFT + RIGHT version.

===============================================================================
18. BRUTE FORCE APPROACH
===============================================================================

A naive approach would physically remove every occurrence of val.

For example:

    [3,2,2,3]

Remove first 3 and shift:

    [2,2,3]

Then remove the remaining 3:

    [2,2]

The shifting can cost O(n) each time.

Worst-case:

    O(n^2)

This is unnecessary.

The two-pointer compaction approach performs one scan:

    O(n)

===============================================================================
19. HASHSET / EXTRA ARRAY APPROACH
===============================================================================

We could create another array and copy every value that is not val.

Example:

    result = []

For each nums[j]:

    if nums[j] != val:
        add nums[j]

This is easy, but violates the spirit of the in-place requirement.

Complexity:

    Time:  O(n)
    Space: O(n)

Our two-pointer approach:

    Time:  O(n)
    Space: O(1)

So the in-place solution is preferable.

===============================================================================
20. COMPLEXITY
===============================================================================

Let:

    n = nums.length

WRITE + READ TWO POINTERS:

    Time:
        O(n)

    Space:
        O(1)

Why O(n)?

The read pointer j moves from:

    0 -> n - 1

exactly once.

The write pointer i only moves forward.

No nested loop.

No extra data structure.

Therefore:

    O(n) time
    O(1) extra space

===============================================================================
21. EDGE CASES
===============================================================================

CASE 1: Empty array

    nums = []
    val = 3

No elements exist.

Answer:

    k = 0

--------------------------------------------------

CASE 2: No occurrence of val

    nums = [1,2,4]
    val = 3

Everything is valid.

Answer:

    k = 3

--------------------------------------------------

CASE 3: Every element equals val

    nums = [3,3,3]
    val = 3

Nothing is kept.

Answer:

    k = 0

--------------------------------------------------

CASE 4: Only one element

    nums = [5]
    val = 5

Answer:

    k = 0

--------------------------------------------------

CASE 5: Only one element and it is valid

    nums = [5]
    val = 3

Answer:

    k = 1

--------------------------------------------------

CASE 6: val appears at the beginning

    nums = [3,3,2,4]
    val = 3

Result prefix:

    [2,4]

k = 2

--------------------------------------------------

CASE 7: val appears at the end

    nums = [2,4,3,3]
    val = 3

Result prefix:

    [2,4]

k = 2

--------------------------------------------------

CASE 8: val appears everywhere

    nums = [7,7,7,7]
    val = 7

Answer:

    k = 0

===============================================================================
22. COMMON MISTAKES
===============================================================================

MISTAKE 1:
    Returning i + 1.

Wrong for this implementation.

Here:

    i = number of valid elements

So:

    return i;

--------------------------------------------------

MISTAKE 2:
    Incrementing i even when nums[j] == val.

Wrong:

    if (nums[j] != val) {
        nums[i] = nums[j];
    }

    i++;

That would count invalid values too.

The increment must happen only when we keep the element.

--------------------------------------------------

MISTAKE 3:
    Using nums[i] in the condition instead of nums[j].

The read pointer is j.

We need:

    if (nums[j] != val)

because j tells us what element we are currently examining.

--------------------------------------------------

MISTAKE 4:
    Creating a second array.

The problem asks for in-place modification.

--------------------------------------------------

MISTAKE 5:
    Physically deleting elements.

Java arrays cannot be resized this way.

Overwrite the beginning and return k.

--------------------------------------------------

MISTAKE 6:
    Using return i--;

The result happens to be correct because post-decrement returns the old
value, but the decrement itself is useless.

Prefer:

    return i;

===============================================================================
23. PATTERN RECOGNITION
===============================================================================

When you see:

    "remove all occurrences of X"
        +
    "in-place"
        +
    "return number of remaining elements"

Think:

    SLOW + FAST

Mental translation:

    "I need to keep some elements and discard others."

Then ask:

    What is the condition for an element to be kept?

Here:

    nums[j] != val

Therefore:

    if (nums[j] != val) {
        nums[i] = nums[j];
        i++;
    }

===============================================================================
24. RECOGNITION CHEAT SHEET
===============================================================================

SORTED ARRAY
+
REMOVE DUPLICATES
+
IN-PLACE

        ->
    SLOW + FAST
    Problem 26


ARRAY
+
REMOVE A SPECIFIC VALUE
+
IN-PLACE

        ->
    SLOW + FAST
    Problem 27


ARRAY
+
MOVE ZEROES
+
IN-PLACE

        ->
    SLOW + FAST


ARRAY
+
FILTER ELEMENTS BASED ON CONDITION
+
IN-PLACE

        ->
    SLOW + FAST


PAIR SUM
+
SORTED ARRAY

        ->
    LEFT + RIGHT


PALINDROME

        ->
    LEFT + RIGHT


TWO SORTED ARRAYS

        ->
    TWO POINTERS
    (one pointer for each array)

===============================================================================
25. THE BIG IDEA
===============================================================================

This problem teaches a more general pattern than just "remove element."

The pattern is:

                READ
                  |
                  v
             CHECK VALUE
                  |
          +-------+-------+
          |               |
       INVALID           VALID
          |               |
        IGNORE          WRITE
                          |
                          v
                       i++

The read pointer always moves:

    j++

The write pointer moves only when a valid element is found:

    i++

This is why it is often called:

    SLOW + FAST

or:

    WRITE + READ

or:

    FILTER + COMPACT

These are different names for essentially the same idea.

===============================================================================
26. INTERVIEW EXPLANATION
===============================================================================

A concise explanation:

"I use two pointers. The fast pointer j scans every element, while the slow
pointer i tracks the next position where a valid element should be written.
Whenever nums[j] is not equal to val, I copy it to nums[i] and increment i.
At the end, i represents the number of elements remaining. The algorithm
takes O(n) time and O(1) extra space."

===============================================================================
27. QUICK COMPARISON: PROBLEM 26 VS PROBLEM 27
===============================================================================

+----------------------+----------------------------+--------------------------+
|                      | Problem 26                 | Problem 27              |
+----------------------+----------------------------+--------------------------+
| Goal                 | Remove duplicates          | Remove specific value   |
| Input sorted?        | YES                        | Not required             |
| Pointer style        | Slow + Fast                | Write + Read             |
| Keep condition       | New unique value           | nums[j] != val           |
| Answer                | i + 1                      | i                        |
| Time                 | O(n)                       | O(n)                     |
| Extra space          | O(1)                       | O(1)                     |
+----------------------+----------------------------+--------------------------+

The most important difference:

    Problem 26:
        i = index

    Problem 27:
        i = count

This is why the return statements differ.

===============================================================================
28. FINAL JAVA CODE
===============================================================================
*/

class RemoveElement {

    public int removeElement(int[] nums, int val) {

        int i = 0;  // write pointer
        int j = 0;  // read pointer

        while (j < nums.length) {

            if (nums[j] != val) {
                nums[i] = nums[j];
                i++;
            }

            j++;
        }

        return i;
    }
}
