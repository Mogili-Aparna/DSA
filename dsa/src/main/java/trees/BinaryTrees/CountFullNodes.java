package trees.BinaryTrees;

import trees.TreeNode;

public class CountFullNodes {
    /*
        Time -O(n)
        Space -O(h)
    */
    public int countFullNodes(TreeNode root) {
        if (root == null) return 0;//Null node → contributes 0.
        if(root.left != null && root.right != null)//Two children → contributes 1.
            return 1+countFullNodes(root.left) + countFullNodes(root.right);//Recursively counts both subtrees.
        //Zero or one child → contributes 0.
        return countFullNodes(root.left) + countFullNodes(root.right);//Recursively counts both subtrees.
    }

    static void main() {
        CountFullNodes tree = new CountFullNodes();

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

        // Test 1: Normal tree
        System.out.println("Full nodes: " + tree.countFullNodes(root));
        // Expected: 2

        // Test 2: Single node
        TreeNode singleNode = new TreeNode(100);
        System.out.println("Single node: " + tree.countFullNodes(singleNode));
        // Expected: 0

        // Test 3: Empty tree
        TreeNode emptyRoot = null;
        System.out.println("Empty tree: " + tree.countFullNodes(emptyRoot));
        // Expected: 0

        /*
                10
               /  \
              20   30
             /
            40
        */

        // Test 4: one full nodes
        TreeNode oneFullRoot = new TreeNode(10);
        oneFullRoot.left = new TreeNode(20);
        oneFullRoot.right = new TreeNode(30);
        oneFullRoot.left.left = new TreeNode(40);

        System.out.println("One full nodes: " + tree.countFullNodes(oneFullRoot));
        // Expected: 1
         /*
                10
               /
              20
             /
            40
        */
        // Test 5: no full nodes
        TreeNode noFullRoot = new TreeNode(10);
        noFullRoot.left = new TreeNode(20);
        noFullRoot.left.left = new TreeNode(40);

        System.out.println("No full nodes: " + tree.countFullNodes(noFullRoot));

    }
}