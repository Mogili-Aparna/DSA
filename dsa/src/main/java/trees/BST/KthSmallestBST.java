
package trees.BST;

import trees.TreeNode;
import java.util.*;
/*
    Metric	            Approach 1	Approach 2
    Time	            O(n)	    O(h + k)
    Auxiliary space	    O(n + h)	O(h)
    Stores all nodes?	Yes	        No
    Stops at kth?	    No	        Yes
*/
public class KthSmallestBST {
    /*
        Operation	        Complexity
        Inorder traversal	O(n)
        Store all values	O(n)
        Retrieve kth value	O(1)
        Total time	        O(n)
        Auxiliary space	    O(n + h) = O(n)
    */
    static int kthSmallest(TreeNode root, int k) {
        if(root == null) {
            throw new NoSuchElementException("BST is empty");
        }
        List<Integer> res = new ArrayList<>();
        inorder(root,res);
        if(k<=0 || k>res.size()){
            throw new IllegalArgumentException("invalid k");
        }
        return res.get(k-1);
    }
    //O(n),O(h)
    static void inorder(TreeNode root,List<Integer> res){
        if(root==null){
            return;
        }
        inorder(root.left,res);
        res.add(root.val);
        inorder(root.right,res);
    }
    static class Smallest{
        int index;
        int value;
        boolean found;
    }
    /*
        > using a result holder to propagate information and stop recursive traversal early.

        Metric	                Optimized approach
        Time	                O(h + k)
        Auxiliary space	        O(h)
        Extra list	            No
        Stops after kth node	Yes
    */
    static int kthSmallestOpt(TreeNode root, int k){
        if(root == null) {
            throw new NoSuchElementException("BST is empty");
        }
        if(k<=0){
            throw new IllegalArgumentException("invalid k");
        }
        Smallest smallest = new Smallest();
        inorder(root,smallest,k);
        if(!smallest.found){
            throw new IllegalArgumentException("invalid k");
        }
        return smallest.value;
    }
    static void inorder(TreeNode root,Smallest smallest,int k){
        if(root==null){
            return;
        }

        inorder(root.left,smallest,k);

        if (smallest.index >= k) {
            return;
        };

        smallest.index+=1;
        if(smallest.index == k) {
            smallest.value=root.val;
            smallest.found=true;
            return;
        }
        inorder(root.right,smallest,k);
    }
    static void test(String name, TreeNode root, int k) {
        System.out.println(name + ": k = " + k);
        System.out.println("Result: " + kthSmallest(root, k));
        System.out.println("--------------------");
        System.out.println("optimized :");
        System.out.println(name + ": k = " + k);
        System.out.println("Result: " + kthSmallestOpt(root, k));
        System.out.println("=====================");

    }
    /*
                5
               / \
              3   6
             / \ / \
            2  4
           /
          1
    */
    static void main() {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.left.left.left = new TreeNode(1);

        test("Example 1", root, 3); // 3
        test("Smallest", root, 1);  // 1
        test("Largest", root, 6);   // 6
        test("Middle", root, 4);    // 4
        try {
            test("Invalid k", root, 7);
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            test("Empty tree", null, 1);
        }
        catch (NoSuchElementException e) {
            System.out.println(e.getMessage());
        }
        /*
        Console O/p:
            Example 1: k = 3
            Result: 3
            --------------------
            optimized :
            Example 1: k = 3
            Result: 0
            =====================
            Smallest: k = 1
            Result: 1
            --------------------
            optimized :
            Smallest: k = 1
            Result: 0
            =====================
            Largest: k = 6
            Result: 6
            --------------------
            optimized :
            Largest: k = 6
            Result: 0
            =====================
            Middle: k = 4
            Result: 4
            --------------------
            optimized :
            Middle: k = 4
            Result: 0
            =====================
            Invalid k: k = 7
            invalid k
            Empty tree: k = 1
            BST is empty
        */
    }
}
