
package trees.BinaryTrees;

import trees.TreeNode;
import java.util.*;

public class MirrorBinaryTree {

    static TreeNode invertTree(TreeNode root) {
        if(root == null) return null;
        TreeNode temp = root.right;
        root.right = invertTree(root.left);
        root.left = invertTree(temp);
        return root;
    }
    static TreeNode invertTreeIterative(TreeNode root) {
        if(root == null) return null;
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while(!queue.isEmpty()){
            TreeNode node = queue.poll();
            TreeNode temp = node.left;
            if(node.left != null) {
                queue.offer(node.left);
            }
            if(node.right != null) {
                queue.offer(node.right);
            }
            node.left = node.right;
            node.right = temp;
        }
        return root;
    }

    // Level-order traversal for checking output
    static List<Integer> levelOrder(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            result.add(node.val);

            if (node.left != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);
        }

        return result;
    }

    static TreeNode createExampleTree() {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(9);
        return root;
    }

    static TreeNode createAsymmetricTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.left.right = new TreeNode(3);
        root.right = new TreeNode(4);
        root.right.right = new TreeNode(5);
        return root;
    }

    static TreeNode createLeftSkewedTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.left.left = new TreeNode(3);
        return root;
    }

    static void test(String name, TreeNode root) {
        System.out.println(name + "-Iterative : " + levelOrder(invertTreeIterative(root)));
    }
    static void testRecursive(String name, TreeNode root) {
        System.out.println(name + "-Recursive : " + levelOrder(invertTree(root)));
    }

    static void main(String[] args) {
        testRecursive("Example", createExampleTree());
        test("Example", createExampleTree());
        testRecursive("Asymmetric", createAsymmetricTree());
        test("Asymmetric", createAsymmetricTree());
        testRecursive("Left skewed", createLeftSkewedTree());
        test("Left skewed", createLeftSkewedTree());
        testRecursive("Single node", new TreeNode(10));
        test("Single node", new TreeNode(10));
        testRecursive("Empty tree", null);
        test("Empty tree", null);
        /*
        Example-Recursive : [4, 7, 2, 9, 6, 3, 1]
        Example-Iterative : [4, 7, 2, 9, 6, 3, 1]
        Asymmetric-Recursive : [1, 4, 2, 5, 3]
        Asymmetric-Iterative : [1, 4, 2, 5, 3]
        Left skewed-Recursive : [1, 2, 3]
        Left skewed-Iterative : [1, 2, 3]
        Single node-Recursive : [10]
        Single node-Iterative : [10]
        Empty tree-Recursive : []
        Empty tree-Iterative : []
        */
    }
}
