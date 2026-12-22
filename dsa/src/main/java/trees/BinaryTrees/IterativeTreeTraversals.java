package trees.BinaryTrees;

import trees.TreeNode;

import java.util.*;

/*
Complexity
Traversal	Time	Auxiliary space
Preorder	O(n)	O(h)
Inorder	    O(n)	O(h)
Postorder	O(n)	O(h)
*/
public class IterativeTreeTraversals {
    static List<Integer> preorderIterative(TreeNode root) {
        if(root == null) return new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>();
        stack.push(root);
        while(!stack.isEmpty()){
            TreeNode node = stack.pop();
            result.add(node.val);
            if(node.right != null) stack.push(node.right);
            if(node.left != null) stack.push(node.left);
        }
        return result;
    }
    /*
    1. The outer loop keeps pushing nodes while travelling left.
    2. Once current becomes null, the inner loop starts popping.
    3. Each popped node is printed.
    4. You then move to its right child.
    5. If that right child exists, the outer loop explores its leftmost path.
    6. If it doesn't exist, you continue popping ancestors.
    Complexity:
       - Time: O(n)
       - Auxiliary space: O(h), where h is the tree height.
    * */
    static List<Integer> inorderIterative(TreeNode root) {
        if(root == null) return new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>();
        TreeNode current = root;
        while(current!=null){
            stack.push(current);
            current = current.left;
            while(current == null && !stack.isEmpty()) {
                TreeNode node = stack.pop();
                result.add(node.val);
                current = node.right;
            }
        }
        return result;
    }
    static List<Integer> postorderIterative(TreeNode root) {
        if(root == null) return new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>();
        TreeNode current = root,lastVisited = null;
        while(current!=null){
            stack.push(current);
            current = current.left;
            while(current == null && !stack.isEmpty()) {
                TreeNode processing = stack.peek();
                while(processing!=null &&((processing.right == null) || (lastVisited != null && lastVisited == processing.right))){
                    TreeNode processed =  stack.pop();
                    lastVisited = processed;
                    result.add(processed.val);
                    processing = stack.peek();
                }
                if(processing!= null){
                    current=processing.right;
                }
            }
        }
        return result;
    }
    static List<Integer> levelOrderTraversal(TreeNode root) {
        if(root == null) return new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        List<Integer> result = new ArrayList<>();
        while(!queue.isEmpty()){
            TreeNode node = queue.poll();
            if(node!=null) {
                result.add(node.val);
                queue.add(node.left);
                queue.add(node.right);
            }
        }
        return result;
    }
    static List<Integer> reverseLevelOrderTraversal(TreeNode root) {
        if(root == null) return new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        List<Integer> result = new LinkedList<>();
        while(!queue.isEmpty()){
            TreeNode node = queue.poll();
            if(node!=null) {
                result.addFirst(node.val);
                queue.add(node.left);
                queue.add(node.right);
            }
        }
        return result;
    }
    static List<Integer> reverseLevelOrderTraversal2(TreeNode root) {
        if(root == null) return new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        List<Integer> result = new LinkedList<>();
        while(!queue.isEmpty()){
           TreeNode  node = queue.poll();
           if(node!=null) {
               stack.push(node);
               if (node.right != null) {
                   queue.offer(node.right);
               }
               if (node.left != null) {
                   queue.offer(node.left);
               }
           }
        }
        while(!stack.isEmpty()){
            result.add(stack.pop().val);
        }
        return result;
    }
    /*
    1. stack1 processes the current level.
    2. stack2 collects nodes for the next level.
    3. isLeft determines the order in which children are pushed.
    4. Once stack1 is empty, swap the stacks and reverse the direction.
    Time	        O(n)
    Auxiliary space	O(n)
    */
    static List<Integer> zigzagTraversal(TreeNode root) {
        if(root == null) return new ArrayList<>();
        Deque<TreeNode> stack1 = new ArrayDeque<>();
        Deque<TreeNode> stack2 = new ArrayDeque<>();
        boolean isLeft = true;
        stack1.push(root);
        List<Integer> result = new LinkedList<>();
        while(!stack1.isEmpty()){
            TreeNode  node = stack1.pop();
            if(node!=null) {
                result.add(node.val);
                if(isLeft){
                    if (node.left != null) {
                        stack2.push(node.left);
                    }
                    if (node.right != null) {
                        stack2.push(node.right);
                    }
                }
                else {
                    if (node.right != null) {
                        stack2.push(node.right);
                    }
                    if (node.left != null) {
                        stack2.push(node.left);
                    }
                }

            }
            if(stack1.isEmpty()){
                isLeft = !isLeft;
                stack1 = stack2;
                stack2 = new ArrayDeque<>();
            }
        }
        return result;
    }
    /*
     Morris Traversal rules
        There are only two cases:

        Case 1: Current has no left child
        - Visit current.(store in result)
        - Move to current.right.
        Case 2: Current has a left child
        - Find the rightmost node in the left subtree (inorder predecessor).
        - If predecessor.right is null:
          - Create temporary thread to current.
          - Move current to current.left.
        - If predecessor.right already points to current:
          - Remove the thread.
          - Visit current.
          - Move current to current.right.
        That's the entire traversal!
     */

    static List<Integer> morrisTraversal(TreeNode root) {
            if(root == null) return new ArrayList<>();
            List<Integer> result = new ArrayList<>();
            TreeNode current = root;
            while(current != null){
                if(current.left ==null){
                    result.add(current.val);
                    current = current.right;
                }
                else{
                    TreeNode rightMost = current.left;
                    while(rightMost.right!=null && rightMost.right!=current){
                        rightMost = rightMost.right;
                    }
                    if(rightMost.right==null){
                        rightMost.right = current;
                        current = current.left;
                    }
                    else{
                      rightMost.right = null;
                      result.add(current.val);
                      current = current.right;
                    }
                }
            }
            return result;
    }
    static void printResult(String testName, TreeNode root) {
        System.out.println(testName + "-preorderIterative: " + preorderIterative(root));
        System.out.println(testName + "-inorderIterative: " + inorderIterative(root));
        System.out.println(testName + "-postorderIterative: " + postorderIterative(root));
        System.out.println(testName + "-levelOrderTraversal: " + levelOrderTraversal(root));
        System.out.println(testName + "-reverseLevelOrderTraversal: " + reverseLevelOrderTraversal(root));
        System.out.println(testName + "-reverseLevelOrderTraversal2: " + reverseLevelOrderTraversal2(root));
        System.out.println(testName + "-zigzagTraversal: " + zigzagTraversal(root));
        System.out.println(testName + "-morrisTraversal: " + morrisTraversal(root));
    }

    static TreeNode createExampleTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        return root;
    }

    static TreeNode createLeftSkewedTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.left.left = new TreeNode(3);
        return root;
    }

    static TreeNode createRightSkewedTree() {
        TreeNode root = new TreeNode(1);
        root.right = new TreeNode(2);
        root.right.right = new TreeNode(3);
        return root;
    }

    static void main(String[] args) {

        printResult("Example tree", createExampleTree());

        printResult("Single node", new TreeNode(10));

        printResult("Empty tree", null);

        printResult("Left skewed", createLeftSkewedTree());

        printResult("Right skewed", createRightSkewedTree());

        /*
        console o/p:
            Example tree-preorderIterative: [1, 2, 4, 5, 3, 6, 7]
            Example tree-inorderIterative: [4, 2, 5, 1, 6, 3, 7]
            Example tree-postorderIterative: [4, 5, 2, 6, 7, 3, 1]
            Example tree-levelOrderTraversal: [1, 2, 3, 4, 5, 6, 7]
            Example tree-reverseLevelOrderTraversal: [7, 6, 5, 4, 3, 2, 1]
            Example tree-reverseLevelOrderTraversal2: [4, 5, 6, 7, 2, 3, 1]
            Example tree-zigzagTraversal: [1, 3, 2, 4, 5, 6, 7]
            Example tree-morrisTraversal: [4, 2, 5, 1, 6, 3, 7]
            Single node-preorderIterative: [10]
            Single node-inorderIterative: [10]
            Single node-postorderIterative: [10]
            Single node-levelOrderTraversal: [10]
            Single node-reverseLevelOrderTraversal: [10]
            Single node-reverseLevelOrderTraversal2: [10]
            Single node-zigzagTraversal: [10]
            Single node-morrisTraversal: [10]
            Empty tree-preorderIterative: []
            Empty tree-inorderIterative: []
            Empty tree-postorderIterative: []
            Empty tree-levelOrderTraversal: []
            Empty tree-reverseLevelOrderTraversal: []
            Empty tree-reverseLevelOrderTraversal2: []
            Empty tree-zigzagTraversal: []
            Empty tree-morrisTraversal: []
            Left skewed-preorderIterative: [1, 2, 3]
            Left skewed-inorderIterative: [3, 2, 1]
            Left skewed-postorderIterative: [3, 2, 1]
            Left skewed-levelOrderTraversal: [1, 2, 3]
            Left skewed-reverseLevelOrderTraversal: [3, 2, 1]
            Left skewed-reverseLevelOrderTraversal2: [3, 2, 1]
            Left skewed-zigzagTraversal: [1, 2, 3]
            Left skewed-morrisTraversal: [3, 2, 1]
            Right skewed-preorderIterative: [1, 2, 3]
            Right skewed-inorderIterative: [1, 2, 3]
            Right skewed-postorderIterative: [3, 2, 1]
            Right skewed-levelOrderTraversal: [1, 2, 3]
            Right skewed-reverseLevelOrderTraversal: [3, 2, 1]
            Right skewed-reverseLevelOrderTraversal2: [3, 2, 1]
            Right skewed-zigzagTraversal: [1, 2, 3]
            Right skewed-morrisTraversal: [1, 2, 3]
        */
    }
}