
package trees.BinaryTrees;

import trees.TreeNode;
import java.util.*;

public class PrintAncestors {

    static List<Integer> printAncestors(TreeNode root, int target) {
        List<Integer> result = new ArrayList<>();
        if(root == null) return result;
        findAncestors(root,target,result);
        Collections.reverse(result);
        return result;
    }

    private static boolean findAncestors(TreeNode root, int target, List<Integer> result) {
        if(root == null) return false;
        if(root.val == target) return true;
        if(findAncestors(root.left,target,result)) {
            result.add(root.val);
            return true;
        }
        else if(findAncestors(root.right,target,result)) {
            result.add(root.val);
            return true;
        }
        return false;
    }
    /*
        - stack maintains the current ancestor path.
        - lastVisited helps determine whether a node's right subtree has already been processed.
        - When the target is found, popping the stack retrieves its ancestors.
        - result.addFirst() puts them directly into root-to-parent order, so you don't need Collections.reverse().
    * */
    public static List<Integer> printAncestorsIterative(TreeNode root, int target) {
        if(root == null) return new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>();
        TreeNode current = root,lastVisited = null;
        while(current!=null){
            if(current.val==target){
                while(!stack.isEmpty()){
                    result.addFirst(stack.pop().val);
                }
                return result;
            }
            stack.push(current);
            current = current.left;
            while(current == null && !stack.isEmpty()) {
                TreeNode processing = stack.peek();
                while(processing!=null &&((processing.right == null) || (lastVisited != null && lastVisited == processing.right))){
                    TreeNode processed =  stack.pop();
                    lastVisited = processed;
                    processing = stack.peek();
                }
                if(processing!= null){
                    current=processing.right;
                }
            }
        }
        return result;
    }

    static TreeNode createTree1() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.left.right.left = new TreeNode(6);
        return root;
    }

    static TreeNode createTreeWithDuplicates() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(2);
        root.left.left = new TreeNode(3);
        root.right.right = new TreeNode(4);
        return root;
    }

    static TreeNode createSingleNode() {
        return new TreeNode(10);
    }

    public static void main(String[] args) {

        System.out.println(printAncestors(createTree1(), 6));
        // [1, 2, 5]

        System.out.println(printAncestors(createTree1(), 4));
        // [1, 2]

        System.out.println(printAncestors(createTree1(), 3));
        // [1]

        System.out.println(printAncestors(createTree1(), 1));
        // []

        System.out.println(printAncestors(createTree1(), 99));
        // []

        System.out.println(printAncestors(
                createTreeWithDuplicates(), 2));
        // [] (first matching node is a child of root)

        System.out.println(printAncestors(
                createSingleNode(), 10));
        // []

        System.out.println(printAncestors(null, 10));
        // []

        System.out.println("Iterative :");
        System.out.println(printAncestorsIterative(createTree1(), 6));
        // [1, 2, 5]
        System.out.println(printAncestorsIterative(createTree1(), 4));
        // [1, 2]

        System.out.println(printAncestorsIterative(createTree1(), 3));
        // [1]

        System.out.println(printAncestorsIterative(createTree1(), 1));
        // []

        System.out.println(printAncestorsIterative(createTree1(), 99));
        // []

        System.out.println(printAncestorsIterative(
                createTreeWithDuplicates(), 2));
        // [] (first matching node is a child of root)

        System.out.println(printAncestorsIterative(
                createSingleNode(), 10));
        // []

        System.out.println(printAncestorsIterative(null, 10));
        // []
        /*console o/p:
            [1, 2, 5]
            [1, 2]
            [1]
            []
            []
            [1]
            []
            []
            Iterative :
            [1, 2, 5]
            [1, 2]
            [1]
            []
            []
            [1]
            []
            []
        */
    }
}
