
package trees.BST;

import trees.TreeNode;
/*
Metric	        Recursive	Iterative
Time	        O(h)	    O(h)
Auxiliary space	O(h)	    O(1)
Balanced BST	O(log n)	O(log n)
Skewed BST	    O(n)	    O(n)
*/
public class LowestCommonAncestorBST {
    /*
        Time	            O(h)
        Auxiliary space	    O(h) recursion stack
        Balanced BST	    O(log n)
        Skewed BST	        O(n)
        Here, h is the height of the tree.
    */
    static TreeNode lowestCommonAncestor(
            TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return null;//Handles an empty subtree.
        if(root == p || root == q) return root;//Handles the case where the current node itself is one of the given nodes.
        if(p.val < root.val && q.val < root.val){//Both nodes are smaller than root
            return lowestCommonAncestor(root.left,p,q);//Both nodes must be in the left subtree.
        }
        else if(p.val > root.val && q.val > root.val){//Both nodes are greater than root
           return lowestCommonAncestor(root.right,p,q);//Both must be in the right subtree.
        }
        return root;//If neither of the previous conditions holds,
        // the nodes lie on opposite sides, or one of them is the current node.
        // Therefore, the current node is their LCA.
    }
    static TreeNode lowestCommonAncestorIterative(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return null;
        TreeNode current = root;
        while(current != null){
            if(current==p || current==q) return current;
            if(current.val < p.val && current.val < q.val){
                current = current.right;
            }
            else if(current.val > p.val && current.val > q.val){
                current = current.left;
            }
            else{
                break;
            }
        }
        return current;
    }
    static TreeNode createTree() {
        TreeNode root = new TreeNode(6);

        root.left = new TreeNode(2);
        root.right = new TreeNode(8);

        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);

        root.left.right.left = new TreeNode(3);
        root.left.right.right = new TreeNode(5);

        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        return root;
    }

    static void test(String name, TreeNode root,
                     TreeNode p, TreeNode q,
                     int expected) {

        TreeNode result = lowestCommonAncestor(root, p, q);

        System.out.println(name);
        System.out.println("Expected: " + expected);
        System.out.println("Actual: " +
                (result == null ? null : result.val));
        System.out.println("-------------------");
        result = lowestCommonAncestorIterative(root, p, q);

        System.out.println(name);
        System.out.println("Expected: " + expected);
        System.out.println("Actual: " +
                (result == null ? null : result.val));
        System.out.println("====================");
    }

    static void main() {

        TreeNode root = createTree();

        test("LCA is one of the given nodes",
                root, root.left, root.left.right, 2);

        test("LCA is root",
                root, root.left, root.right, 6);

        test("LCA is an ancestor below root",
                root, root.left.right.left,
                root.left.right.right, 4);

        TreeNode single = new TreeNode(10);
        single.left = new TreeNode(5);
        single.right = new TreeNode(15);

        test("LCA of children",
                single, single.left, single.right, 10);
        /*
        console o/p:
            LCA is one of the given nodes
            Expected: 2
            Actual: 2
            -------------------
            LCA is one of the given nodes
            Expected: 2
            Actual: 2
            ====================
            LCA is root
            Expected: 6
            Actual: 6
            -------------------
            LCA is root
            Expected: 6
            Actual: 6
            ====================
            LCA is an ancestor below root
            Expected: 4
            Actual: 4
            -------------------
            LCA is an ancestor below root
            Expected: 4
            Actual: 4
            ====================
            LCA of children
            Expected: 10
            Actual: 10
            -------------------
            LCA of children
            Expected: 10
            Actual: 10
            ====================
        */
    }
}
