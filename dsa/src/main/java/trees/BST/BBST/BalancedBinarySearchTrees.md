- Balanced Binary Trees are self-balancing binary search trees.
- These Trees will adjust itself in order to maintain low(logarithmic) 
height allowing for faster operations such as insertions and deletions.


BST Time Complexity
----------------
operation   Average     Worst
-------------------------------
insert      O(logn)     O(n)
delete      O(logn)     O(n)
search      O(logn)     O(n)

> Worst Case : in case of skew trees, the time complexity for BSTs is still O(n).
> (all inputs can be provided in sequence increasing numbers or decreasing number)

> To avoid this linear complexity, we invented BBST, in worst case all operations have logarithm complexity

BBST Time Complexity
----------------
operation   Average     Worst
-------------------------------
insert      O(logn)     O(logn)
delete      O(logn)     O(logn)
search      O(logn)     O(logn)

All Balanced Trees keep themselves balanced with the help of a concept called 'Tree Rotations'.

The Secret ingredient of most BBST algorithms is clever usage of a tree invariant and tree rotations.
A Tree invariant is  a property/rule you impose on your tree that it must meet after every operation.
For Example for BST, the invariant is left subtree values < root > Right Subtree(without duplicates).
To ensure that the invariant is always satisfied a series of tree rotations are applied.

Suppose our invariant is not satisfied and to fix it we need to do a write rotation about node A
Assuming node A has a left child B we can perform right rotation to put B 
where note A was and push node A down to become B's right child. 

        A                                            B
       / \                                          / \
      B   C   ----------Right Rotation------>      D   A
     / \      <---------Left Rotation--------         / \
    D   E                                            E   C

Why?
A transformation like this is totally legitimate since we're
not breaking the binary search tree invariant in any way.
If you inspect the left tree you'll discover that in terms of ordering 
and placement node D < B < E < A < C.Then you inspect the right tree,
it also satisfies this condition.

all BBSTs are BSTs meaning that the binary search tree invariant holds.
So for every node and the values in the left subtree are less than the value of and 
the values in the right subtree are all greater than the value of the node.

So in this sense it doesn't matter what the tree structure itself looks like.

All that fundamentally matters is that the binary search tree invariant holds.

This means we are free to shuffle, transform or even rotate the values and nodes in our tree 
as we please as long as the binary search tree invariant remains satisfied.

Implementation Of Right Rotation:
        
        p                                            P
        |                                            |
        A                                            B
       / \                                          / \
      B   C   ----------Right Rotation------>      D   A
     / \                                              / \
    D   E                                            E   C
```java
//Assuming P is the parent of A(p is null for root node) and isLeft= P.left == A
public void RightRotation(TreeNode A, TreeNode B,TreeNode P,boolean isLeft){
    A.left  = B.right;
    B.right = A;
    if(p!=null && isLeft){
        p.left = B;
    }
    else(p!=null){
        p.right = B;
    }
    return B;
}
```
Implementation Of Left Rotation: 

        p                                            P
        |                                            |
        B                                            A
       / \                                          / \
      D   A   ----------Left Rotation------>       B   C
         / \                                      / \
        E   C                                    D   E

```java
//Assuming P is the parent of A(p is null for root node) and isLeft= P.left == B
public TreeNode LeftRotation(TreeNode A, TreeNode B,TreeNode P,boolean isLeft){
    B.right  = A.left;
    A.left = B;
    if(p!=null && isLeft){
        p.left = A;
    }
    else(p!=null){
        p.right = A;
    }
    return B;
}
```

In Some BBSTs , (such as Red Black Trees) we store a reverse pointer to the parent node also along with 
left and right pointers.in such BBSTs, instead of 3 pointer movement shown above we have to make 6
pointer movements to rotate

         p                                              P
        ||                                             ||
        A                                              B
      // \\                                          // \\
      B   C   ----------Right Rotation------>        D   A
    // \\     <---------Left Rotation--------          // \\
    D   E                                              E   C

so basically every link is Doubly link (back and forth)
```java
//Assuming P is the parent of A(p is null for root node) and isLeft= P.left == A
public void RightRotation(TreeNode A, TreeNode B,TreeNode P,boolean isLeft){
    A.left  = B.right;
    if(B.right!=null)
        B.right.parent = A;
    B.right = A;
    A.parent =B;
    if(P!=null) {
        if(isLeft){
            P.left = B;
        }else(P != null){
            P.right = B;
        }
        B.parent = P;
    }
    return B;
}
//Assuming P is the parent of A(p is null for root node) and isLeft= P.left == B
public void LeftRotation(TreeNode A, TreeNode B,TreeNode P,boolean isLeft){
    B.right = A.left;
    if(A.left!=null)
        A.left.parent = B;
    A.left = B;
    B.parent=A;
    A.parent =B;
    if(P!=null) {
        if(isLeft){
            P.left = A;
        }else(P != null){
            P.right = A;
        }
        A.parent = P;
    }
    return A;
}
```

>Summary: BBSTs remain balanced by performing a series of left/right 
tree rotations when their invariant is not satisfied.

There are different types of BBSTs
few of them are :
1. AVL Trees (first type of BST)
2. Red - Black Trees (AVls main rival)
3. 2-3 tree
4. AA tree
5. scapegoat tree


