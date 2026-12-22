package trees.BinaryTrees;

import trees.TreeNode;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class TreeTraversals {
    public void inorderTraversal(TreeNode root){
        if(root==null){
            return;
        }
        inorderTraversal(root.left);
        System.out.print(root.val + " ");
        inorderTraversal(root.right);
    }
    public void preorderTraversal(TreeNode root){
        if(root==null){
            return;
        }
        System.out.print(root.val + " ");
        preorderTraversal(root.left);
        preorderTraversal(root.right);
    }
    public void postorderTraversal(TreeNode root){
        if(root==null){
            return;
        }
        postorderTraversal(root.left);
        postorderTraversal(root.right);
        System.out.print(root.val + " ");
    }
    static void main() {

    /*
              1
             / \
            2   3
           / \   \
          4   5   6
    */
        TreeTraversals tree = new TreeTraversals();
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.right = new TreeNode(6);

        System.out.print("Inorder:   ");
        tree.inorderTraversal(root);

        System.out.println();

        System.out.print("Preorder:  ");
        tree.preorderTraversal(root);

        System.out.println();

        System.out.print("Postorder: ");
        tree.postorderTraversal(root);

        System.out.println();


        System.out.print("Level Order: ");
        tree.levelOrderTraversal(root);

        System.out.println();

        System.out.print("Iterative DFS -preorder: ");
        tree.dfsIterative(root);
        System.out.println();

        /*
        *  console o/p:
        *   Inorder:   4 2 5 1 3 6
            Preorder:  1 2 4 5 3 6
            Postorder: 4 5 2 6 3 1
* */

    }
    public void levelOrderTraversal(TreeNode root){
        if(root==null){
            return;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()){
            TreeNode node = queue.poll();
            System.out.print(node.val + " ");
            if(node.left!=null){
                queue.add(node.left);
            }
            if(node.right!=null){
                queue.add(node.right);
            }
        }
    }
    public void dfsIterative(TreeNode root){
        if(root==null){
            return;
        }
        Deque<TreeNode> stack = new LinkedList<>();
        stack.push(root);
        while(!stack.isEmpty()){
            TreeNode node = stack.pop();
            System.out.print(node.val + " ");
            if(node.right!=null){
                stack.push(node.right);
            }
            if(node.left!=null){
                stack.push(node.left);
            }
        }
    }
}
