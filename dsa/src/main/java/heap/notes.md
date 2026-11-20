=========================================================
WHY IS THE HEIGHT OF A HEAP = O(log n)?
=========================================================

Heap is a Complete Binary Tree.

Properties:

1. All levels are completely filled,
   except possibly the last level.

2. Last level is filled from left to right.

---------------------------------------------------------

Number of nodes at each level:

Level 0 → 1 node  = 2^0
Level 1 → 2 nodes = 2^1
Level 2 → 4 nodes = 2^2
Level 3 → 8 nodes = 2^3

General Formula:

Level i contains:

2^i nodes

---------------------------------------------------------

Suppose the heap height is h.

Total nodes:

n = 1 + 2 + 4 + ... + 2^h

This is a Geometric Progression.

Using GP formula:

n = 2^(h+1) - 1

---------------------------------------------------------

Deriving h:

n + 1 = 2^(h+1)

Taking log on both sides:

log₂(n + 1) = h + 1

Therefore:

h = log₂(n + 1) - 1

Ignoring constants:

h = O(log n)

=========================================================
INTUITION
=========================================================

Every level doubles.

1
2
4
8
16
32
...

Therefore, the number of levels grows very slowly.

Example:

Nodes      Height
-------------------
1             0
3             1
7             2
15            3
31            4
63            5
1023          9
1,000,000    ~19

Even for one million nodes,
height is only around 20.

=========================================================
ANOTHER WAY TO THINK
=========================================================

Moving from leaf to root:

1,000,000
↓
500,000
↓
250,000
↓
125,000
↓
...

Question:

How many times can we divide by 2
until we reach 1?

Answer:

log₂(n)

Whenever something repeatedly:

1. Doubles every step
   OR
2. Gets divided by 2 every step

Think:

O(log n)

=========================================================
WHY INSERT IS O(log n)?
=========================================================

Insertion happens at the last position.

Then we perform:

Bubble Up / Heapify Up

Worst case:

Leaf → Root

Maximum distance traveled:

Height of heap

Therefore:

Insertion = O(log n)

=========================================================
WHY DELETE IS O(log n)?
=========================================================

Root is removed.

Last element is moved to root.

Then we perform:

Bubble Down / Heapify Down

Worst case:

Root → Leaf

Maximum distance traveled:

Height of heap

Therefore:

Deletion = O(log n)

=========================================================
INTERVIEW ANSWER
=========================================================

Heap is a Complete Binary Tree.

At level i, maximum nodes = 2^i.

Total nodes:

1 + 2 + 4 + ... + 2^h
=
2^(h+1) - 1

Therefore:

n = 2^(h+1) - 1

⇒ h = log₂(n + 1) - 1

⇒ Height = O(log n)

=========================================================
BIG IDEA
=========================================================

Binary Tree doubles every level.

Doubling and repeated division by 2
always lead to logarithmic complexity.

Examples:

- Heap Height
- Binary Search
- Balanced BST Height
- Segment Tree Height
- Number of bits in a number
- Divide and Conquer algorithms

  =========================================================
### HEAP IN JAVA
- In Java, a PriorityQueue is an extension of the Queue interface that orders its elements based on their priority, rather than their insertion order (FIFO). [1, 2, 3]
  By default, it acts as a Min-Heap (the lowest/smallest element is removed first). It can easily be configured as a Max-Heap using a custom comparator. [4, 5, 6, 7]
------------------------------
## Core Mechanics & Performance

* Internal Structure: Implemented as a balanced binary heap.
* peek(): Retrieves the highest-priority element in O(1) time.
* add() / poll(): Enqueues and dequeues elements in $O(\log n)$ time.
* Null elements: It does not allow null values. [8, 9, 10, 11, 12]

------------------------------
## 1. Basic Usage: Default Min-Heap
Elements are sorted in their natural ascending order (numbers from smallest to largest, strings alphabetically). [13, 14, 15, 16]
```java
import java.util.PriorityQueue;
public class Main {
public static void main(String[] args) {
// Creates a Min-Heap by default
PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        // Add elements in arbitrary order
        minHeap.add(15);
        minHeap.add(5);
        minHeap.add(20);
        minHeap.add(1);

        // Inspect the lowest element without removing it
        System.out.println("Highest Priority Element: " + minHeap.peek()); // Output: 1

        // Remove and return elements one by one
        while (!minHeap.isEmpty()) {
            System.out.print(minHeap.poll() + " "); 
        }
        // Output: 1 5 15 20 (sorted smallest to largest)
    }
}
```
## 2. Custom Order: Max-Heap
To reverse the priority so that the largest numbers or late-alphabet characters come out first, pass Collections.reverseOrder() to the constructor. [17]
```java
import java.util.Collections;import java.util.PriorityQueue;

PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

maxHeap.add(10);
maxHeap.add(40);
maxHeap.add(20);

System.out.println(maxHeap.poll()); // Output: 40
System.out.println(maxHeap.poll()); // Output: 20
```
## 3. Advanced Usage: Custom Objects & Lambda Comparators
When storing custom objects, you must tell the PriorityQueue how to sort them using a Lambda Expression or a Comparator. [18]
```java
import java.util.PriorityQueue;
class Student {
String name;
double gpa;

    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }
}
public class Main {
public static void main(String[] args) {
// Sort students descending by GPA (Highest GPA gets served first)
PriorityQueue<Student> studentQueue = new PriorityQueue<>(
(s1, s2) -> Double.compare(s2.gpa, s1.gpa)
);

        studentQueue.add(new Student("Alice", 3.5));
        studentQueue.add(new Student("Bob", 3.9));
        studentQueue.add(new Student("Charlie", 3.7));

        // Bob will be pulled first because he has the highest GPA
        System.out.println("Top Student: " + studentQueue.poll().name); // Output: Bob
    }
}
```
------------------------------
## Crucial Traversal Warning
If you print a PriorityQueue directly using System.out.println(pq) or loop through it using a for-each loop, the elements will not appear sorted. [19]

* The internal heap array does not guarantee strict order across all positions.
* The elements are only guaranteed to come out in sorted order when you process them sequentially using .poll(). [20, 21, 22]

------------------------------