
package trees.BST;

import LinkedLists.ListNode;
import trees.TreeNode;

public class SortedSLLToBalancedBST {

    static ListNode createList(int[] values) {
        ListNode head = null;
        ListNode tail = null;

        for (int val : values) {
            ListNode node = new ListNode(val);

            if (head == null) {
                head = tail = node;
            } else {
                tail.setNext(node);
                tail = node;
            }
        }
        return head;
    }
    static class Wrapper{
        ListNode cur;
        public Wrapper(ListNode head) {
            this.cur = head;
        }
    }
    /*
    - Calculate the list length once.
    - Use a shared wrapper to advance the linked-list pointer.
    - Construct the left subtree first.
    - Consume the current list node as the root.
    - Construct the right subtree.

    Time	        O(n)
    Auxiliary space	O(log n)
    New tree nodes	O(n)
    The length calculation takes O(n), and construction takes O(n), since every list node is consumed once.
    */
    static TreeNode sortedListToBST(ListNode head) {
        return sortedListToBST(new Wrapper(head),length(head));
    }

    private static TreeNode sortedListToBST(Wrapper wrapper, int length) {
        if(length == 0) return null;
        int lc = (length -1)/2;
        int rc = length-lc-1;
        TreeNode left = sortedListToBST(wrapper,lc);
        TreeNode root = new TreeNode(wrapper.cur.getVal());
        wrapper.cur = wrapper.cur.getNext();
        TreeNode right = sortedListToBST(wrapper,rc);
        root.left = left;
        root.right = right;
        return root;
    }

    static int length(ListNode head) {
        if(head == null) return 0;
        ListNode cur = head;
        int len = 0;
        while (cur != null) {
            len++;
            cur = cur.getNext();
        }
        return len;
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

        return Math.abs(height(root.left) - height(root.right)) <= 1
                && isBalanced(root.left)
                && isBalanced(root.right);
    }

    static void test(String name, int[] values, int expectedHeight) {
        System.out.println("\n" + name);

        ListNode head = createList(values);
        TreeNode root = sortedListToBST(head);

        System.out.print("BST Inorder: ");
        printInorder(root);

        System.out.println("\nHeight: " + height(root)
                + " | Expected: " + expectedHeight);

        System.out.println("isBST: " + ValidateBST.isValidBST(root));
        System.out.println("isBalanced: " + isBalanced(root));
        System.out.println("-------------------------");
    }

    static void main() {
        test("Odd number of nodes",
                new int[]{1, 2, 3, 4, 5, 6, 7}, 3);

        test("Even number of nodes",
                new int[]{1, 2, 3, 4, 5, 6}, 3);

        test("Single node",
                new int[]{10}, 1);

        test("Two nodes",
                new int[]{1, 2}, 2);

        test("Empty list",
                new int[]{}, 0);

        test("Negative and positive values",
                new int[]{-8, -4, -1, 0, 3, 7, 12}, 3);

        /*
        console o/p:
        Odd number of nodes
        BST Inorder: 1 2 3 4 5 6 7
        Height: 3 | Expected: 3
        isBST: true
        isBalanced: true
        -------------------------

        Even number of nodes
        BST Inorder: 1 2 3 4 5 6
        Height: 3 | Expected: 3
        isBST: true
        isBalanced: true
        -------------------------

        Single node
        BST Inorder: 10
        Height: 1 | Expected: 1
        isBST: true
        isBalanced: true
        -------------------------

        Two nodes
        BST Inorder: 1 2
        Height: 2 | Expected: 2
        isBST: true
        isBalanced: true
        -------------------------

        Empty list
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
