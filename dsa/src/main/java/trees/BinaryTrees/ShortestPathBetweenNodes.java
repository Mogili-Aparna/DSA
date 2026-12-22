
package trees.BinaryTrees;

import trees.TreeNode;
import java.util.*;

public class ShortestPathBetweenNodes {

    static List<Integer> shortestPath(
            TreeNode root, TreeNode p, TreeNode q) {
        TreeNode lca = LowestCommonAncestor.lowestCommonAncestorOnePass(root, p, q);
        List<Integer> path = new LinkedList<>();
        TreeNode cur = lca;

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

    static void test(String name, TreeNode root,
                     TreeNode p, TreeNode q,
                     List<Integer> expected) {

        List<Integer> result = shortestPath(root, p, q);

        System.out.println(name);
        System.out.println("Expected: " + expected);
        System.out.println("Actual:   " + result);
        System.out.println("-------------------------");
    }

    static void main() {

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
            Actual:   [1, 3, 7]
            -------------------------
            Parent to child
            Expected: [2, 5]
            Actual:   [2, 5]
            -------------------------
            Same node
            Expected: [2]
            Actual:   [2]
            -------------------------
        */
    }
}
