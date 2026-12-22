
package trees.BinaryTrees;

import trees.TreeNode;
import java.util.*;

public class SameTree {

    static boolean isSameTree(TreeNode root1, TreeNode root2) {
        if(root1 == null && root2 == null) return true;
        if(root1 == null || root2 == null) return false;
        if(root1.val != root2.val) return false;
        return isSameTree(root1.left, root2.left) && isSameTree(root1.right, root2.right);
    }

    static boolean isSameTreeIterative(TreeNode root1, TreeNode root2) {
        if(root1 == null && root2 == null) return true;
        Queue<TreeNode> queue1 = new LinkedList<>();
        Queue<TreeNode> queue2 = new LinkedList<>();
        queue1.offer(root1);
        queue2.offer(root2);
        while(!queue1.isEmpty() && !queue2.isEmpty()){
            TreeNode node1 = queue1.poll();
            TreeNode node2 = queue2.poll();
            if((node1 == null && node2 != null) || (node1 != null && node2 == null)|| (node1!=null && node2!=null && node1.val!=node2.val))return false;
            if(node1!=null) {
                queue1.offer(node1.left);
                queue1.offer(node1.right);
            }
            if(node2!=null) {
                queue2.offer(node2.left);
                queue2.offer(node2.right);
            }
        }
        return queue1.isEmpty() && queue2.isEmpty();
    }

    static TreeNode createTree1() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        return root;
    }

    static TreeNode createTree2() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        return root;
    }

    static TreeNode createDifferentValueTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(20);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        return root;
    }

    static TreeNode createDifferentStructureTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(4);
        return root;
    }

    static TreeNode createSingleNode(int value) {
        return new TreeNode(value);
    }

    public static void main(String[] args) {

        System.out.println(isSameTree(
                createTree1(), createTree2())); // true

        System.out.println(isSameTree(
                createTree1(), createDifferentValueTree())); // false

        System.out.println(isSameTree(
                createTree1(), createDifferentStructureTree())); // false

        System.out.println(isSameTree(null, null)); // true

        System.out.println(isSameTree(
                null, createTree1())); // false

        System.out.println(isSameTree(
                createSingleNode(5),
                createSingleNode(5))); // true

        System.out.println(isSameTree(
                createSingleNode(5),
                createSingleNode(10))); // false
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        TreeNode root2 = new TreeNode(1);
        root2.left = null;
        root2.right = new TreeNode(2);
        System.out.println(isSameTree(root,root2));//false

        System.out.println("\nIterative results:");

        System.out.println(isSameTreeIterative(
                createTree1(), createTree2())); // true

        System.out.println(isSameTreeIterative(
                createTree1(), createDifferentValueTree())); // false

        System.out.println(isSameTreeIterative(
                createTree1(), createDifferentStructureTree())); // false

        System.out.println(isSameTreeIterative(null, null)); // true

        System.out.println(isSameTreeIterative(
                null, createTree1())); // false
        System.out.println(isSameTreeIterative(root,root2));//false
    }
}
