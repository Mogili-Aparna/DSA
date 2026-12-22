
package trees.BinaryTrees;

import trees.TreeNode;
import java.util.*;

public class BuildTreePostorderInorder {
    /*
        Metric	            Complexity
        Build HashMap	    O(n)
        Lookup root index	O(1) average
        Construct all nodes	O(n) average
        Total time	        O(n) average
        Auxiliary space	    O(n)
    */
    static TreeNode buildTree(int[] inorder, int[] postorder) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return buildTree(postorder,0,inorder.length-1,postorder.length-1,map);
    }
    /*
        postOrder left right root
        inorder left root right
        0, 1, 2,  3,  4
        9, 3, 15, 20, 7
        9, 15, 7, 20, 3
        The last element of postorder is the root.
        When processing postorder backwards, last element is always the root


    */
    private static TreeNode buildTree(int[] postorder, int start, int end, int postOrderStart, HashMap<Integer, Integer> map) {
        if(start>end || postOrderStart<0){
            return null;
        }
        TreeNode root = new TreeNode(postorder[postOrderStart]);
        int in_root_index = map.get(root.getVal());
        int rightSubTreeSize = end - in_root_index;
        int leftSubTreeSize = postOrderStart - rightSubTreeSize-1;
        root.left = buildTree(postorder,start,in_root_index-1,leftSubTreeSize,map);
        root.right = buildTree(postorder,in_root_index+1,end,postOrderStart-1,map);
        return root;
    }

    static void printPreorder(TreeNode root) {
        if (root == null) return;
        System.out.print(root.val + " ");
        printPreorder(root.left);
        printPreorder(root.right);
    }

    static void printInorder(TreeNode root) {
        if (root == null) return;
        printInorder(root.left);
        System.out.print(root.val + " ");
        printInorder(root.right);
    }

    static void test(String name, int[] inorder, int[] postorder) {
        System.out.println(name);
        TreeNode root = buildTree(inorder, postorder);

        System.out.print("Preorder: ");
        printPreorder(root);

        System.out.print("\nInorder:  ");
        printInorder(root);

        System.out.println("\n--------------------");
    }

    static void main() {
        test("Example 1",
                new int[]{9, 3, 15, 20, 7},
                new int[]{9, 15, 7, 20, 3});

        test("Example 2",
                new int[]{4, 2, 5, 1, 3},
                new int[]{4, 5, 2, 3, 1});

        test("Single node",
                new int[]{10},
                new int[]{10});

        test("Left-skewed",
                new int[]{1, 2, 3},
                new int[]{1, 2, 3});

        test("Right-skewed",
                new int[]{1, 2, 3},
                new int[]{3, 2, 1});

        test("Empty tree",
                new int[]{},
                new int[]{});
        /*
        CONSOLE O/P:
            Example 1
            Preorder: 3 9 20 15 7
            Inorder:  9 3 15 20 7
            --------------------
            Example 2
            Preorder: 1 2 4 5 3
            Inorder:  4 2 5 1 3
            --------------------
            Single node
            Preorder: 10
            Inorder:  10
            --------------------
            Left-skewed
            Preorder: 3 2 1
            Inorder:  1 2 3
            --------------------
            Right-skewed
            Preorder: 1 2 3
            Inorder:  1 2 3
            --------------------
            Empty tree
            Preorder:
            Inorder:
            --------------------

        */
    }
}
