package trees.BinaryTrees;

import trees.TreeNode;

public class HeightOfTree {
    /*
        the longest path by comparing the heights of both subtrees.
        - Time: O(n)
        - Auxiliary space: O(h)
    * */
    private int height(TreeNode root) {
        if(root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }
    static void main() {
        HeightOfTree tree = new HeightOfTree();

        /*
                 10
                /  \
               20   30
              / \     \
             40  50    60
        */

        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(50);
        root.right.right = new TreeNode(60);

        // Test 1: Normal tree
        System.out.println("Height: " + tree.height(root));
        // Expected: 3

        // Test 2: Single node
        TreeNode singleNode = new TreeNode(100);
        System.out.println("Single node: " + tree.height(singleNode));
        // Expected: 1

        // Test 3: Empty tree
        TreeNode emptyRoot = null;
        System.out.println("Empty tree: " + tree.height(emptyRoot));
        // Expected: 0

        /*
                10
               /
              20
             /
            30
           /
          40
        */

        // Test 4: Skewed tree
        TreeNode skewedRoot = new TreeNode(10);
        skewedRoot.left = new TreeNode(20);
        skewedRoot.left.left = new TreeNode(30);
        skewedRoot.left.left.left = new TreeNode(40);

        System.out.println("Skewed tree: " + tree.height(skewedRoot));
        // Expected: 4
    }


}