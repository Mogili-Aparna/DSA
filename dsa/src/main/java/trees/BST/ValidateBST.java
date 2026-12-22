
package trees.BST;

import trees.TreeNode;

public class ValidateBST {
    /*
    Metric	            Complexity
    Time	            O(n)
    Auxiliary space	    O(h)
    Best case	        O(1) if root immediately violates the range
    Worst case	        O(n) for a skewed tree
    */
    static boolean isValidBST(TreeNode root) {
        return isValidBST(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    static boolean isValidBST(TreeNode root, long min, long max) {
        if (root == null) {
            return true;
        }
        if (root.val <= min || root.val >= max) {
            return false;
        }
        return isValidBST(root.left, min, root.val) && isValidBST(root.right, root.val, max);
    }

    static void test(String name, TreeNode root, boolean expected) {
        System.out.println("\n" + name);
        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + isValidBST(root));
        System.out.println("----------------------");
    }

    static void main() {

        // Valid BST
        TreeNode valid = new TreeNode(8);
        valid.left = new TreeNode(3);
        valid.right = new TreeNode(10);
        valid.left.left = new TreeNode(1);
        valid.left.right = new TreeNode(6);
        valid.right.right = new TreeNode(14);

        // Invalid: ancestor constraint violation
        TreeNode invalid1 = new TreeNode(12);
        invalid1.left = new TreeNode(10);
        invalid1.left.left = new TreeNode(5);
        invalid1.left.right = new TreeNode(11);
        invalid1.left.right.left = new TreeNode(8);

        // Invalid: node in right subtree smaller than root
        TreeNode invalid2 = new TreeNode(5);
        invalid2.left = new TreeNode(1);
        invalid2.right = new TreeNode(7);
        invalid2.right.left = new TreeNode(4);

        // Single node
        TreeNode single = new TreeNode(10);

        // Empty tree
        TreeNode empty = null;

        // Duplicate value
        TreeNode duplicate = new TreeNode(5);
        duplicate.left = new TreeNode(5);

        // Integer boundaries
        TreeNode boundaries = new TreeNode(0);
        boundaries.left = new TreeNode(Integer.MIN_VALUE);
        boundaries.right = new TreeNode(Integer.MAX_VALUE);

        test("Valid BST", valid, true);
        test("Ancestor constraint violation", invalid1, false);
        test("Invalid right subtree", invalid2, false);
        test("Single node", single, true);
        test("Empty tree", empty, true);
        test("Duplicate value", duplicate, false);
        test("Integer boundaries", boundaries, true);
        /*
        CONSOLE O/P:
            Valid BST
            Expected: true
            Actual: true
            ----------------------

            Ancestor constraint violation
            Expected: false
            Actual: false
            ----------------------

            Invalid right subtree
            Expected: false
            Actual: false
            ----------------------

            Single node
            Expected: true
            Actual: true
            ----------------------

            Empty tree
            Expected: true
            Actual: true
            ----------------------

            Duplicate value
            Expected: false
            Actual: false
            ----------------------

            Integer boundaries
            Expected: true
            Actual: true
            ----------------------

        */
    }
}
