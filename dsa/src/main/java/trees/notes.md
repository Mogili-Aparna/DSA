1.What should this node return?
   ↓

DFS problems

(Max Depth, Diameter, Balanced)

--------------------------------

2. Need sorted order?
   ↓

Inorder Traversal

--------------------------------

3. Need closest/floor/ceil?
   ↓

Candidate Tracking

--------------------------------

4. Can eliminate subtree?
   ↓

Pruning

--------------------------------

5. Frequent kth/rank queries?
   ↓

Augmentation

--------------------------------

6. Two roots given?
   ↓

Simultaneous DFS

Term	        Meaning
===========================
Root	        Topmost node (A)
Parent	        Immediate predecessor in the tree
Children	    Nodes directly below a parent
Leaf	        Node with zero children
Siblings	    Nodes sharing the same parent
Ancestor	    Any node along the path towards the root
Descendant	    Any node below a particular node
Depth	        Number of edges from root to node(upwards)
Height	        Longest downward path to a leaf(downwards)
Subtree size	Number of nodes in that subtree
Level	        Usually depth + 1 when root is level 1

Tree Types
============
Skewed Binary Trees - every node has only one child.
Left-skewed tree    - Every node has only a left child.
Right-skewed tree   - Every node has only a right child.
Skewed tree         - A tree where every non-leaf node has exactly one child, regardless of whether that child is on the left or right.
> A skewed tree behaves much like a linked list.

Binary Tree             - every node can have at most two children
                            (A node can have zero, one or two children.)
Full Binary Tree        - Every node has either zero or two children.
                            No node has exactly one child.
Complete Binary Tree    - A binary tree where:
                            Every level except possibly the last is completely filled.
                            The last level is filled from left to right without gaps.
Strict Binary Tree      - Also called a proper binary tree.
                            Every node has either exactly two children or zero children.
                            (No node has exactly one child.)
Perfect Binary Tree     - Every internal node has exactly two children.
                          Every leaf is at the same level.
                          Every perfect binary tree is both full and complete.
Binary Search Tree (BST)- A binary tree with an ordering property:
                                All values in the left subtree are smaller than the node.
                                All values in the right subtree are greater than the node.


                            




