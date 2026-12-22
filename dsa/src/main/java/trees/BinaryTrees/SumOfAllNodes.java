package trees.BinaryTrees;

import trees.TreeNode;

public class SumOfAllNodes {
    /*
    * Recursive Formula :
        Sum(root) = root.val + Sum(left) + Sum(right)
    - Time: O(n)
    - space: O(h)
    */
    private int sumOfNodes(TreeNode root) {
        if(root == null) return 0;//Null node → 0
        return root.val + sumOfNodes(root.left) + sumOfNodes(root.right);//Otherwise → current node + left subtree sum + right subtree sum.
    }

    static void main() {
        SumOfAllNodes tree = new SumOfAllNodes();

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
        System.out.println("Sum: " + tree.sumOfNodes(root));
        // Expected: 210

        // Test 2: Single node
        TreeNode singleNode = new TreeNode(100);
        System.out.println("Single node: " + tree.sumOfNodes(singleNode));
        // Expected: 100

        // Test 3: Empty tree
        TreeNode emptyRoot = null;
        System.out.println("Empty tree: " + tree.sumOfNodes(emptyRoot));
        // Expected: 0

        /*
                -10
                /  \
               -20  -30
        */

        // Test 4: Negative values
        TreeNode negativeRoot = new TreeNode(-10);
        negativeRoot.left = new TreeNode(-20);
        negativeRoot.right = new TreeNode(-30);

        System.out.println("Negative values: " + tree.sumOfNodes(negativeRoot));
        // Expected: -60

        /*
        console O/p:
            Sum: 210
            Single node: 100
            Empty tree: 0
            Negative values: -60
        */
    }


}