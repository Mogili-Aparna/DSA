
package trees.BST;

import trees.TreeNode;

public class SortedArrayToBalancedBST {
    static class Wrapper{
        int index;
        public Wrapper(int index) {
            this.index = index;
        }
    }
    static TreeNode sortedArrayToBST(int[] nums) {
        if(nums == null || nums.length == 0) return null;
        return sortedArrayToBST(nums,new Wrapper(0),nums.length);
    }
    static TreeNode sortedArrayToBST(int[] nums,Wrapper wrapper,int len) {
        if(len == 0) return null;
        int lc = (len -1)/2;
        int rc = len-lc-1;
        TreeNode left = sortedArrayToBST(nums,wrapper,lc);
        TreeNode root = new TreeNode(nums[wrapper.index]);
        wrapper.index +=1;
        TreeNode right = sortedArrayToBST(nums,wrapper,rc);
        root.left = left;
        root.right = right;
        return root;
    }
    static void printInorder(TreeNode root) {
        if (root == null) return;
        printInorder(root.left);
        System.out.print(root.val + " ");
        printInorder(root.right);
    }

    static int height(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    static boolean isBalanced(TreeNode root) {
        if (root == null) return true;

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return Math.abs(leftHeight - rightHeight) <= 1
                && isBalanced(root.left)
                && isBalanced(root.right);
    }

    static void test(String name, int[] nums, int expectedHeight) {
        System.out.println("\n" + name);

        TreeNode root = sortedArrayToBST(nums);

        System.out.print("BST Inorder: ");
        printInorder(root);

        System.out.println("\nHeight: " + height(root)
                + " | Expected: " + expectedHeight);

        System.out.println("isBST: " + ValidateBST.isValidBST(root));
        System.out.println("isBalanced: " + isBalanced(root));
        System.out.println("-------------------------");
    }

    static void main() {
        test("Odd number of elements",
                new int[]{-10, -3, 0, 5, 9}, 3);

        test("Even number of elements",
                new int[]{1, 2, 3, 4, 5, 6}, 3);

        test("Single element",
                new int[]{10}, 1);

        test("Two elements",
                new int[]{1, 2}, 2);

        test("Empty array",
                new int[]{}, 0);

        test("Negative and positive values",
                new int[]{-8, -4, -1, 0, 3, 7, 12}, 3);
        /*
        console o/p:
        Odd number of elements
        BST Inorder: -10 -3 0 5 9
        Height: 3 | Expected: 3
        isBST: true
        isBalanced: true
        -------------------------

        Even number of elements
        BST Inorder: 1 2 3 4 5 6
        Height: 3 | Expected: 3
        isBST: true
        isBalanced: true
        -------------------------

        Single element
        BST Inorder: 10
        Height: 1 | Expected: 1
        isBST: true
        isBalanced: true
        -------------------------

        Two elements
        BST Inorder: 1 2
        Height: 2 | Expected: 2
        isBST: true
        isBalanced: true
        -------------------------

        Empty array
        BST Inorder:
        Height: 0 | Expected: 0
        isBST: true
        isBalanced: true
        -------------------------

        Negative and positive values
        BST Inorder: -8 -4 -1 0 3 7 12
        Height: 3 | Expected: 3
        isBST: true
        isBalanced: true
        -------------------------
        */
    }
}
