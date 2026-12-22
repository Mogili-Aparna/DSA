package trees.BinaryTrees;

import trees.TreeNode;

public class DeleteAllNodes {

    // In Java,  method doesn't need to traverse the tree or explicitly disconnect child references.
    // Returning null and updating the caller's root reference is sufficient,
    // assuming no other references retain the nodes.
    TreeNode deleteALlNodes(TreeNode root){
        return null;
    }
    static void main() {
        DeleteAllNodes tree = new DeleteAllNodes();

        /*
                 10
                /  \
               20   30
              / \     \
             40  50    60
        */

        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(50);
        root.right.right = new TreeNode(60);

        root =tree.deleteALlNodes(root);

        System.out.println(root);

        // Test 2: Single node
        TreeNode singleNode = new TreeNode(100);
        singleNode = tree.deleteALlNodes(singleNode);
        System.out.println(singleNode);

        // Test 3: Empty tree
        TreeNode emptyRoot = null;
        emptyRoot = tree.deleteALlNodes(emptyRoot);
        System.out.println(emptyRoot);
    }
}