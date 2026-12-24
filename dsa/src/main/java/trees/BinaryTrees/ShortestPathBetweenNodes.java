
package trees.BinaryTrees;

import trees.TreeNode;
import java.util.*;

public class ShortestPathBetweenNodes {
    /*
    - LCA: O(n)
    - Two DFS searches: O(n) total asymptotically
    - Combining paths: O(h)
    - Overall: O(n) time
    - Auxiliary space: O(h) for traversal stacks and paths, excluding the returned list.
    - Assuming p and q are always present in the given tree
     */
    static List<Integer> shortestPath(
            TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) throw new IllegalArgumentException("Binary tree is empty");
        if(p ==null || q ==null) return new ArrayList<>();
        TreeNode lca = LowestCommonAncestor.lowestCommonAncestorOnePass(root, p, q);
        //System.out.println("LCA: " + lca);
        List<Integer> path = new LinkedList<>();
        List<TreeNode> pathOfP = findPath(lca,p);
        List<TreeNode> pathOfQ = findPath(lca,q);

        for(TreeNode node : pathOfP){
            path.addFirst(node.val);
        }
        for(TreeNode node : pathOfQ){
            if(node!=lca){
                path.addLast(node.val);
            }
        }
        return path;
    }
    static List<TreeNode> findPath(TreeNode lca,TreeNode target){
        TreeNode cur = lca,lastVisited = null;
        List<TreeNode> path = new LinkedList<>();
        Stack<TreeNode> stack = new Stack<>();
        while(cur!=null){
            stack.push(cur);
            path.add(cur);
            if(cur==target){
                break;
            }
            cur = cur.left;
            if(cur == null && !stack.isEmpty()) {
                TreeNode processing = stack.peek();
                while(processing!=null &&((processing.right == null) || (lastVisited != null && lastVisited == processing.right))){
                    TreeNode processed =  stack.pop();
                    path.removeLast();
                    lastVisited = processed;
                    if(stack.isEmpty()) break;
                    processing = stack.peek();
                }
                if(processing!= null){
                    cur=processing.right;
                }
            }
        }
        return path;
    }

    static TreeNode createTree() {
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

    static void test(String name, TreeNode root,
                     TreeNode p, TreeNode q,
                     List<Integer> expected) {

        List<Integer> result = shortestPath(root, p, q);

        System.out.println(name);
        System.out.println("Expected: " + expected);
        System.out.println("Actual:   " + result);
        System.out.println("-------------------------");
    }
    static void testSampleTree() {
        TreeNode root = createTree();
        test("Path across root",
                root, root.left.left, root.right.right,
                Arrays.asList(4, 2, 1, 3, 7));

        test("Path within same subtree",
                root, root.left.left, root.left.right,
                Arrays.asList(4, 2, 5));

        test("Root to descendant",
                root, root, root.right.left,
                Arrays.asList(1, 3, 6));

        test("Parent to child",
                root, root.left, root.left.right,
                Arrays.asList(2, 5));

        test("Same node",
                root, root.left, root.left,
                Arrays.asList(2));
    }
    static void testLeftSkewedTree() {
        TreeNode root = createLeftSkewedTree();
        test("Null target",
                root, root.left.left, null,
                new ArrayList<>());

        test("Path within same subtree",
                root, root.left.left, root.left,
                Arrays.asList(3,2));

        test("Root to descendant",
                root, root, root.left.left,
                Arrays.asList(1,2,3));

        test("Parent to child",
                root, root.left, root.left.left,
                Arrays.asList(2, 3));

        test("Same node",
                root, root.left, root.left,
                Arrays.asList(2));
    }
    static void testRightSkewedTree() {
        TreeNode root = createRightSkewedTree();
        test("Null target",
                root, root.right.right, null,
                new ArrayList<>());

        test("Path within same subtree",
                root, root.right.right, root.right,
                Arrays.asList(3,2));

        test("Root to descendant",
                root, root, root.right.right,
                Arrays.asList(1, 2, 3));

        test("Parent to child",
                root, root.right, root.right.right,
                Arrays.asList(2, 3));

        test("Same node",
                root, root.right, root.right,
                Arrays.asList(2));
    }

    static void main() {

        testSampleTree();
        System.out.println("=============================");
        testLeftSkewedTree();
        System.out.println("=============================");
        testRightSkewedTree();
        System.out.println("=============================");
        TreeNode root =new TreeNode(10);
        test("Single node", root,root,root,Arrays.asList(10));
        System.out.println("=============================");
        test("Single node", root,null,null,new ArrayList<>());
        System.out.println("=============================");
        try {
            test("Empty tree", null, new TreeNode(5), new TreeNode(6), null);
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("=============================");



        /*
        console o/p:
            Path across root
            Expected: [4, 2, 1, 3, 7]
            Actual:   [4, 2, 1, 3, 7]
            -------------------------
            Path within same subtree
            Expected: [4, 2, 5]
            Actual:   [4, 2, 5]
            -------------------------
            Root to descendant
            Expected: [1, 3, 6]
            Actual:   [1, 3, 6]
            -------------------------
            Parent to child
            Expected: [2, 5]
            Actual:   [2, 5]
            -------------------------
            Same node
            Expected: [2]
            Actual:   [2]
            -------------------------
            =============================
            Path across root
            Expected: []
            Actual:   []
            -------------------------
            Path within same subtree
            Expected: [3, 2]
            Actual:   [3, 2]
            -------------------------
            Root to descendant
            Expected: [1, 2, 3]
            Actual:   [1, 2, 3]
            -------------------------
            Parent to child
            Expected: [2, 3]
            Actual:   [2, 3]
            -------------------------
            Same node
            Expected: [2]
            Actual:   [2]
            -------------------------
            =============================
            Path across root
            Expected: []
            Actual:   []
            -------------------------
            Path within same subtree
            Expected: [3, 2]
            Actual:   [3, 2]
            -------------------------
            Root to descendant
            Expected: [1, 2, 3]
            Actual:   [1, 2, 3]
            -------------------------
            Parent to child
            Expected: [2, 3]
            Actual:   [2, 3]
            -------------------------
            Same node
            Expected: [2]
            Actual:   [2]
            -------------------------
            =============================
            Single node
            Expected: [10]
            Actual:   [10]
            -------------------------
            =============================
            Single node
            Expected: []
            Actual:   []
            -------------------------
            =============================
            BST is empty
            =============================
        */
    }
}
