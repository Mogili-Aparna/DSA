
package trees.BinaryTrees;

import trees.TreeNode;
import java.util.*;

public class DeepestNodeBFS {
    /*
        Time	O(n)
        space	O(n)
    */
    static TreeNode deepestNodeBFS(TreeNode root) {
        if(root == null) return null;
        Queue<TreeNode> queue = new ArrayDeque<>();
        TreeNode deepest =null;
        queue.offer(root);
        while(!queue.isEmpty()){
            TreeNode node = queue.poll();
            deepest = node;
            if(node.left != null ){
                queue.offer(node.left);
            }
            if(node.right != null){
                queue.offer(node.right);
            }
        }
        return deepest;
    }

    static TreeNode createCompleteTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        return root;
    }

    static TreeNode createUnevenTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(6);
        root.left.right.left = new TreeNode(7);
        return root;
    }

    static TreeNode createLeftSkewedTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.left.left = new TreeNode(3);
        root.left.left.left = new TreeNode(4);
        return root;
    }

    static TreeNode createRightSkewedTree() {
        TreeNode root = new TreeNode(1);
        root.right = new TreeNode(2);
        root.right.right = new TreeNode(3);
        root.right.right.right = new TreeNode(4);
        return root;
    }

    static void test(String name, TreeNode root, Integer expected) {
        TreeNode result = deepestNodeBFS(root);

        System.out.println(name + " -> "
                + (result == null ? null : result.val)
                + " | Expected: " + expected);
    }

    public static void main(String[] args) {

        test("Complete tree", createCompleteTree(), 7);
        test("Uneven tree", createUnevenTree(), 7);
        test("Left skewed", createLeftSkewedTree(), 4);
        test("Right skewed", createRightSkewedTree(), 4);
        test("Single node", new TreeNode(10), 10);
        test("Empty tree", null, null);

        /*
        console o/p :
            Complete tree -> 7 | Expected: 7
            Uneven tree -> 7 | Expected: 7
            Left skewed -> 4 | Expected: 4
            Right skewed -> 4 | Expected: 4
            Single node -> 10 | Expected: 10
            Empty tree -> null | Expected: null
        */
    }
}
