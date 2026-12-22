
package trees.BinaryTrees;

import trees.TreeNode;
import java.util.*;

public class MaximumLevelSum {
    /*
    1. Level-by-level processing: int size = queue.size() before the for loop ensures that only the current level is processed.
    2. Sum calculation: reset sum = 0 for every level.
    3. Negative values: Initializing maxLevelSum with Integer.MIN_VALUE correctly handles trees where every node is negative.
    4. Tie-breaking: Using sum > maxLevelSum rather than >= preserves the earliest level when sums are equal.
    5. Skewed trees: tested Both left and right skewed
    - Time: O(n) — every node is visited once.
    - Auxiliary space: O(w) — where w is maximum width of the tree.
    */
    static int maxLevelSum(TreeNode root) {
        if(root == null) return 0;
        int maxLevelSum = Integer.MIN_VALUE;
        int maxLevel = 0;
        int level =0;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()){
            int size = queue.size();
            int sum = 0;
            level++;
            for(int i=0; i<size; i++){
                TreeNode node = queue.poll();
                if(node.left != null) queue.add(node.left);
                if(node.right != null) queue.add(node.right);
                sum += node.val;
            }
            if(sum > maxLevelSum) {
                maxLevelSum = sum;
                maxLevel = level;
            }
        }
        return maxLevel;
    }

    static TreeNode createTree1() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(7);
        root.right = new TreeNode(0);
        root.left.left = new TreeNode(7);
        root.left.right = new TreeNode(-8);
        return root;
    }

    // Maximum sum occurs at level 1
    static TreeNode createTree2() {
        TreeNode root = new TreeNode(-1);
        root.left = new TreeNode(-2);
        root.right = new TreeNode(-3);
        return root;
    }

    // Tie between levels 2 and 3: return level 2
    static TreeNode createTree3() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(0);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(1);
        return root;
    }

    // Left-skewed tree
    static TreeNode createTree4() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.left.left = new TreeNode(3);
        root.left.left.left = new TreeNode(4);
        return root;
    }

    // Right-skewed tree
    static TreeNode createTree5() {
        TreeNode root = new TreeNode(5);
        root.right = new TreeNode(10);
        root.right.right = new TreeNode(15);
        return root;
    }

    static TreeNode createSingleNode() {
        return new TreeNode(42);
    }

    public static void main(String[] args) {

        System.out.println(maxLevelSum(createTree1())); // 2

        System.out.println(maxLevelSum(createTree2())); // 1

        System.out.println(maxLevelSum(createTree3())); // 2

        System.out.println(maxLevelSum(createTree4())); // 4

        System.out.println(maxLevelSum(createTree5())); // 3

        System.out.println(maxLevelSum(createSingleNode())); // 1

        System.out.println(maxLevelSum(null)); // 0 (our convention)
    }
}
