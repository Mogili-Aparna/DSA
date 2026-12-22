package trees.BinaryTrees;

import trees.TreeNode;

public class SizeOfBinaryTree {
    /*
    Time complexity: O(n)
    Space complexity: O(h) — recursion stack, where h is tree height.
    recursive formula is:
        Size(root)=1+Size(root.left)+Size(root.right)
    */
    public int size(TreeNode root) {
        // Base condition
        if(root==null){
            return 0;
        }
        // Calculate left subtree size
        int leftSubTreeSize=size(root.getLeft());
        // Calculate right subtree size
        int rightSubTreeSize=size(root.getRight());
        // Return total size
        return leftSubTreeSize+rightSubTreeSize+1;

    }
    static void main() {

        SizeOfBinaryTree tree = new SizeOfBinaryTree();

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

        // Test 1: Normal binary tree
        System.out.println("Size: " + tree.size(root));
        // Expected: 6

        // Test 2: Empty tree
        System.out.println("Size: " + tree.size(null));
        // Expected: 0

        // Test 3: Single-node tree
        TreeNode single = new TreeNode(100);
        System.out.println("Size: " + tree.size(single));
        // Expected: 1
    }
}
