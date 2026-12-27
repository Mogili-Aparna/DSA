Generally, **AVL trees are implemented without duplicate keys**, just like many standard BST implementations.

But there's an important distinction: AVL trees don't inherently prohibit duplicates. It's a design decision.

There are three common approaches.

### **1. Reject duplicates (My current implementation)**

```java
if (search(root, value) != null) {
    return false;
}
```

Each key appears only once.

This is common when implementing a set.

### **2. Store a frequency/count**

Instead of creating another node, maintain a count:

```java
class AVLNode {
    int data;
    int count;
    int height;
    int bf;
    AVLNode left, right;
}
```

For example, inserting `20, 20, 20, 30` gives:

```plaintext
       20 (count = 3)
                \
                 30 (count = 1)
```

This is useful when implementing a multiset.

### **3. Store duplicates consistently on one side**

For example:

- Smaller keys go left.
- Equal or larger keys go right.

This is possible, but rotations can make equal keys appear on either side of an equal-valued node. Therefore, strict left/right ordering becomes more complicated.

## **What happens in real-world systems?**

| Application        | Typical approach                               |
| ------------------ | ---------------------------------------------- |
| Set implementation | Reject duplicates                              |
| Multiset           | Store frequency                                |
| Database index     | Often use composite keys or record identifiers |
| Priority queue     | Duplicate priorities are allowed               |

For interviews, remember this distinction:

> A balanced BST can support duplicates, but the duplicate-handling policy must be 
> explicitly defined and preserved by insertion, deletion, rotations and validation.


Same principle applies to ordinary BSTs.

**BSTs can support duplicates, but they don't have to.** It depends on the implementation's policy.

Three common approaches:

1. **No duplicates:** Reject an existing key.
2. **Frequency count:** Store duplicate occurrences in the same node.
3. **Consistent placement:** Put equal values on a designated side, with care during rotations if balancing is involved.

For example, My earlier BST used:

```java
if (val <= current.val) {
    current = current.left;
}
```

So duplicates went left.

My AVL implementation rejects duplicates.

Both are valid design choices.

>**Interview takeaway:** Always clarify whether duplicates are allowed and 
how they're handled before implementing a BST or AVL tree. 