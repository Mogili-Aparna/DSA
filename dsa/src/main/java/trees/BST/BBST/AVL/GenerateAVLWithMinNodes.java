
package trees.BST.BBST.AVL;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
/*
For the construction:
- Time: O(N), where N is the number of generated nodes.
- Recursion stack: O(h).
- Tree storage: O(N).
For the memoized minimum-node calculation:
- Time: O(h).
- Space: O(h).
*/
/*
 * DERIVING THE MINIMUM-NODE AVL RECURRENCE
 *
 * Height convention:
 *   empty tree = -1 (0 nodes)
 *   leaf       =  0 (1 node)
 *
 * Let N(h) be the minimum number of nodes in an AVL tree of height h.
 *
 * To make the root's height h, at least one child subtree must have
 * height h-1. AVL balance permits the two child heights to differ by
 * at most 1. To minimize nodes, make the other subtree height h-2.
 *
 * Therefore:
 *       N(h) = 1 + N(h-1) + N(h-2)
 *
 * The 1 counts the root. The two remaining terms count the minimum
 * nodes in its subtrees. Their heights may be swapped; this program
 * consistently puts h-1 on the left and h-2 on the right.
 *
 * Trace:
 *   N(-1) = 0                         // empty tree
 *   N( 0) = 1                         // one leaf
 *   N( 1) = 1 + N(0) + N(-1) = 2
 *   N( 2) = 1 + N(1) + N(0)  = 4
 *   N( 3) = 1 + N(2) + N(1)  = 7
 *   N( 4) = 1 + N(3) + N(2)  = 12
 *   N( 5) = 1 + N(4) + N(3)  = 20
 *
 * Sequence for heights -1 through 5: 0, 1, 2, 4, 7, 12, 20.
 * It resembles Fibonacci, with an additional 1 for each root.
 *
 * The memoized method is top-down DP: solve smaller heights recursively
 * and cache each result so that each height is calculated only once.
 *
 * Construction follows the same recurrence:
 *   left subtree height  = h-1
 *   right subtree height = h-2
 * The counter is assigned in inorder (left, root, right), producing
 * ascending BST values.
 *
 * Complexity:
 *   memoized count: O(h) time and O(h) space
 *   construction:   O(N) time, O(h) recursion stack, O(N) tree space
 */

public class GenerateAVLWithMinNodes {

    static void main() {
        GenerateAVLWithMinNodes generator =
                new GenerateAVLWithMinNodes();

        int[] heights = {0, 1, 2, 3, 4, 5};

        for (int h : heights) {
            System.out.println("\nRequested height: " + h);

            AVLNode root = generator.generateAVL(h);
            System.out.println("Inorder traversal:");
            generator.inorder(root);
            System.out.println();
            System.out.println("Minimum No. of Node in AVL of Height " + h + " are : " + getMinNumAVL(h));
            System.out.println("\nTree structure:");
            generator.printTree(root, 0);
            System.out.println();
            generator.printTree(root);
        }
        /*
          console o/p:
            Requested height: 0
            Inorder traversal:
            1
            Minimum No. of Node in AVL of Height 0 are : 1

            Tree structure:
            1 (BF: 0)

            1 (BF: 0)

            Requested height: 1
            Inorder traversal:
            1 2
            Minimum No. of Node in AVL of Height 1 are : 2

            Tree structure:
            2 (BF: -1)
                1 (BF: 0)

            2 (BF: -1)
            1 (BF: 0)

            Requested height: 2
            Inorder traversal:
            1 2 3 4
            Minimum No. of Node in AVL of Height 2 are : 4

            Tree structure:
                4 (BF: 0)
            3 (BF: -1)
                2 (BF: -1)
                    1 (BF: 0)

            3 (BF: -1)
            2 (BF: -1) 4 (BF: 0)
            1 (BF: 0)

            Requested height: 3
            Inorder traversal:
            1 2 3 4 5 6 7
            Minimum No. of Node in AVL of Height 3 are : 7

            Tree structure:
                7 (BF: -1)
                    6 (BF: 0)
            5 (BF: -1)
                    4 (BF: 0)
                3 (BF: -1)
                    2 (BF: -1)
                        1 (BF: 0)

            5 (BF: -1)
            3 (BF: -1) 7 (BF: -1)
            2 (BF: -1) 4 (BF: 0) 6 (BF: 0)
            1 (BF: 0)

            Requested height: 4
            Inorder traversal:
            1 2 3 4 5 6 7 8 9 10 11 12
            Minimum No. of Node in AVL of Height 4 are : 12

            Tree structure:
                    12 (BF: 0)
                11 (BF: -1)
                    10 (BF: -1)
                        9 (BF: 0)
            8 (BF: -1)
                    7 (BF: -1)
                        6 (BF: 0)
                5 (BF: -1)
                        4 (BF: 0)
                    3 (BF: -1)
                        2 (BF: -1)
                            1 (BF: 0)

            8 (BF: -1)
            5 (BF: -1) 11 (BF: -1)
            3 (BF: -1) 7 (BF: -1) 10 (BF: -1) 12 (BF: 0)
            2 (BF: -1) 4 (BF: 0) 6 (BF: 0) 9 (BF: 0)
            1 (BF: 0)

            Requested height: 5
            Inorder traversal:
            1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20
            Minimum No. of Node in AVL of Height 5 are : 20

            Tree structure:
                    20 (BF: -1)
                        19 (BF: 0)
                18 (BF: -1)
                        17 (BF: 0)
                    16 (BF: -1)
                        15 (BF: -1)
                            14 (BF: 0)
            13 (BF: -1)
                        12 (BF: 0)
                    11 (BF: -1)
                        10 (BF: -1)
                            9 (BF: 0)
                8 (BF: -1)
                        7 (BF: -1)
                            6 (BF: 0)
                    5 (BF: -1)
                            4 (BF: 0)
                        3 (BF: -1)
                            2 (BF: -1)
                                1 (BF: 0)

            13 (BF: -1)
            8 (BF: -1) 18 (BF: -1)
            5 (BF: -1) 11 (BF: -1) 16 (BF: -1) 20 (BF: -1)
            3 (BF: -1) 7 (BF: -1) 10 (BF: -1) 12 (BF: 0) 15 (BF: -1) 17 (BF: 0) 19 (BF: 0)
            2 (BF: -1) 4 (BF: 0) 6 (BF: 0) 9 (BF: 0) 14 (BF: 0)
            1 (BF: 0)

        */
    }

    // Returns the minimum number of nodes required for an AVL tree of this height.
    private static int getMinNumAVL(int height) {
        if (height < 0) {
            throw new IllegalArgumentException("Height cannot be negative");
        }

        // Memo table with the two base cases:
        // N(-1) = 0 for an empty tree; N(0) = 1 for a leaf.
        HashMap<Integer, Integer> mem = new HashMap<>();
        mem.put(-1, 0);
        mem.put(0, 1);

        return getMinNumAVL(height, mem);
    }

    // Top-down DP (memoization).
    private static int getMinNumAVL(int height, HashMap<Integer, Integer> mem) {

        // Reuse a result if this height has already been calculated.
        if (mem.containsKey(height)) {
            return mem.get(height);
        }

        // One root + minimum nodes in subtrees of heights h-1 and h-2.
        int minNoOfNodes = 1
                + getMinNumAVL(height - 1, mem)
                + getMinNumAVL(height - 2, mem);

        // Cache the result to avoid recalculating this height.
        mem.put(height, minNoOfNodes);
        return minNoOfNodes;
    }

    public AVLNode generateAVL(int height) {
        if (height < 0) {
            throw new IllegalArgumentException("Height cannot be negative");
        }

        // Shared mutable counter: values are assigned in inorder, starting at 1.
        return construct(height, new int[]{1});
    }

    private AVLNode construct(int height, int[] counter) {

        // Height -1 represents an empty subtree.
        if (height == -1) {
            return null;
        }

        AVLNode newNode;

        if (height == 0) {
            // Base case: create a leaf and assign the next inorder value.
            newNode = new AVLNode(counter[0]);
            counter[0]++;
        } else {
            // Build the taller left subtree (height h-1) first.
            // Its nodes receive the earlier inorder values.
            newNode = new AVLNode(-1); // Temporary value; assigned after the left subtree.
            newNode.left = construct(height - 1, counter);

            // Inorder visit of the current root: assign and increment the counter.
            newNode.data = counter[0];
            counter[0]++;

            // Build the shorter right subtree (height h-2).
            newNode.right = construct(height - 2, counter);
        }

        // Children are ready, so their heights can be used to update this node.
        update(newNode);
        return newNode;
    }

    // Store height and BF using the convention BF = height(right) - height(left).
    private void update(AVLNode node) {
        if (node == null) {
            return;
        }

        // An absent child has height -1; a leaf therefore has height 0.
        int lh = node.left != null ? node.left.height : -1;
        int rh = node.right != null ? node.right.height : -1;

        node.height = Math.max(lh, rh) + 1;
        node.bf = rh - lh;
    }


    // Inorder traversal of a BST prints values in ascending order
    private void inorder(AVLNode root) {
        if (root == null) return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // Sideways tree printer: right subtree, current node, then left subtree.
    private void printTree(AVLNode root, int level) {
        if (root == null) return;

        printTree(root.right, level + 1);
        System.out.println("    ".repeat(level) + root.data
                + " (BF: " + root.bf + ")");
        printTree(root.left, level + 1);
    }

    // Level-order (BFS) printer: each output line represents one tree level.
    private void printTree(AVLNode root) {
        if (root == null) return;

        Queue<AVLNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                AVLNode node = queue.poll();

                System.out.print(node.data + " (BF: " + node.bf + ") ");

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            System.out.println();
        }
    }
}
