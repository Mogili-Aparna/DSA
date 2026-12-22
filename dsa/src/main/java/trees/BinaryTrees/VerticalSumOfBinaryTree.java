package trees.BinaryTrees;

import trees.TreeNode;
import java.util.*;

/*
 * PROBLEM: VERTICAL SUM OF A BINARY TREE
 *
 * PROBLEM STATEMENT
 * -----------------
 * Given the root of a binary tree, calculate the sum of all node values
 * that lie on the same vertical line.
 *
 * We assign every node a Horizontal Distance (HD):
 *   - Root has HD = 0.
 *   - Left child has HD = parent HD - 1.
 *   - Right child has HD = parent HD + 1.
 *
 * All nodes having the same HD belong to the same vertical column.
 * Add their values together and return the sums from the leftmost
 * vertical column to the rightmost vertical column.
 *
 * INPUT
 * -----
 * A binary tree.
 *
 * OUTPUT
 * ------
 * A list of integer sums, ordered by ascending HD.
 *
 * EXAMPLE
 * -------
 *                  1
 *                /   \
 *               2     3
 *              / \   / \
 *             4   5 6   7
 *                /     /
 *               8     9
 *
 * HD -2: 4                 -> sum = 4
 * HD -1: 2 + 8             -> sum = 10
 * HD  0: 1 + 5 + 6         -> sum = 12
 * HD +1: 3 + 9             -> sum = 12
 * HD +2: 7                 -> sum = 7
 *
 * OUTPUT: [4, 10, 12, 12, 7]
 *
 *
 * APPROACH 1: BRUTE FORCE IDEA
 * ----------------------------
 * Consider every node's vertical column and aggregate the values belonging
 * to each column. A straightforward implementation could repeatedly
 * traverse the tree to collect nodes for each HD.
 *
 * If we scan all n nodes separately for each of up to w columns, this takes
 * O(n * w), which is O(n^2) in the worst case because w can be n.
 *
 * This repeats work: each node is visited once for every column scan,
 * rather than being processed once and added to its column's sum.
 *
 *
 * APPROACH 2: DFS + TREEMAP (THE IMPLEMENTATION BELOW)
 * ----------------------------------------------------
 * Data structure:
 *   TreeMap<HD, Sum>
 *
 * At each node:
 *   1. Use the node's HD as the key.
 *   2. Add the node's value to the sum stored for that HD.
 *   3. Recurse left with HD - 1.
 *   4. Recurse right with HD + 1.
 *
 * TreeMap keeps keys sorted automatically. Iterating over its entries
 * therefore gives the vertical sums from leftmost to rightmost.
 *
 * TIME COMPLEXITY:
 *   - Visit each node once: n visits.
 *   - Each TreeMap get/put operation costs O(log w), where w is the
 *     number of distinct vertical columns.
 *   - Total aggregation: O(n log w).
 *   - Copying the w sums into the result: O(w).
 *
 *   Overall: O(n log w + w), commonly expressed as O(n log n)
 *   because w <= n.
 *
 * SPACE COMPLEXITY:
 *   - TreeMap stores w columns: O(w).
 *   - Recursive call stack: O(h), where h is tree height.
 *   - Result list: O(w).
 *   - Auxiliary space excluding the returned result: O(w + h).
 *
 * WHY USE THIS?
 *   TreeMap is straightforward and maintains sorted HD keys for us.
 *   We do not need to separately sort the columns after traversal.
 *
 *
 * APPROACH 3: DFS + HASHMAP + MIN/MAX HD (OPTIMIZED AVERAGE TIME)
 * ---------------------------------------------------------------
 * Alternative idea:
 *   - Use HashMap<Integer, Integer> to store HD -> vertical sum.
 *   - During traversal, update the sum for the current HD.
 *   - Also maintain minHD and maxHD.
 *   - After traversal, iterate from minHD through maxHD and read each
 *     column's sum from the HashMap.
 *
 * TIME COMPLEXITY:
 *   - Visit each node once.
 *   - HashMap get/put is O(1) on average.
 *   - Reading the columns from minHD to maxHD takes O(w).
 *   - Overall: O(n + w) = O(n) average, since w <= n.
 *
 * SPACE COMPLEXITY:
 *   - HashMap stores w columns: O(w).
 *   - Recursive call stack: O(h).
 *   - Result list: O(w).
 *   - Auxiliary space excluding the returned result: O(w + h).
 *
 * WHY USE THIS?
 *   It avoids the O(log w) ordered-map operation at each node.
 *   The trade-off is that we must track minHD/maxHD ourselves.
 *   HashMap operations are O(1) on average, not a strict worst-case
 *   guarantee for every operation.
 *
 *
 * COMPARISON
 * ----------
 * Approach                         Time                 Auxiliary space
 * DFS + TreeMap                    O(n log w)            O(w + h)
 * DFS + HashMap + min/max HD       O(n) average          O(w + h)
 * Repeated full scans by column    O(n * w), worst O(n^2) O(w + h)
 *
 * Definitions:
 *   n = number of nodes
 *   w = number of distinct vertical columns
 *   h = height of the tree
 *
 *
 * MY IMPLEMENTATION: DFS + TREEMAP
 * --------------------------------
 *
 */

public class VerticalSumOfBinaryTree {

    static class HD {
        int val;

        public HD(int val) {
            this.val = val;
        }
    }

    static List<Integer> verticalSum(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;

        TreeMap<Integer, Integer> map = new TreeMap<>();
        verticalSum(root, new HD(0), map);

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            res.add(entry.getValue());
        }

        return res;
    }

    static void verticalSum(TreeNode root, HD hd,
                            TreeMap<Integer, Integer> map) {
        if (root == null) return;

        map.put(hd.val, map.getOrDefault(hd.val, 0) + root.getVal());

        verticalSum(root.left, new HD(hd.val - 1), map);
        verticalSum(root.right, new HD(hd.val + 1), map);
    }

    static void test(String name, TreeNode root, List<Integer> expected) {
        List<Integer> actual = verticalSum(root);

        System.out.println(name);
        System.out.println("Expected: " + expected);
        System.out.println("Actual:   " + actual);
        System.out.println("--------------------");
    }

    static TreeNode createExampleTree() {
        /*
                  1
                /   \
               2     3
              / \   / \
             4   5 6   7
                /     /
               8     9
        */
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        root.left.right.left = new TreeNode(8);
        root.right.right.left = new TreeNode(9);

        return root;
    }

    static TreeNode createLeftSkewedTree() {
        /*
              1
             /
            2
           /
          3
         /
        4
        */
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.left.left = new TreeNode(3);
        root.left.left.left = new TreeNode(4);

        return root;
    }

    static TreeNode createOverlappingTree() {
        /*
                  1
                 / \
                2   3
                 \ /
                  4 5
        */
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(5);

        return root;
    }

    static void main() {
        test("Empty tree",
                null,
                List.of());

        test("Single node",
                new TreeNode(10),
                List.of(10));

        test("Example tree",
                createExampleTree(),
                List.of(4, 10, 12, 12, 7));

        test("Left skewed tree",
                createLeftSkewedTree(),
                List.of(4, 3, 2, 1));

        // Correct expected output: HD 0 contains 1 + 4 + 5 = 10.
        test("Overlapping columns",
                createOverlappingTree(),
                List.of(2, 10, 3));
    }
}
