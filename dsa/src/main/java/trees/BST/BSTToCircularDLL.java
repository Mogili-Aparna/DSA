package trees.BST;

import trees.TreeNode;
/*
# **BST to Circular Doubly Linked List using Morris Traversal**

**Problem:** Convert a Binary Search Tree into a Circular Doubly Linked List in sorted order.

### **Requirements**

1. Reuse the existing BST nodes. Do not create new nodes.
2. `left` represents the previous node.
3. `right` represents the next node.
4. The DLL must be circular:
   - Head's `left` points to tail.
   - Tail's `right` points to head.
5. Use O(1) auxiliary space.
6. Target O(n) time complexity.

## **1. Core idea**

We combine two techniques:

**Technique 1: Morris Inorder Traversal**

- Performs inorder traversal without recursion or an explicit stack.
- Uses temporary threads to return to parent nodes.
- Temporarily modifies tree pointers and restores those threads during traversal.

**Technique 2: Doubly Linked List construction**

Maintain two pointers:

| Pointer | Purpose                                     |
| ------- | ------------------------------------------- |
| `head`  | Stores the first (smallest) node of the DLL |
| `prev`  | Stores the previously visited node          |

Since this is a BST, inorder traversal naturally visits nodes in ascending order.

Therefore, we don't need to sort anything or compare values to update `head`.

## **2. Algorithm — step by step**

### **Step 1: Initialize pointers**

If the root is null, return null.

Otherwise initialize:

```
TreeNode head = null;
TreeNode curr = root;
TreeNode prev = null;
```

- `curr` traverses the BST.
- `head` remembers the smallest node.
- `prev` remembers the last node processed in inorder sequence.

### **Step 2: Continue while current is not null**

```
while (curr != null)
```

At each iteration, there are two main cases.

### **Case 1: Current node has no left child**

Condition:

```
if (curr.left == null)
```

In inorder traversal, if there is no left subtree, the current node is ready to be visited.

**A. If this is the first visited node:**

`prev` will be null.

```
head = curr;
```

This establishes the head of our DLL.

**B. If this is not the first node:**

Connect the previous node and current node in both directions.

```
prev.right = curr;
curr.left = prev;
```

**C. Update previous and move right:**

```
prev = curr;
curr = curr.right;
```

Why move right?

Because inorder traversal follows:

`Left → Root → Right`

The current node has already been visited, so we proceed to its right subtree.

### **Case 2: Current node has a left child**

Condition:

```
curr.left != null
```

We cannot immediately visit the current node because its entire left subtree must be processed first.

We use Morris Traversal to find a way back.

**Step 2.1: Find the inorder predecessor**

The inorder predecessor is the rightmost node in the current node's left subtree.

```
TreeNode rightMost = curr.left;

while (rightMost.right != null &&
       rightMost.right != curr) {
    rightMost = rightMost.right;
}
```

Why the rightmost node?

Because in inorder traversal, the rightmost node of the left subtree is the node immediately preceding the current node.

For example:

                 4
               /  \
              2    6
             / \  / \
            1   3 5  7

For current node `4`, its predecessor is `3`.

**Step 2.2: Check whether a temporary thread already exists**

There are two possibilities.

**Possibility A: No thread exists**

```
if (rightMost.right == null)
```

Create a temporary thread from the predecessor to the current node.

```
rightMost.right = curr;
curr = curr.left;
```

Why?

- The temporary link helps us return to the current node after completing its left subtree.
- Move left to continue inorder traversal.
- Do not visit the current node yet.

Example:

`3.right = 4`

**Possibility B: Thread already exists**

```
else
```

This means we have completed the left subtree and returned to the current node.

Remove the temporary thread:

```
rightMost.right = null;
```

Now the current node is ready to be visited.

Apply the same DLL linking logic as Case 1.

If `prev == null`:

```
head = curr;
```

Otherwise:

```
prev.right = curr;
curr.left = prev;
```

Update pointers and move right:

```
prev = curr;
curr = curr.right;
```

**Important:** DLL linking must happen in both situations where a node is visited:

1. `curr.left == null`.
2. When we return to a node and remove its temporary thread.

This is essential to get the complete inorder sequence into the DLL.

## **3. Step 3: Close the DLL into a circular DLL**

After the Morris traversal finishes:

- `head` points to the smallest node.
- `prev` points to the largest node (tail).

Connect the two ends:

```
prev.right = head;
head.left = prev;
```

Now the DLL is circular.

For a single-node tree, both `head` and `prev` refer to the same node, so these assignments correctly make that node point to itself in both directions.

## **4. Complete flow at a glance**

**Initialize head, prev and curr**

**Is curr.left null?**

Yes

Visit curr.

Link prev and curr.

Update prev.

Move right.

No

Find rightmost node in left subtree.

Thread exists?

- No: create thread, move left.
- Yes: remove thread, visit curr, link DLL, move right.

Repeat until curr is null.

**Close the circular DLL**

`prev.right = head`

`head.left = prev`

## **5. Dry run**

Consider this BST:

                4
               /  \
              2    6
             / \  / \
            1   3 5  7
Inorder sequence:

`1 → 2 → 3 → 4 → 5 → 6 → 7`

The DLL linking happens as follows:

| Visited node | Action                         |
| ------------ | ------------------------------ |
| 1            | First node: head = 1, prev = 1 |
| 2            | Connect 1 ⇄ 2                  |
| 3            | Connect 2 ⇄ 3                  |
| 4            | Connect 3 ⇄ 4                  |
| 5            | Connect 4 ⇄ 5                  |
| 6            | Connect 5 ⇄ 6                  |
| 7            | Connect 6 ⇄ 7                  |

Finally:

- `7.right = 1`
- `1.left = 7`

Result:

## **Final Circular DLL**

**1**

**2**

**3**

**4**

**5**

**6**

**7**

Tail: 7Head: 1

7.right → 1 and 1.left → 7

## **6. Time and space complexity**

# **O(n)**

**Time complexity**

# **O(1)**

**Auxiliary space**

**Why O(n) time?**

- Every node is visited once for DLL linking.
- Temporary threads are created at most once and removed at most once per relevant predecessor.
- Although finding an individual predecessor can take multiple pointer movements, the total predecessor-search movements across the traversal are O(n).
- Therefore, total traversal time is O(n).

**Why O(1) auxiliary space?**

- No recursion.
- No explicit stack or queue.
- No new tree nodes.
- Only a constant number of references are maintained: `curr`, `prev`, `head`, and `rightMost`.

The resulting DLL itself uses the existing nodes, so it is not additional auxiliary storage.

## **7. Important points to remember during revision**

1. BST inorder traversal gives sorted order.
2. Morris Traversal uses temporary threads instead of a stack.
3. Predecessor = rightmost node in the left subtree.
4. If predecessor's right is null, create a thread and move left.
5. If predecessor's right points to current, remove the thread and visit current.
6. Every visited node must be linked to `prev`.
7. The first visited node becomes `head`.
8. At the end, connect tail and head to close the circle.

*/
public class BSTToCircularDLL {

    static TreeNode convertToCircularDLL(TreeNode root) {
        // If the BST is empty, return null.
        if(root == null) return null;

        // head: stores the first (smallest) node of the DLL.
        // curr: used to traverse the BST using Morris Traversal.
        // prev: stores the previously visited node in inorder sequence.
        TreeNode head = null;
        TreeNode curr = root;
        TreeNode prev = null;

        // Continue until all nodes have been visited.
        while(curr != null){

            // CASE 1: Current node has no left child.
            // It is ready to be visited in inorder traversal.
            if(curr.left == null){

                // First node visited becomes the head of the DLL.
                if(prev == null){
                    head = curr;
                }
                else{
                    // Connect previous and current nodes in both directions.
                    // prev -> current (next)
                    // current -> prev (previous)
                    prev.right = curr;
                    curr.left = prev;
                }

                // Move prev forward to the current node.
                prev = curr;

                // Move to the right subtree.
                curr = curr.right;
            }

            // CASE 2: Current node has a left child.
            else {

                // Find the inorder predecessor:
                // the rightmost node in the current node's left subtree.
                TreeNode rightMost = curr.left;

                // Continue moving right until:
                // 1. We reach a node whose right is null, OR
                // 2. We find an existing temporary thread pointing to curr.
                while(rightMost.right != null &&
                        rightMost.right != curr){
                    rightMost = rightMost.right;
                }

                // CASE 2A: No temporary thread exists yet.
                if(rightMost.right == null){

                    // Create a temporary thread from predecessor to curr.
                    // This allows us to return to curr after completing
                    // its left subtree, without using a stack or recursion.
                    rightMost.right = curr;

                    // Move left to process the left subtree first.
                    curr = curr.left;
                }

                // CASE 2B: Temporary thread already exists.
                else {

                    // Left subtree is completely processed.
                    // Remove the temporary thread to restore the tree link.
                    rightMost.right = null;

                    // Current node is now ready to be visited.
                    // First visited node becomes the DLL head.
                    if(prev == null){
                        head = curr;
                    }
                    else{
                        // Connect previous and current nodes in both directions.
                        prev.right = curr;
                        curr.left = prev;
                    }

                    // Update previous node after visiting current.
                    prev = curr;

                    // Continue with the right subtree.
                    curr = curr.right;
                }
            }
        }

        // Morris traversal is complete.
        // head points to the smallest node.
        // prev points to the largest node (tail).

        // Connect tail's next to head.
        prev.right = head;

        // Connect head's previous to tail.
        // This makes the DLL circular.
        head.left = prev;

        return head;
    }

    static void printCircularDLL(TreeNode head) {
        if (head == null) {
            System.out.println("Empty list");
            return;
        }

        TreeNode current = head;

        // Use do-while because we must print the head before checking
        // whether we have completed one full circular traversal.
        do {
            System.out.print(current.val + " ");
            current = current.right;
        } while (current != head);

        System.out.println();
    }

    static void test(String name, TreeNode root) {
        System.out.println("\n" + name);

        TreeNode head = convertToCircularDLL(root);

        System.out.print("Circular DLL: ");
        printCircularDLL(head);

        if (head != null) {
            // head.left should point to the tail.
            System.out.println("Head.prev: " + head.left.val);

            // Tail.right should point back to head.
            System.out.println("Tail.next: " + head.left.right.val);
        }

        System.out.println("-------------------------");
    }

    static TreeNode sampleTree() {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        root.right.left = new TreeNode(5);
        root.right.right = new TreeNode(7);
        return root;
    }

    static void main() {
        test("Balanced BST", sampleTree());
        test("Single node", new TreeNode(10));
        test("Empty tree", null);

        TreeNode right_skewed = new TreeNode(1);
        right_skewed.right = new TreeNode(2);
        right_skewed.right.right = new TreeNode(3);
        test("Right-skewed BST", right_skewed);

        TreeNode left_skewed = new TreeNode(3);
        left_skewed.left = new TreeNode(2);
        left_skewed.left.left = new TreeNode(1);
        test("left-skewed BST", left_skewed);

        TreeNode two_node = new TreeNode(1);
        two_node.right = new TreeNode(2);
        test("two_node BST", two_node);
    }
}
/*

**Complexity:**
- Time: O(n)
- Auxiliary space: O(1)
- Reuses existing BST nodes; no new DLL nodes are created.
*/