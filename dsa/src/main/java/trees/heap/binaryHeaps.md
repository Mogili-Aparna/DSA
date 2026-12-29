# Heaps --- Fundamentals

## Heap learning roadmap

Stage   Topics
  ------- -----------------------------------------------
1       Heap fundamentals and properties
2       Complete binary tree and array representation
3       Min Heap vs Max Heap
4       Heapify and Build Heap
5       Insertion
6       Deletion
7       Kth smallest in Min Heap
8       K maximum elements in Max Heap

------------------------------------------------------------------------

## 1. What is a Heap?

A **Heap is a Complete Binary Tree that follows the Heap Property.**

There are two important parts to this definition.

### A. Complete Binary Tree

A binary tree where:

-   Every level is completely filled except possibly the last.
-   The last level is filled from left to right.

Example:

``` text
          10
        /    \
       20     30
      /  \   /
     40  50 60
```

This is a complete binary tree.

But this is not:

``` text
          10
        /    \
       20     30
         \      \
          50     60
```

Nodes are not filled from left to right.

### B. Heap Property

This determines whether the tree is a Min Heap or Max Heap.

#### Min Heap

Every parent must be smaller than or equal to its children.

Example:

``` text
          10
        /    \
       30     20
      /  \
     50  40
```

#### Max Heap

Every parent must be greater than or equal to its children.

Example:

``` text
          60
        /    \
       50     40
      /  \
     20  30
```

### Important distinction

A Heap is **not a BST**.

    Property                  BST                   Heap
    ----------------------- --------------------- -------------------------
    Left child              Smaller than parent   Depends on heap type
    Right child             Greater than parent   Depends on heap type
    Left vs right subtree   Ordered               No ordering requirement
    Root                    Often not min/max     Always min/max
    Structure               Can be skewed         Always complete

For example, in a Min Heap:

``` text
          10
        /    \
       30     20
      /  \
     50  40
```

Notice that 30 is greater than 20. That's perfectly valid!

**Heap property only compares a parent with its children.**

## 2. Why do we use Heaps?

The most important benefit is accessing the minimum or maximum element
efficiently.

-   Min Heap: minimum is always at the root.
-   Max Heap: maximum is always at the root.
-   Both support efficient insertion and deletion of the root.

Common applications include:

-   Priority Queues
-   Heap Sort
-   Top K problems
-   Scheduling systems
-   Dijkstra's shortest path algorithm

## 3. Quick understanding check

Try answering these questions when revising.

### Question 1: Is this a valid Min Heap?

``` text
      10
     /  \
    30   20
```

**Answer:** Yes. Both children are greater than the root. Their order
relative to each other doesn't matter.

### Question 2: Is this a valid Max Heap?

``` text
      50
     /  \
    60   40
```

**Answer:** No.60 is greater than its parent, so the Max Heap property
is violated.

### Question 3: Can a Heap have a missing left child but a present right child?

``` text
      10
        \
         20
```

**Answer:** No.A Heap must be a complete binary tree, so the last level
must fill from left to right.

------------------------------------------------------------------------

## Key takeaways

1.  A Heap is a complete binary tree.
2.  It must satisfy either the Min Heap or Max Heap property.
3.  In a Min Heap, the root contains the minimum element.
4.  In a Max Heap, the root contains the maximum element.
5.  A Heap does not follow BST ordering between left and right subtrees.
6.  The last level of a Heap is filled from left to right.

