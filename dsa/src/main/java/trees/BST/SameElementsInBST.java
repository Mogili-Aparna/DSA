
package trees.BST;

import trees.TreeNode;
import java.util.*;
/*
Metric	                HashMap	            Inorder
Time	                O(n + m) average	O(n + m)
Auxiliary space	        O(u + h1 + h2)	    O(n + m + h1 + h2)
Handles duplicates	    Yes	                Yes
Depends on BST property	No	                Yes, for sorted-order reasoning
Different structures	Yes	                Yes
*/
public class SameElementsInBST {

    // Approach 1: Using HashMap
    //works even for arbitrary binary trees, not just BSTs.
    /*
        1. Traverse Tree 1 and record each value's frequency.
        2. Traverse Tree 2 and decrement the corresponding frequency.
        3. If a frequency becomes zero, remove that entry.
        4. If a frequency becomes negative, return false.
        5. At the end, an empty map means both trees contain exactly the same elements.
        - Time: O(n + m) average.
        - Auxiliary space: O(u), where u is the number of distinct values in Tree 1, plus O(h) traversal stack space.
    */
    static boolean sameElementsUsingMap(TreeNode root1, TreeNode root2) {
        HashMap<Integer,Integer> map = new HashMap<>();//O(n)
        Stack<TreeNode> stack = new Stack<>();//O(n+m)
        stack.push(root1);
        while(!stack.isEmpty()){
            TreeNode node = stack.pop();
            if(node!=null){
                map.put(node.getVal(),map.getOrDefault(node.getVal(),0)+1);
                stack.push(node.right);
                stack.push(node.left);
            }
        }
        stack.push(root2);
        while(!stack.isEmpty()){
            TreeNode node = stack.pop();
            if(node!=null){
                int fc = map.getOrDefault(node.getVal(),0)-1;
                if(fc == 0){
                    map.remove(node.getVal());
                }
                if(fc<0){
                    return false;
                }
                stack.push(node.left);
                stack.push(node.right);
            }
        }
        return map.isEmpty();
    }

    // Approach 2: Using inorder traversal
    /*
    - Generate inorder sequences.
    - Compare their sizes.
    - Compare corresponding elements.
    - Return false on the first mismatch.
    - Time: O(n + m).
    - Auxiliary space: O(n + m + h1 + h2), including both lists and recursion stacks.
     */
    static boolean sameElementsUsingInorder(TreeNode root1, TreeNode root2) {
        List<Integer> in_root1=new ArrayList<>();
        inorder(root1,in_root1);
        List<Integer> in_root2=new ArrayList<>();
        inorder(root2,in_root2);
        if(in_root1.size()!=in_root2.size()){
            return false;
        }
        for(int i=0;i<in_root1.size();i++){
            if(!in_root1.get(i).equals(in_root2.get(i))){
                return false;
            }
        }
        return true;
    }

    static void inorder(TreeNode root, List<Integer> result) {
        if(root==null){
            return;
        }
        inorder(root.left, result);
        result.add(root.val);
        inorder(root.right, result);
    }

    static void test(String name, TreeNode root1, TreeNode root2,
                     boolean expected) {

        System.out.println("\n" + name);
        System.out.println("Expected: " + expected);

        System.out.println("Using Map: "
                + sameElementsUsingMap(root1, root2));

        System.out.println("Using Inorder: "
                + sameElementsUsingInorder(root1, root2));

        System.out.println("--------------------------");
    }

    static TreeNode createTree1() {
        //       5
        //      / \
        //     3   7
        //    /
        //   2

        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(2);
        return root;
    }

    static TreeNode createTree2() {
        //       3
        //      / \
        //     2   5
        //          \
        //           7

        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(2);
        root.right = new TreeNode(5);
        root.right.right = new TreeNode(7);
        return root;
    }

    static TreeNode createTree3() {
        //       5
        //      / \
        //     3   8
        //    /
        //   2

        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(2);
        return root;
    }

    static TreeNode createTreeWithDuplicates1() {
        //       5
        //      / \
        //     3   7
        //    /
        //   3

        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(3);
        return root;
    }

    static TreeNode createTreeWithDuplicates2() {
        //       5
        //      / \
        //     3   7
        //         /
        //        7

        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(7);
        root.right.left = new TreeNode(7);
        return root;
    }

    static void main() {

        test("Same elements, different structures",
                createTree1(), createTree2(), true);

        test("Different elements",
                createTree1(), createTree3(), false);

        test("Both empty trees",
                null, null, true);

        test("One empty tree",
                createTree1(), null, false);

        test("Both single-node trees",
                new TreeNode(10), new TreeNode(10), true);

        test("Duplicate values with different frequencies",
                createTreeWithDuplicates1(),
                createTreeWithDuplicates2(), false);
    }
}
