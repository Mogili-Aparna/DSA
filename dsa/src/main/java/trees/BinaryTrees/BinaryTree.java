package trees.BinaryTrees;

import trees.TreeNode;

public class BinaryTree {
    static void main() {
        TreeNode root = new TreeNode(10);
        root.setLeft(new TreeNode(20));
        root.right = new TreeNode(30);
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(50);
        root.right.right = new TreeNode(60);
        System.out.println("root : "+root.val);
        System.out.println("left child : "+root.left.val);
        System.out.println("right child : "+root.right.val);
        System.out.println("left child of 20 :"+root.left.left.val);
        System.out.println("right child of 20 :"+root.left.right.val);
        System.out.println("right child of 30 :"+root.right.right.val);
        /* console o/p:
        root : 10
        left child : 20
        right child : 30
        left child of 20 :40
        right child of 20 :50
        right child of 30 :60
        */
    }
}
