package trees.BST;


import trees.TreeNode;

import java.util.NoSuchElementException;
/*
Operation	Average	    Worst
Insert	    O(log n)	O(n)
Search	    O(log n)	O(n)
Inorder	    O(n)	    O(n)
Minimum	    O(log n)	O(n)
Maximum	    O(log n)	O(n)
* */
public class BinarySearchTree {
    TreeNode root;
    private void insert(int val){
        TreeNode newNode = new TreeNode(val);
        if(root == null){
            root = newNode;
        }
        else{
            TreeNode current = root;
            while(true){
                if(val<=current.val){
                    if(current.left == null){
                        current.left = newNode;
                        break;
                    }
                    else{
                        current = current.left;
                    }
                }
                else{
                    if(current.right == null){
                        current.right = newNode;
                        break;
                    }
                    else{
                        current = current.right;
                    }
                }
            }
        }
    }
    //Inprogress .. not completed yet.
    private void delete(int val){
        if(root == null){
            throw new NoSuchElementException("BST is empty");
        }
        TreeNode current = root,parent=root;
        boolean isLeftChild = false;
        while(current != null){
            if(current.getVal()==val){
                break;
            }
            else if(current.getVal()>val){
                parent = current;
                current = current.left;
                isLeftChild=true;
            }
            else{
                parent = current;
                current = current.right;
                isLeftChild=false;
            }
        }
        if(current==null){
            throw new NoSuchElementException("couldn't find node with value "+val);
        }
        //leaf node;
        if(current.left==null && current.right==null){
            if(isLeftChild){
                parent.left = null;
            }
            else{
                parent.right = null;
            }
            return;
        }
        //single node
        if(current.left == null){
            if(isLeftChild){
                parent.left = current.right;
            }
            else{
                parent.right = current.right;
            }
        }
        else if(current.right == null){
            if(isLeftChild){
                parent.left = current.left;
            }
            else{
                parent.right = current.left;
            }
        }
        else {
            TreeNode temp = current.right;
            while(temp.left!=null && temp.left.left != null){
                temp = temp.left;
            }
            if(temp.left==null) {
                parent.val = temp.val;
            }
            else{
                parent.val = temp.left.val;
                temp.left = null;
            }
        }
    }
    private TreeNode search(int val){
        if(root == null){
            throw new NoSuchElementException("BST is empty");
        }
        TreeNode found =find(root,val);
        if(found == null){
            throw new NoSuchElementException("couldn't find node with value "+val);
        }
        return found;
    }
    private int minimum(TreeNode root){
        if(root == null){
            throw new NoSuchElementException("BST is empty");
        }
        TreeNode current = root;
        while(current.left != null){
            current = current.left;
        }
        return current.getVal();
    }
    private int maximum(TreeNode root){
        if(root == null){
            throw new NoSuchElementException("BST is empty");
        }
        TreeNode current = root;
        while(current.right != null){
            current = current.right;
        }
        return current.getVal();
    }
    private void inorder(TreeNode root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.val+" ");
        inorder(root.right);
    }
    private TreeNode find(TreeNode node, int val) {
        if(node == null || node.val == val) return node;
        if(node.val > val){
            return find(node.left,val);
        }
        else {
            return find(node.right,val);
        }
    }

    static void main() {
        int[] arr = new int[]{50, 30, 70, 20, 40, 60, 80};
        BinarySearchTree tree = new BinarySearchTree();
        for(int i : arr){
            tree.insert(i);
        }
        tree.inorder(tree.root);
        System.out.println();
        try {
            System.out.println(40 == tree.search(40).getVal());
            System.out.println(tree.search(25));
        }
        catch (NoSuchElementException e){
            System.out.println(e.getMessage());
        }
        /*
        * console o/p:
            20 30 40 50 60 70 80
            true
            couldn't find node with value 25
        * */
        // Case 1: Delete a leaf node
        BinarySearchTree tree1 = new BinarySearchTree();
        int[] values1 = {50, 30, 70, 20, 40, 60, 80};

        for (int val : values1) {
            tree1.insert(val);
        }

        System.out.println("Original BST:");
        tree1.inorder(tree1.root);
        System.out.println();
        tree1.delete(20); // Leaf node
        System.out.println("\nAfter deleting leaf 20:");
        tree1.inorder(tree1.root);
        System.out.println();

        // Case 2: Delete a node with one child
        BinarySearchTree tree2 = new BinarySearchTree();
        int[] values2 = {50, 30, 70, 20, 40, 60};

        for (int val : values2) {
            tree2.insert(val);
        }
        System.out.println("Original BST:");
        tree2.inorder(tree2.root);
        System.out.println();

        tree2.delete(30); // Two children, not suitable for case 2
        System.out.println("\nAfter deleting leaf 30:");
        tree2.inorder(tree2.root);
        System.out.println();

        // Build a separate tree for one-child deletion
        BinarySearchTree tree3 = new BinarySearchTree();
        int[] values3 = {50, 30, 70, 20, 40, 60, 80, 65};

        for (int val : values3) {
            tree3.insert(val);
        }
        System.out.println("Original BST:");
        tree3.inorder(tree3.root);
        System.out.println();
        tree3.delete(60); // One right child: 65
        System.out.println("\nAfter deleting node 60 (one child):");
        tree3.inorder(tree3.root);
        System.out.println();


        // Case 3: Delete a node with two children
        BinarySearchTree tree4 = new BinarySearchTree();
        int[] values4 = {50, 30, 70, 20, 40, 60, 80, 55};

        for (int val : values4) {
            tree4.insert(val);
        }
        System.out.println("Original BST:");
        tree4.inorder(tree4.root);
        System.out.println();
        tree4.delete(50); // Two children; successor 55
        System.out.println("\nAfter deleting root 50 (two children):");
        tree4.inorder(tree4.root);
        System.out.println();


        // Edge case 1: Delete root with one child
        BinarySearchTree tree5 = new BinarySearchTree();
        tree5.insert(50);
        tree5.insert(30);
        System.out.println("Original BST:");
        tree5.inorder(tree5.root);
        System.out.println();
        tree5.delete(50);
        System.out.println("\nAfter deleting root with one child:");
        tree5.inorder(tree5.root);
        System.out.println();


        // Edge case 2: Delete root with no children
        BinarySearchTree tree6 = new BinarySearchTree();
        tree6.insert(50);
        System.out.println("Original BST:");
        tree6.inorder(tree6.root);
        System.out.println();
        tree6.delete(50);
        System.out.println("\nAfter deleting the only node:");
        tree6.inorder(tree6.root);
        System.out.println();

        // Edge case 3: Delete a node that doesn't exist
        BinarySearchTree tree7 = new BinarySearchTree();
        tree7.insert(50);
        tree7.insert(30);
        tree7.insert(70);
        System.out.println("Original BST:");
        tree7.inorder(tree7.root);
        System.out.println();
        try {
            tree7.delete(100);
        } catch (NoSuchElementException e) {
            System.out.println("\n" + e.getMessage());
        }
    }
}
