package trees.BinaryTrees;

import trees.TreeNode;

public class CountHalfNodes {
    /*
    * - Time: O(n)
    -  space: O(h)
    * */
    public int countHalfNodes(TreeNode root) {
        if (root == null) return 0;
        //Left child is null, right child exists.,Left child exists, right child is null. then it's a half node
        if((root.left == null && root.right != null) ||(root.left != null && root.right == null))
            return 1+countHalfNodes(root.left)+countHalfNodes(root.right);
        return countHalfNodes(root.left)+countHalfNodes(root.right);
    }

    static void main() {
        CountHalfNodes tree = new CountHalfNodes();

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
        System.out.println("Half nodes: " + tree.countHalfNodes(root));
        // Expected: 1 (node 30)

        // Test 2: Single node
        TreeNode singleNode = new TreeNode(100);
        System.out.println("Single node: " + tree.countHalfNodes(singleNode));
        // Expected: 0

        // Test 3: Empty tree
        TreeNode emptyRoot = null;
        System.out.println("Empty tree: " + tree.countHalfNodes(emptyRoot));
        // Expected: 0

        /*
                10
               /  \
              20   30
             /
            40
        */

        // Test 4: Two half nodes
        TreeNode oneHalfRoot = new TreeNode(10);
        oneHalfRoot.left = new TreeNode(20);
        oneHalfRoot.right = new TreeNode(30);
        oneHalfRoot.left.left = new TreeNode(40);

        System.out.println("Two half nodes: " + tree.countHalfNodes(oneHalfRoot));
        // Expected: 1 (node 20)

        /*
                10
                  \
                   20
                     \
                      30
        */

        // Test 5: Skewed tree
        TreeNode skewedRoot = new TreeNode(10);
        skewedRoot.right = new TreeNode(20);
        skewedRoot.right.right = new TreeNode(30);

        System.out.println("Skewed tree: " + tree.countHalfNodes(skewedRoot));
        // Expected: 2 (nodes 10 and 20)
        
        /*
        * console o/p: 
        *   Half nodes: 1
            Single node: 0
            Empty tree: 0
            Two half nodes: 1
            Skewed tree: 2
* */
    }
}