package trees.BST;

import trees.BST.BBST.AVL.AVLNode;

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
    static TreeNode deleteOutsideRange(TreeNode root, int min, int max ,TreeNode previous,boolean isLeft) {
        if (root == null) return null;
        if(root.val >= min && root.val <= max){
            deleteOutsideRange(root.left, min, max,root,true);
            deleteOutsideRange(root.right, min, max,root,false);
        }
        else if (root.val > max){
            if(previous!=null && isLeft){
                previous.left=deleteOutsideRange(root.left, min, max,root,false);
            }
            else if(previous!=null){
                previous.right=deleteOutsideRange(root.right, min, max,root,false);
            }
            else {
                previous.left=root.left;
            }
        }
        else{
            deleteOutsideRange(root.right, min, max,previous,isLeft);
        }
        return root;
    }

    private static void deleteNode(TreeNode node) {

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
    }
}