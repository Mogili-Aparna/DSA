package trees.BinaryTrees;

import trees.TreeNode;


public class InsertAtFirstLeaf {
    static class PositionToInsert{
        TreeNode node;
        boolean isLeft;

        public TreeNode getNode() {
            return node;
        }

        public void setNode(TreeNode node) {
            this.node = node;
        }

        public boolean getLeft() {
            return isLeft;
        }

        public void setLeft(boolean left) {
            isLeft = left;
        }
    }
    /*
     * Time: O(n)
     * Space :O(h)*/
    private TreeNode insert(TreeNode root, int val) {
        if(root==null){
            return new TreeNode(val);
        }
        PositionToInsert positionToInsert = new PositionToInsert();
        preorder(root,positionToInsert);
        if(positionToInsert.getNode()!=null) {
            if (positionToInsert.getLeft()) {
                positionToInsert.getNode().setLeft(new TreeNode(val));
            } else {
                positionToInsert.getNode().setRight(new TreeNode(val));
            }
        }
        return root;
    }
    /*
    * Time: o(n)
    * Space :O(h)*/
    private void preorder(TreeNode root, PositionToInsert positionToInsert){
        if(root==null){
            return;
        }
        if(root.left==null){
            positionToInsert.setLeft(true);
            positionToInsert.setNode(root);
        }
        else if(root.right==null){
            positionToInsert.setLeft(false);
            positionToInsert.setNode(root);
        }
        else {
            preorder(root.left, positionToInsert);
            if(positionToInsert.getNode()==null)
            {
                preorder(root.right, positionToInsert);
            }
        }
    }
    static void main() {

        InsertAtFirstLeaf tree = new InsertAtFirstLeaf();
        TreeTraversals treeTraversals = new TreeTraversals();

    /*
              10
             /  \
            20   30
           /       \
          40        60
    */

        TreeNode root = new TreeNode(10);

        root.left = new TreeNode(20);
        root.right = new TreeNode(30);

        root.left.left = new TreeNode(40);
        root.right.right = new TreeNode(60);

        System.out.println("Before insertion:");
        treeTraversals.preorderTraversal(root);

        // Insert 50
        tree.insert(root, 50);

        System.out.println("\nAfter insertion:");
        treeTraversals.preorderTraversal(root);

        // Expected preorder:
        // 10 20 40 50 30 60

        // Test empty tree
        TreeNode emptyRoot = null;
        emptyRoot = tree.insert(emptyRoot, 100);

        System.out.println("\nEmpty tree insertion:");
        treeTraversals.preorderTraversal(emptyRoot);
        // Expected: 100

        /*
        console O/p:
            Before insertion:
            10 20 40 30 60
            After insertion:
            10 20 40 50 30 60
            Empty tree insertion:
            100
         */
    }


}
