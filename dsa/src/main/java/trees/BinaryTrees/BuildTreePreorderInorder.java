package trees.BinaryTrees;

import trees.TreeNode;

import java.util.*;
/*
Metric	            Linear search	HashMap
Build lookup map	    —	            O(n)
Root index lookup	O(n)	        O(1) average
Total time	        O(n²) worst	    O(n) average
Auxiliary space	    O(h)	        O(n + h) = O(n)
*/
public class BuildTreePreorderInorder {
    
    static TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<inorder.length;i++)
            map.put(inorder[i],i);
       return buildTree(preorder,  0, inorder.length-1, 0,map);
    }
    //O(n),O(h+n)
    /*
        preorder - root,left,right in order- left , root,right.. so first node in preorder is always root.
        1. Build the HashMap once using inorder values and their indices.find root from preorder.
        2. Retrieve the root's inorder index in average O(1).
        3. Calculate left subtree size.
        4. Calculate the correct preorder starting index for the right subtree.
        5. Recursively construct both subtrees.
    */
    static TreeNode buildTree(int[] preorder,int start,int end,int preOrderStart,HashMap<Integer,Integer> map) {
        if (start > end || preOrderStart >= preorder.length) {
            return null;
        }
        TreeNode root = new TreeNode(preorder[preOrderStart]);
        int in_rootIndex =map.get(preorder[preOrderStart]);
        int leftSubTreeSize = in_rootIndex-start;
        int rightSubTreeSize = preOrderStart+(leftSubTreeSize)+1;
        root.left = buildTree(preorder, start, in_rootIndex-1, preOrderStart+1,map);//for preOrder,Skip one element (the root) to reach the left subtree.
        root.right = buildTree(preorder, in_rootIndex+1, end, rightSubTreeSize,map);//for preOrder,Skip the root plus all left-subtree elements to reach the right subtree.
        return root;
    }
    //O(n)
    private static int search(int val,int[] inorder,int start,int end) {
        for (int i = start; i <= end; i++) {
            if (inorder[i] == val) {
                return i;
            }
        }
        return -1;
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

    static void test(String name, int[] preorder, int[] inorder) {
        System.out.println(name);
        TreeNode root = buildTree(preorder, inorder);

        System.out.print("Preorder: ");
        printPreorder(root);

        System.out.print("\nInorder:  ");
        printInorder(root);

        System.out.println("\n--------------------");
    }

    static void main() {
        test("Example 1",
                new int[]{3, 9, 20, 15, 7},
                new int[]{9, 3, 15, 20, 7});

        test("Example 2",
                new int[]{1, 2, 4, 5, 3},
                new int[]{4, 2, 5, 1, 3});

        test("Single TreeNode",
                new int[]{10},
                new int[]{10});

        test("Left-skewed tree",
                new int[]{3, 2, 1},
                new int[]{1, 2, 3});

        test("Right-skewed tree",
                new int[]{1, 2, 3},
                new int[]{1, 2, 3});

        test("Empty tree",
                new int[]{},
                new int[]{});
        /*
        console o/p:
            Example 1
            Preorder: 3 9 20 15 7
            Inorder:  9 3 15 20 7
            --------------------
            Example 2
            Preorder: 1 2 4 5 3
            Inorder:  4 2 5 1 3
            --------------------
            Single TreeNode
            Preorder: 10
            Inorder:  10
            --------------------
            Left-skewed tree
            Preorder: 3 2 1
            Inorder:  1 2 3
            --------------------
            Right-skewed tree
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
