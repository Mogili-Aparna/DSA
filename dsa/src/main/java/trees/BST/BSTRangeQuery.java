
package trees.BST;

import com.sun.source.tree.Tree;
import trees.TreeNode;

import java.util.*;

public class BSTRangeQuery {

    static List<Integer> rangeQueryRecursive(
            TreeNode root, int k1, int k2) {
        List<Integer> result = new ArrayList<>();
        if(root == null){
            return result;
        }
        RangeQueryRecursive(root,k1,k2,result);
        return result;
    }
    static void RangeQueryRecursive(
            TreeNode root, int k1, int k2,List<Integer> result) {
        // Base case: nothing to process.
        if(root == null){
            return;
        }
        // Case 1: Current node is within the given range.
        if(root.val>=k1 && root.val<=k2){
            // Visit left subtree first to maintain ascending order.
            RangeQueryRecursive(root.left,k1,k2,result);
            // Add current node because it belongs to the range.
            result.add(root.val);
            // Visit right subtree after processing current node.
            RangeQueryRecursive(root.right,k1,k2,result);
        }
        // Case 2: Current value is smaller than k1.
        else if(root.val<k1) {
            // Current node and its entire left subtree
            // contain values smaller than k1.
            // Only the right subtree can contain matching values.
            RangeQueryRecursive(root.right, k1, k2, result);
        }
        // Case 3: Current value is greater than k2.
        else {
            // Current node and its entire right subtree
            // contain values greater than k2.
            // Only the left subtree can contain matching values.
            RangeQueryRecursive(root.left,k1,k2,result);
        }
    }


    static void rangeQuery(
            TreeNode root, int k1, int k2, List<Integer> result) {

        // Base case: no node to process.
        if (root == null) {
            return;
        }

        // Explore the left subtree only if it can contain
        // values greater than k1.
        if (root.val > k1) {
            rangeQuery(root.left, k1, k2, result);
        }

        // Add the current node if it lies within the
        // inclusive range [k1, k2].
        if(root.val>=k1 && root.val<=k2) {
            result.add(root.val);
        }

        // Explore the right subtree only if it can contain
        // values smaller than k2.
        if (root.val < k2) {
            rangeQuery(root.right, k1, k2, result);
        }
    }

    /*
    - Time: O(n) worst case; BST pruning can reduce the number of visited nodes.
    - Auxiliary space: O(h) for the stack.
    - Output space: O(r), where r is the number of matching nodes.
    */
    static List<Integer> rangeQueryIterative(
            TreeNode root, int k1, int k2) {

        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;

        // Continue while there are nodes to visit or process
        while (curr != null || !stack.isEmpty()) {

            // Traverse towards the left while applying BST pruning
            while (curr != null) {

                // Current node and its entire left subtree
                // contain values smaller than k1.
                // Skip them and move to the right subtree.
                if (curr.val < k1) {
                    curr = curr.right;
                }
                else {
                    // Current node may belong to the range.
                    // Push it because it must be processed
                    // after its left subtree (inorder traversal).
                    stack.push(curr);
                    curr = curr.left;
                }
            }

            // Left subtree has been explored or skipped.
            // Process the next node in inorder sequence.
            if (!stack.isEmpty()) {
                TreeNode node = stack.pop();

                // Since this is a BST and inorder is ascending,
                // all subsequent nodes will be greater than this.
                // No more values can belong to the requested range.
                if (node.val > k2) {
                    break;
                }

                // Node is within [k1, k2].
                result.add(node.val);

                // Continue with its right subtree.
                curr = node.right;
            }
        }

        return result;
    }

    static TreeNode createSampleTree() {
        TreeNode root = new TreeNode(20);

        root.left = new TreeNode(10);
        root.right = new TreeNode(30);

        root.left.left = new TreeNode(5);
        root.left.right = new TreeNode(15);

        root.right.left = new TreeNode(25);
        root.right.right = new TreeNode(35);

        return root;
    }

    static TreeNode createLeftSkewedTree() {
        TreeNode root = new TreeNode(40);
        root.left = new TreeNode(30);
        root.left.left = new TreeNode(20);
        root.left.left.left = new TreeNode(10);
        return root;
    }

    static TreeNode createRightSkewedTree() {
        TreeNode root = new TreeNode(10);
        root.right = new TreeNode(20);
        root.right.right = new TreeNode(30);
        root.right.right.right = new TreeNode(40);
        return root;
    }

    static void test(
            String name,
            TreeNode root,
            int k1,
            int k2,
            List<Integer> expected) {

        List<Integer> recursive =
                rangeQueryRecursive(root, k1, k2);

        List<Integer> iterative =
                rangeQueryIterative(root, k1, k2);

        System.out.println(name);
        System.out.println("Range: [" + k1 + ", " + k2 + "]");
        System.out.println("Expected:  " + expected);
        System.out.println("Recursive: " + recursive);
        System.out.println("Iterative: " + iterative);
        System.out.println("-----------------------------");
    }

    static void main() {

        TreeNode root = createSampleTree();

        // Sample BST
        test("Complete range", root, 10, 25,
                Arrays.asList(10, 15, 20, 25));

        test("Range includes all nodes", root, 1, 50,
                Arrays.asList(5, 10, 15, 20, 25, 30, 35));

        test("No nodes in range", root, 36, 50,
                new ArrayList<>());

        test("Single matching node", root, 15, 15,
                Arrays.asList(15));

        test("Range includes root", root, 20, 30,
                Arrays.asList(20, 25, 30));

        test("Range below root", root, 5, 15,
                Arrays.asList(5, 10, 15));

        test("Range above root", root, 25, 35,
                Arrays.asList(25, 30, 35));

        test("Empty tree", null, 5, 20,
                new ArrayList<>());

        System.out.println("=============================");

        TreeNode left = createLeftSkewedTree();

        test("Left skewed tree", left, 15, 35,
                Arrays.asList(20, 30));

        System.out.println("=============================");

        TreeNode right = createRightSkewedTree();

        test("Right skewed tree", right, 15, 35,
                Arrays.asList(20, 30));

        System.out.println("=============================");

        TreeNode single = new TreeNode(10);

        test("Single node - match", single, 10, 10,
                Arrays.asList(10));

        test("Single node - no match", single, 11, 20,
                new ArrayList<>());
        /*
        console o/p:
            Complete range
            Range: [10, 25]
            Expected:  [10, 15, 20, 25]
            Recursive: [10, 15, 20, 25]
            Iterative: [10, 15, 20, 25]
            -----------------------------
            Range includes all nodes
            Range: [1, 50]
            Expected:  [5, 10, 15, 20, 25, 30, 35]
            Recursive: [5, 10, 15, 20, 25, 30, 35]
            Iterative: [5, 10, 15, 20, 25, 30, 35]
            -----------------------------
            No nodes in range
            Range: [36, 50]
            Expected:  []
            Recursive: []
            Iterative: []
            -----------------------------
            Single matching node
            Range: [15, 15]
            Expected:  [15]
            Recursive: [15]
            Iterative: [15]
            -----------------------------
            Range includes root
            Range: [20, 30]
            Expected:  [20, 25, 30]
            Recursive: [20, 25, 30]
            Iterative: [20, 25, 30]
            -----------------------------
            Range below root
            Range: [5, 15]
            Expected:  [5, 10, 15]
            Recursive: [5, 10, 15]
            Iterative: [5, 10, 15]
            -----------------------------
            Range above root
            Range: [25, 35]
            Expected:  [25, 30, 35]
            Recursive: [25, 30, 35]
            Iterative: [25, 30, 35]
            -----------------------------
            Empty tree
            Range: [5, 20]
            Expected:  []
            Recursive: []
            Iterative: []
            -----------------------------
            =============================
            Left skewed tree
            Range: [15, 35]
            Expected:  [20, 30]
            Recursive: [20, 30]
            Iterative: [20, 30]
            -----------------------------
            =============================
            Right skewed tree
            Range: [15, 35]
            Expected:  [20, 30]
            Recursive: [20, 30]
            Iterative: [20, 30]
            -----------------------------
            =============================
            Single node - match
            Range: [10, 10]
            Expected:  [10]
            Recursive: [10]
            Iterative: [10]
            -----------------------------
            Single node - no match
            Range: [11, 20]
            Expected:  []
            Recursive: []
            Iterative: []
            ----------------------------
        */
    }
}
