
package trees.BinaryTrees;

import trees.TreeNode;

import java.util.LinkedList;
import java.util.List;
/*
Metric	        Two paths	    Single DFS
Time	        O(n)	            O(n)
Auxiliary space	O(h)	            O(h)
Traversals	    Two path searches	One DFS
Stored paths	Two	                None
*/
public class LowestCommonAncestor {
    /*

        The paths share a common prefix from the root.
        Once the nodes differ, they cannot have another common ancestor further down those paths.
        The last matching node is the LCA.

        Operation	Complexity
        Find path to P	O(n)
        Find path to Q	O(n)
        Compare paths	O(h)
        Auxiliary space	O(h)
        Overall: O(n) time and O(h) auxiliary space, where h is the tree height.
    */
    static TreeNode lowestCommonAncestor(
            TreeNode root, TreeNode p, TreeNode q) {
        List<TreeNode> pathOfP = new LinkedList<>();
        List<TreeNode> pathOfQ = new LinkedList<>();
        findPath(root,p,pathOfP);
        findPath(root,q,pathOfQ);
        TreeNode LCA =null;
        while(!pathOfP.isEmpty()&&!pathOfQ.isEmpty()){
            TreeNode pAncestor =pathOfP.removeFirst();
            TreeNode qAncestor =pathOfQ.removeFirst();
            if( pAncestor == qAncestor ){
                LCA = pAncestor;
            }
            else{
                break;
            }
        }
        return LCA;
    }
    /*
        1. Add current node.
        2. Check whether it's the target.
        3. Explore left subtree.
        4. If not found, explore right subtree.
        5. If neither contains the target, remove current node and return false.
    */
    static boolean findPath(TreeNode root, TreeNode target,List<TreeNode> path) {
        if(root == null) return false;
        path.add(root);
        if(root == target) {return true;}
        else if (findPath(root.left, target, path)) return true;
        else if (findPath(root.right, target, path)) return true;
        path.removeLast();
        return false;
    }
    /*
        The recursive method doesn't just return an LCA. It returns useful information to its parent.

        It can return:
        - null — neither target was found in this subtree.
        - p or q — one target was found.
        - An LCA node — both targets were found below this node.
        ==============
        Assumes both p and q exist in this given tree.
        ===========
        1. If the current node is null, return null.
        2. If the current node is P or Q, return the current node.
        3. Search the left subtree.
        4. Search the right subtree.
        5. If both searches return non-null nodes, the current node is the LCA.
        6. Otherwise, return whichever side returned a non-null node.
        ===========
        Time	         O(n)
        Auxiliary space	 O(h)
    */
    static TreeNode lowestCommonAncestorOnePass(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return null;
        if(root == p || root == q) return root;
        TreeNode node1 = lowestCommonAncestorOnePass(root.left,p,q);
        TreeNode node2 = lowestCommonAncestorOnePass(root.right,p,q);
        if(node1 != null && node2 != null) return root;
        else if(node1 == null) return node2;
        else return node1;
    }

    static TreeNode createTree() {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);
        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);
        return root;
    }

    static void test(TreeNode root, int pVal, int qVal, int expected) {
        // Find the actual node references for p and q.
        TreeNode p = find(root, pVal);
        TreeNode q = find(root, qVal);
        System.out.println("Two pass:");
        TreeNode result = lowestCommonAncestor(root, p, q);

        System.out.println("p=" + pVal + ", q=" + qVal
                + " -> " + (result == null ? null : result.val)
                + " | expected: " + expected);
        System.out.println("One pass:");
        result = lowestCommonAncestorOnePass(root, p, q);

        System.out.println("p=" + pVal + ", q=" + qVal
                + " -> " + (result == null ? null : result.val)
                + " | expected: " + expected);

    }

    static TreeNode find(TreeNode root, int val) {
        if (root == null) return null;
        if (root.val == val) return root;

        TreeNode left = find(root.left, val);
        if (left != null) return left;

        return find(root.right, val);
    }

     static void main(String[] args) {
        test(createTree(), 5, 1, 3);
        test(createTree(), 5, 4, 5);
        test(createTree(), 6, 4, 5);
        test(createTree(), 7, 4, 2);
        test(createTree(), 6, 8, 3);
        test(createTree(), 3, 4, 3);
        /*
        Two pass:
            p=5, q=1 -> 3 | expected: 3
            One pass:
            p=5, q=1 -> 3 | expected: 3
            Two pass:
            p=5, q=4 -> 5 | expected: 5
            One pass:
            p=5, q=4 -> 5 | expected: 5
            Two pass:
            p=6, q=4 -> 5 | expected: 5
            One pass:
            p=6, q=4 -> 5 | expected: 5
            Two pass:
            p=7, q=4 -> 2 | expected: 2
            One pass:
            p=7, q=4 -> 2 | expected: 2
            Two pass:
            p=6, q=8 -> 3 | expected: 3
            One pass:
            p=6, q=8 -> 3 | expected: 3
            Two pass:
            p=3, q=4 -> 3 | expected: 3
            One pass:
            p=3, q=4 -> 3 | expected: 3
        */
    }
}
