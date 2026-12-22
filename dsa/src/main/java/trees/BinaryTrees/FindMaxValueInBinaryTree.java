package trees.BinaryTrees;

import trees.TreeNode;

public class FindMaxValueInBinaryTree {
    /*
    * Time : O(n)
    * Space :O(h), h is height of the binary tree
    * Recursive formula :
    * findMax(root) = Max(root.val,Math.max(left,right))*/
    public int findMax(TreeNode root){
        //base condition
        if(root==null){
            return Integer.MIN_VALUE;
        }
        //max of left subtree
        int left = findMax(root.getLeft());
        //max of right subtree
        int right = findMax(root.getRight());
        //return max of current node
        return Math.max(Math.max(left,right),root.getVal());
    }
    static void main() {

        FindMaxValueInBinaryTree tree = new FindMaxValueInBinaryTree();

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
        System.out.println("Maximum: " + tree.findMax(root));
        // Expected: 60

        // Test 2: Negative values
        TreeNode negative = new TreeNode(-10);
        negative.left = new TreeNode(-20);
        negative.right = new TreeNode(-5);

        System.out.println("Maximum: " + tree.findMax(negative));
        // Expected: -5

        // Test 3: Single node
        TreeNode single = new TreeNode(100);

        System.out.println("Maximum: " + tree.findMax(single));
        // Expected: 100
    }
}
