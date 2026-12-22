package trees.BinaryTrees;

import trees.TreeNode;

public class CountLeafNodes {

    /*
    - Time: O(n)
    - space: O(h)
    */
    private int countLeafNodes(TreeNode root) {
        if(root == null) return 0;//Null node → 0.
        if(root.left == null && root.right == null) return 1;//Leaf node → 1.
        return countLeafNodes(root.left) + countLeafNodes(root.right) ;//Otherwise → count leaves in left and right subtrees.
    }

    static void main() {
        CountLeafNodes tree = new CountLeafNodes();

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
        System.out.println("Leaf nodes: " + tree.countLeafNodes(root));
        // Expected: 3 (40, 50, 60)

        // Test 2: Single node
        TreeNode singleNode = new TreeNode(100);
        System.out.println("Single node: " + tree.countLeafNodes(singleNode));
        // Expected: 1

        // Test 3: Empty tree
        TreeNode emptyRoot = null;
        System.out.println("Empty tree: " + tree.countLeafNodes(emptyRoot));
        // Expected: 0

        /*
                10
               /
              20
             /
            30
        */

        // Test 4: Left-skewed tree
        TreeNode skewedRoot = new TreeNode(10);
        skewedRoot.left = new TreeNode(20);
        skewedRoot.left.left = new TreeNode(30);

        System.out.println("Skewed tree: " + tree.countLeafNodes(skewedRoot));
        // Expected: 1 (30)

        /*
                10
               /  \
              20   30
        */

        // Test 5: Root with two leaf children
        TreeNode balancedRoot = new TreeNode(10);
        balancedRoot.left = new TreeNode(20);
        balancedRoot.right = new TreeNode(30);

        System.out.println("Two leaf children: " + tree.countLeafNodes(balancedRoot));
        // Expected: 2

        /*
        console o/p:
            Leaf nodes: 3
            Single node: 1
            Empty tree: 0
            Skewed tree: 1
            Two leaf children: 2
         */
    }

}