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
    private TreeNode insert(TreeNode root,int val){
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
        return root;
    }
    private TreeNode delete(TreeNode root,int val){
        if(root == null) {
            throw new NoSuchElementException("BST is empty");
        }
        TreeNode current = root,prev = null;
        boolean isLeft = false;
        while(current!=null && current.val!=val){
            prev = current;
            if(val<current.val){
                isLeft = true;
                current = current.left;
            }
            else{
                isLeft = false;
                current = current.right;
            }
        }
        if(current==null){
            throw new NoSuchElementException("val is not present in the BST");
        }
        //case 1: when the target is a leaf node.
        if(current.left==null && current.right==null){
            if(prev!=null && isLeft){
                prev.left=null;
            }
            else if(prev!=null && !isLeft){
                prev.right=null;
            }
            else{
                return null;
            }
        }
        //case 2: when target element has only right sub tree
        else if(current.left==null && current.right!=null){
            if(prev!=null && isLeft){
                prev.left=current.right;
            }
            else if(prev!=null && !isLeft){
                prev.right=current.right;
            }
            else{
                return current.right;
            }
        }
        //case 2: when target element has only left sub tree
        else if(current.left!=null && current.right==null){
            if(prev!=null && isLeft){
                prev.left=current.left;
            }
            else if(prev!=null && !isLeft){
                prev.right=current.left;
            }
            else{
                return current.left;
            }
        }
        //case 3: when target has both left and right subtrees
        //find largest of left subtree or smallest of right subtree and replace the target element value with it
        //recursively delete the found node.
        //as my BST has duplicates , i am choosing smallest value of right sub tree to replace the node to be deleted.
        // anything way be used in general
        else{
            TreeNode temp = current.right;
            while(temp.left!=null){
                temp = temp.left;
            }
            delete(current,temp.val);
            current.val = temp.val;
        }
        return root;
    }
    private TreeNode search(TreeNode root,int val){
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
        TreeNode root =null;
        for(int i : arr){
            root=tree.insert(root,i);
        }
        tree.inorder(root);
        System.out.println();
        try {
            System.out.println(40 == tree.search(root,40).getVal());
            System.out.println(tree.search(root,25));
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
        int[] values1 = {50, 30, 70, 20, 40, 60, 80};
        TreeNode root1 = null;
        for (int val : values1) {
            root1=tree.insert(root1,val);
        }

        System.out.println("Original BST:");
        tree.inorder(root1);
        System.out.println();
        root1=tree.delete(root1,20); // Leaf node
        System.out.println("\nAfter deleting leaf 20:");
        tree.inorder(root1);
        System.out.println();

        // Case 3: Delete a node with two child
        int[] values2 = {50, 30, 70, 20, 40, 60};
        TreeNode root2 = null;
        for (int val : values2) {
            root2=tree.insert(root2,val);
        }
        System.out.println("Original BST:");
        tree.inorder(root2);
        System.out.println();

        root2=tree.delete(root2,30);
        System.out.println("\nAfter deleting node 30(two child):");
        tree.inorder(root2);
        System.out.println();

        //case 2: Build a separate tree for one-child deletion
        int[] values3 = {50, 30, 70, 20, 40, 60, 80, 65};
        TreeNode root3 = null;
        for (int val : values3) {
            root3=tree.insert(root3,val);
        }
        System.out.println("Original BST:");
        tree.inorder(root3);
        System.out.println();
        root3=tree.delete(root3,60); // One right child: 65
        System.out.println("\nAfter deleting node 60 (one child):");
        tree.inorder(root3);
        System.out.println();
        tree.insert(root3,75);
        System.out.println("Original BST:");
        tree.inorder(root3);
        root3=tree.delete(root3,80); // One left child: 75
        System.out.println("\nAfter deleting node 80 (one child):");
        tree.inorder(root3);
        System.out.println();

        // Case 3: Delete a node with two children
        int[] values4 = {50, 30, 70, 20, 40, 60, 80, 55};
        TreeNode root4 = null;
        for (int val : values4) {
            root4=tree.insert(root4,val);
        }
        System.out.println("Original BST:");
        tree.inorder(root4);
        System.out.println();
        root4=tree.delete(root4,50); // Two children; successor 55
        System.out.println("\nAfter deleting root 50 (two children):");
        tree.inorder(root4);
        System.out.println();


        // Edge case 1: Delete root with one child
        TreeNode root5 = null;
        root5=tree.insert(root5,50);
        root5=tree.insert(root5,30);
        System.out.println("Original BST:");
        tree.inorder(root5);
        System.out.println();
        root5=tree.delete(root5,50);
        System.out.println("\nAfter deleting root with one child:");
        tree.inorder(root5);
        System.out.println();


        // Edge case 2: Delete root with no children
        TreeNode root6 = null;
        root6=tree.insert(root6,50);
        System.out.println("Original BST:");
        tree.inorder(root6);
        System.out.println();
        root6=tree.delete(root6,50);
        System.out.println("\nAfter deleting the only node:");
        tree.inorder(root6);
        System.out.println();

        // Edge case 3: Delete a node that doesn't exist
        TreeNode root7 = null;
        root7=tree.insert(root7,50);
        root7=tree.insert(root7,30);
        root7=tree.insert(root7,70);
        System.out.println("Original BST:");
        tree.inorder(root7);
        System.out.println();
        try {
            tree.delete(root7,100);
        } catch (NoSuchElementException e) {
            System.out.println("\n" + e.getMessage());
        }
        TreeNode root8 = null;
        root8=tree.insert(root8,-1);
        root8=tree.insert(root8,-2);
        root8=tree.insert(root8,-3);
        root8=tree.insert(root8,-4);
        root8=tree.insert(root8,0);
        root8=tree.insert(root8,1);
        root8=tree.insert(root8,2);
        root8=tree.insert(root8,3);
        root8=tree.insert(root8,4);
        System.out.println("Original BST:");
        tree.inorder(root8);
        System.out.println();
        System.out.println("Maximum value in BST: "+tree.maximum(root8));
        System.out.println("Minimum value in BST: "+tree.minimum(root8));

        //duplicate nodes
        TreeNode root9 = null;
        root9=tree.insert(root9,50);
        root9=tree.insert(root9,50);
        root9=tree.insert(root9,50);
        root9=tree.insert(root9,40);
        root9=tree.insert(root9,60);
        System.out.println("Original BST:");
        tree.inorder(root9);
        System.out.println();
        root9=tree.delete(root9,50);
        System.out.println("\nAfter deleting the only node:");
        tree.inorder(root9);
        System.out.println();

        /*
        console o/p:
            20 30 40 50 60 70 80
            true
            couldn't find node with value 25
            Original BST:
            20 30 40 50 60 70 80

            After deleting leaf 20:
            30 40 50 60 70 80
            Original BST:
            20 30 40 50 60 70

            After deleting leaf 30(two child):
            20 40 50 60 70
            Original BST:
            20 30 40 50 60 65 70 80

            After deleting node 60 (one child):
            20 30 40 50 65 70 80
            Original BST:
            20 30 40 50 65 70 75 80
            After deleting node 80 (one child):
            20 30 40 50 65 70 75
            Original BST:
            20 30 40 50 55 60 70 80

            After deleting root 50 (two children):
            20 30 40 55 60 70 80
            Original BST:
            30 50

            After deleting root with one child:
            30
            Original BST:
            50

            After deleting the only node:

            Original BST:
            30 50 70

            val is not present in the BST
            Original BST:
            -4 -3 -2 -1 0 1 2 3 4
            Maximum value in BST: 4
            Minimum value in BST: -4
            Original BST:
            40 50 50 50 60

            After deleting the only node:
            40 50 50 60
        */
    }
}
