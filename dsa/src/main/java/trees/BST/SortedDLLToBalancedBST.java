
package trees.BST;

import trees.TreeNode;
/*
Metric	            Complexity
Time	            O(n log n)
Auxiliary space	    O(log n)
New nodes created	O(1)
The time complexity comes from finding the middle at each recursive level.
The recursion depth is logarithmic because you split the list approximately in half each time.
*/
public class SortedDLLToBalancedBST {

    /*static class TreeNode {
        int val;
        TreeNode left;  // Previous in DLL / Left child in BST
        TreeNode right; // Next in DLL / Right child in BST

        TreeNode(int val) {
            this.val = val;
        }
    }*/

    // Create a sorted doubly linked list
    static TreeNode createDLL(int[] values) {
        if (values.length == 0) return null;

        TreeNode head = null;
        TreeNode tail = null;

        for (int val : values) {
            TreeNode TreeNode = new TreeNode(val);

            if (head == null) {
                head = tail = TreeNode;
            } else {
                tail.right = TreeNode;
                TreeNode.left = tail;
                tail = TreeNode;
            }
        }
        return head;
    }

    // Convert sorted DLL to balanced BST
    /*
        1. Find the middle node using slow and fast pointers.
        2. Break the DLL into left and right halves.
        3. Recursively convert the right half, starting at next.
        4. Recursively convert the left half, starting at the original head.
        5. Return the middle node as the subtree root.

    */
    static TreeNode dllToBalancedBST(TreeNode head) {
        if(head == null) return null;
        TreeNode middleTreeNode = getMiddleTreeNode(head);
        if(middleTreeNode == null) return null;
        TreeNode prev =middleTreeNode.left;
        if(prev!=null)
            prev.right =null;//separates the left half.
        TreeNode next = middleTreeNode.right;
        if(next!=null)
            next.left =null;//separates the right half.
        if(next!=null)
            middleTreeNode.right = dllToBalancedBST(middleTreeNode.right);
        if(prev!=null)
            middleTreeNode.left = dllToBalancedBST(head);
        return middleTreeNode;
    }
    //chooses the lower middle for even-sized lists
    static TreeNode getMiddleTreeNode(TreeNode head) {
        if(head == null) return null;
        TreeNode slow = head,fast = head;
        while (fast.right != null && fast.right.right != null) {
            slow = slow.right;
            fast=fast.right.right;
        }
        return slow;
    }

    /*static TreeNode dllToBalancedBST2(TreeNode head) {
        int len = length(head);
        return dllToBalancedBST2(head,len);
    }*/
    static TreeNode dllToBalancedBST2(TreeNode head) {
        return dllToBalancedBST2(new Wrapper(head),length(head));
    }
    static class Wrapper{
        TreeNode current;

        public Wrapper(TreeNode head) {
            this.current = head;
        }
    }
    /*
    >the left subtree consumes its nodes first, so the shared pointer reaches the correct root automatically.
    1. Build left subtree.
    2. Pick wrapper.current as root.
    3. Advance wrapper.current to the next DLL node.
    4. Build right subtree.
    5. Attach both subtrees and return root.
    - Time: O(n) — each node is consumed exactly once.
    - Auxiliary space: O(log n) — recursion depth for a balanced tree.
    */
    static TreeNode dllToBalancedBST2(Wrapper wrapper,int len) {
        if(len == 0 ) return null;
        int leftCount = (len-1)/2;
        int rightCount = len-leftCount-1;
        TreeNode left = dllToBalancedBST2(wrapper,leftCount);
        TreeNode root = wrapper.current;
        wrapper.current= wrapper.current.right;
        TreeNode right = dllToBalancedBST2(wrapper,rightCount);
        root.left=left;
        root.right=right;
        return root;
    }
    static int length(TreeNode head) {
        if (head == null) return 0;
        TreeNode node = head;
        int length = 1;
        while (node.right != null) {
            length+=1;
            node = node.right;
        }
        return length;
    }
    static void printDLL(TreeNode head) {
        TreeNode current = head;
        while (current != null) {
            System.out.print(current.val + " ");
            current = current.right;
        }
        System.out.println();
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

    static void test(String name, int[] values,int expectedHeight) {
        System.out.println("\n" + name);

        TreeNode head = createDLL(values);

        System.out.print("Original DLL: ");
        printDLL(head);

        TreeNode root = dllToBalancedBST2(head);

        System.out.print("BST Inorder:  ");
        printInorder(root);

        System.out.println("\nBST Height: " + height(root) +"| expected Height: "+expectedHeight);
        System.out.println("isBST: "+ValidateBST.isValidBST(root) );
        System.out.println("isBalanced: " + isBalanced(root));
        System.out.println("-------------------------");
    }

    static void main() {
        test("Odd number of TreeNodes",
                new int[]{1, 2, 3, 4, 5, 6, 7},3);

        test("Even number of TreeNodes",
                new int[]{1, 2, 3, 4, 5, 6},3);

        test("Single TreeNode",
                new int[]{10},1);

        test("Two TreeNodes",
                new int[]{1, 2},2);

        test("Empty DLL",
                new int[]{},0);
        /*
          CONSOLE O/P:
            Odd number of TreeNodes
            Original DLL: 1 2 3 4 5 6 7
            BST Inorder:  1 2 3 4 5 6 7
            BST Height: 3| expected Height: 3
            isBST: true
            isBalanced: true
            -------------------------

            Even number of TreeNodes
            Original DLL: 1 2 3 4 5 6
            BST Inorder:  1 2 3 4 5 6
            BST Height: 3| expected Height: 3
            isBST: true
            isBalanced: true
            -------------------------

            Single TreeNode
            Original DLL: 10
            BST Inorder:  10
            BST Height: 1| expected Height: 1
            isBST: true
            isBalanced: true
            -------------------------

            Two TreeNodes
            Original DLL: 1 2
            BST Inorder:  1 2
            BST Height: 2| expected Height: 2
            isBST: true
            isBalanced: true
            -------------------------

            Empty DLL
            Original DLL:
            BST Inorder:
            BST Height: 0| expected Height: 0
            isBST: true
            isBalanced: true
            -------------------------
        */
    }
}
