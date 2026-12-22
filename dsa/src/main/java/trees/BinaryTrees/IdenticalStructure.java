package trees.BinaryTrees;

import trees.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

/*
                Time    Space
Recursive	    O(n)	O(h)
Iterative BFS	O(n)	O(w)
Where, n is the number of nodes in the smaller tree, h is tree height, and w is maximum tree width.
*/
public class IdenticalStructure {

    static boolean isStructurallyIdentical(TreeNode root1, TreeNode root2) {
        if(root1 == null &&  root2 == null) return true;
        if(root1 == null || root2 == null) return false;
        return isStructurallyIdentical(root1.left,root2.left) && isStructurallyIdentical(root1.right,root2.right);
    }
    /*
      two-queue approach :
        - Process corresponding nodes from both trees.
        - Check whether one corresponding node is null while the other isn't.
        - Enqueue left and right children in matching order.
        - Check that both queues are empty at the end.
    */
    static boolean isStructurallyIdenticalIterative(TreeNode root1, TreeNode root2) {
        if(root1 == null && root2 == null) return true;
        if(root1 == null || root2 == null) return false;
        Queue<TreeNode> queue1 = new LinkedList<>();
        Queue<TreeNode> queue2 = new LinkedList<>();
        queue1.offer(root1);
        queue2.offer(root2);
        while(!queue1.isEmpty() && !queue2.isEmpty()){
            TreeNode node1 = queue1.poll();
            TreeNode node2 = queue2.poll();
            if((node1!=null && node2==null)||(node2!=null && node1==null)) return false;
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
        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);
        root.left.left = new TreeNode(40);
        return root;
    }

    static TreeNode createTree3() {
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

        System.out.println(isStructurallyIdentical(
                createTree1(), createTree2())); // true

        System.out.println(isStructurallyIdentical(
                createTree1(), createTree3())); // false

        System.out.println(isStructurallyIdentical(
                null, null)); // true

        System.out.println(isStructurallyIdentical(
                null, createTree1())); // false

        System.out.println(isStructurallyIdentical(
                createSingleNode(5),
                createSingleNode(100))); // true

        System.out.println(isStructurallyIdentical(
                createSingleNode(5),
                null)); // false
        System.out.println("isStructurallyIdenticalIterative :");

        System.out.println(isStructurallyIdenticalIterative(
                createTree1(), createTree2())); // true

        System.out.println(isStructurallyIdenticalIterative(
                createTree1(), createTree3())); // false

        System.out.println(isStructurallyIdenticalIterative(
                null, null)); // true

        System.out.println(isStructurallyIdenticalIterative(
                null, createTree1())); // false

        System.out.println(isStructurallyIdenticalIterative(
                createSingleNode(5),
                createSingleNode(100))); // true

        System.out.println(isStructurallyIdenticalIterative(
                createSingleNode(5),
                null)); // false
        /*
        console o/p:
            true
            false
            true
            false
            true
            false
            isStructurallyIdenticalIterative :
            true
            false
            true
            false
            true
            false
        */
    }
}
