package trees.BinaryTrees;

import trees.TreeNode;
/*
                 1
                / \
               2   3
              / \
             4   5

 */
public class DiameterOfBinaryTree {
    static class Diameter{
        int max;
    }
    static int diameterOfBinaryTree(TreeNode root) {
        Diameter diameter = new Diameter();
        diameterOfBinaryTree(root,diameter);
        return diameter.max;
    }
    /*
        Time	O(n)
        space	O(h)
        - Every node is visited once.
        - Recursive call stack depends on tree height.
        - Worst case: O(n) for a skewed tree.
        - Balanced tree: O(log n) stack space.

        >**For a path passing through a particular node:
        Longest path through node =left subtree height+right subtree height
        (When height is measured in edges.)**
        >The diameter is the maximum of this value across every node.

        1. Calculate the height of the current subtree so the parent can use it.
        2. At every node, calculate the diameter passing through that node and update a global maximum.

        The parent can extend its path through only one child, so it needs the taller of the two subtrees.
        So recursive helper is returning: 1 + max(left,right)
        - left + right → used to calculate the diameter passing through the current node.
        - 1 + max(left, right) → used to return the height to the parent.
    */
    static int diameterOfBinaryTree(TreeNode root,Diameter diameter) {
        if (root == null) {
            return 0;
        }
        int left = diameterOfBinaryTree(root.left,diameter);
        int right = diameterOfBinaryTree(root.right,diameter);
        diameter.max = Math.max(left+right, diameter.max);//checks the longest path passing through the current node
        return Math.max(left, right)+1;//allows the parent to calculate its own height and diameter.
    }

    static void test(String name, TreeNode root, int expected) {
        int actual = diameterOfBinaryTree(root);

        System.out.println(name);
        System.out.println("Expected: " + expected);
        System.out.println("Actual:   " + actual);
        System.out.println("--------------------");
    }

    static TreeNode createExampleTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        return root;
    }

    static TreeNode createSkewedTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.left.left = new TreeNode(3);
        root.left.left.left = new TreeNode(4);
        return root;
    }

    static TreeNode createNonRootDiameterTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.left.left = new TreeNode(6);
        root.left.left.left.left = new TreeNode(8);

        root.right.right = new TreeNode(5);
        root.right.right.right = new TreeNode(7);

        return root;
    }

    static void main() {
        test("Empty tree", null, 0);

        test("Single node",
                new TreeNode(10), 0);

        test("Skewed tree",
                createSkewedTree(), 3);

        test("Example tree",
                createExampleTree(), 3);

        test("Longest path through root",
                createNonRootDiameterTree(), 7);


        /*
        console o/p:
            Empty tree
            Expected: 0
            Actual:   0
            --------------------
            Single node
            Expected: 0
            Actual:   0
            --------------------
            Skewed tree
            Expected: 3
            Actual:   3
            --------------------
            Example tree
            Expected: 3
            Actual:   3
            --------------------
            Longest path through root
            Expected: 7
            Actual:   7
            --------------------

        */

    }
}
