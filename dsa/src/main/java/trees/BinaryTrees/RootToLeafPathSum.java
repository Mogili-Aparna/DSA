
package trees.BinaryTrees;

import trees.TreeNode;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class RootToLeafPathSum {

    static boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null) return false;
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = root,lastVisited = null;
        int sum = 0;
        while(current!=null){
            if(current.left == null && current.right == null
                    && sum + current.val == targetSum) {
                return true;
            }
            stack.push(current);
            sum+=current.val;
            current = current.left;
            while(current == null && !stack.isEmpty()) {
                TreeNode processing = stack.peek();
                while(processing!=null &&((processing.right == null) || (lastVisited != null && lastVisited == processing.right))){
                    TreeNode processed =  stack.pop();
                    sum -= processed.val;
                    lastVisited = processed;
                    processing = stack.peek();
                }
                if(processing!= null){
                    current=processing.right;
                }
            }
        }
        return false;
    }

    static TreeNode createTree() {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(4);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(11);
        root.left.left.left = new TreeNode(7);
        root.left.left.right = new TreeNode(2);
        root.right.left = new TreeNode(13);
        root.right.right = new TreeNode(4);
        root.right.right.right = new TreeNode(1);
        return root;
    }

    public static void main(String[] args) {
        TreeNode root = createTree();

        System.out.println(hasPathSum(root, 22)); // true
        System.out.println(hasPathSum(root, 26)); // true
        System.out.println(hasPathSum(root, 18)); // true
        System.out.println(hasPathSum(root, 5));  // false

        System.out.println(hasPathSum(new TreeNode(10), 10)); // true
        System.out.println(hasPathSum(new TreeNode(10), 5));  // false
        System.out.println(hasPathSum(null, 0));              // false
        /*
        console o/p:
            true
            true
            true
            false
            true
            false
            false
        */
    }
}
