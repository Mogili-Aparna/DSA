package trees.BinaryTrees;

import trees.TreeNode;

public class SearchInBinaryTree {
    /*
   Time complexity: O(n)
   Space complexity: O(h) — recursion stack, where h is tree height.
   recursive formula is:
       Search(root)=Search(root.left)||Search(root.right)||root.val
   */
    public boolean search(TreeNode root, int target){
        //base condition
        if(root==null){
            return false;
        }
        //found value
        if(root.val == target){
            return true;
        }
        //search in left subtree
        //search in right subtree if not present in left
        return search(root.left, target) ||
                search(root.right, target);
    }
    static void main() {

        SearchInBinaryTree tree = new SearchInBinaryTree();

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

        // Test 1: Root exists
        System.out.println(tree.search(root, 10));
        // Expected: true

        // Test 2: Leaf exists
        System.out.println(tree.search(root, 50));
        // Expected: true

        // Test 3: Value doesn't exist
        System.out.println(tree.search(root, 100));
        // Expected: false

        // Test 4: Empty tree
        System.out.println(tree.search(null, 10));
        // Expected: false
    }
}
