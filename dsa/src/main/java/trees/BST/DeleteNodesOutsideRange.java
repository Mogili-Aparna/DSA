package trees.BST;

import trees.BST.BBST.AVL.AVLNode;
import trees.TreeNode;

public class DeleteNodesOutsideRange {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    /*
                 50
               /    \
             30      70
            /  \    /  \
          20   40  60   80
         /       \
       10         45
    */
    //Time : O(n) - worst case -if all nodes are the in range then, it visits all nodes to confirm that
    /*
        Complexity	        Analysis
        Time	            O(n) worst case
        Auxiliary space	    O(h) recursion stack
        Balanced BST	    O(log n) stack
        Skewed BST	        O(n) stack
        Every recursive call returns the new root of its subtree. That's why a parent pointer or wrapper is not needed.
    */
    static TreeNode deleteOutsideRange(TreeNode root, int min, int max) {
        if (root == null) return null;//nothing to process
        if(root.val >= min && root.val <= max){//retain it and recursively process both children.
            root.left=deleteOutsideRange(root.left, min, max);
            root.right=deleteOutsideRange(root.right, min, max);
            return root;
        }
        else if (root.val > max){//discard root and right subtree; return processed left subtree.
            return deleteOutsideRange(root.left, min, max);
        }
        else {//discard root and left subtree; return processed right subtree.
            return deleteOutsideRange(root.right, min, max);
        }
    }

    static void inorder(TreeNode root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }

    static TreeNode createTree1() {
        /*
                     50
                   /    \
                 30      70
                /  \    /  \
              20   40  60   80
             /       \
            10        45
        */

        TreeNode root = new TreeNode(50);
        root.left = new TreeNode(30);
        root.right = new TreeNode(70);

        root.left.left = new TreeNode(20);
        root.left.right = new TreeNode(40);
        root.right.left = new TreeNode(60);
        root.right.right = new TreeNode(80);

        root.left.left.left = new TreeNode(10);
        root.left.right.right = new TreeNode(45);

        return root;
    }

    static TreeNode createTree2() {
        /*
                  40
                 /  \
                20   60
               / \   / \
              10 30 50 70
        */

        TreeNode root = new TreeNode(40);
        root.left = new TreeNode(20);
        root.right = new TreeNode(60);

        root.left.left = new TreeNode(10);
        root.left.right = new TreeNode(30);
        root.right.left = new TreeNode(50);
        root.right.right = new TreeNode(70);

        return root;
    }
    static TreeNode createTree3() {
        /*
               50
              /
             20
               \
                30
                  \
                   40
                     \
                      45
        */
        TreeNode root = new TreeNode(50);
        root.left = new TreeNode(20);
        root.left.right = new TreeNode(30);
        root.left.right.right = new TreeNode(40);
        root.left.right.right.right = new TreeNode(45);
        return root;
    }

     static void main(String[] args) {

        System.out.println("Test 1: Range [30, 70]");
        TreeNode root1 = createTree1();
        root1 = deleteOutsideRange(root1, 30, 70);
        inorder(root1);
        System.out.println("\nExpected: 30 40 45 50 60 70");

        System.out.println("\nTest 2: Range [25, 55]");
        TreeNode root2 = createTree2();
        root2 = deleteOutsideRange(root2, 25, 55);
        inorder(root2);
        System.out.println("\nExpected: 30 40 50");

        System.out.println("\nTest 3: Range [1, 100]");
        TreeNode root3 = createTree2();
        root3 = deleteOutsideRange(root3, 1, 100);
        inorder(root3);
        System.out.println("\nExpected: 10 20 30 40 50 60 70");

        System.out.println("\nTest 4: Range [100, 200]");
        TreeNode root4 = createTree2();
        root4 = deleteOutsideRange(root4, 100, 200);
        inorder(root4);
        System.out.println("\nExpected: (empty tree)");

         System.out.println("\nTest 5: Range [45, 60]");
         TreeNode root5 = createTree3();
         root5 = deleteOutsideRange(root5, 45, 60);
         inorder(root5);
         System.out.println("\nExpected: 45 50");
        /*
        console o/p:
            Test 1: Range [30, 70]
            30 40 45 50 60 70
            Expected: 30 40 45 50 60 70

            Test 2: Range [25, 55]
            30 40 50
            Expected: 30 40 50

            Test 3: Range [1, 100]
            10 20 30 40 50 60 70
            Expected: 10 20 30 40 50 60 70

            Test 4: Range [100, 200]

            Expected: (empty tree)
        */
    }
}