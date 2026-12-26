package trees.BST.BBST.AVL;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class AVlTree {
    AVLNode root;
    public boolean insert(int value) {
        if(search(root,value) != null){
            return false;
        }
        if(root == null){
            root = new AVLNode(value);
        }
        else {
            root = insert(root, value);
        }
        return true;
    }

    private AVLNode insert(AVLNode root,int value){
        if(root == null){
            root = new AVLNode(value);
        }
        else if(value < root.data){
             root.left =insert(root.left,value);
        }
        else{
             root.right = insert(root.right,value);
        }
        update(root);
        return balance(root);
    }

    private void update(AVLNode root) {
        if(root == null){
            return;
        }
        int lh = root.left!=null?root.left.height:-1;
        int rh = root.right!=null?root.right.height:-1;
        root.height = Math.max(lh, rh) + 1;
        root.bf = rh - lh;
    }
    private AVLNode balance(AVLNode root) {
        if(root == null){
            return null;
        }
        if(root.bf == -2){
            if(root.left.bf <=0){
               return leftLeftCase(root);
            }
            else{
               return leftRightCase(root);
            }
        }
        else if(root.bf == +2){
            if(root.right.bf >=0){
              return rightRightCase(root);
            }
            else{
              return rightLeftCase(root);
            }
        }
        return root;
    }

    private AVLNode leftLeftCase(AVLNode root) {
        return rightRotation(root);
    }
    private AVLNode rightRightCase(AVLNode root) {
        return leftRotation(root);
    }
    private AVLNode leftRightCase(AVLNode root) {
        root.left = leftRotation(root.left);
        return leftLeftCase(root);
    }
    private AVLNode rightLeftCase(AVLNode root) {
        root.right = rightRotation(root.right);
        return rightRightCase(root);
    }
    private AVLNode rightRotation(AVLNode root) {
        AVLNode temp = root.left;
        root.left =temp.right;
        temp.right = root;
        update(root);
        update(temp);
        return temp;
    }
    private AVLNode leftRotation(AVLNode root) {
        AVLNode temp = root.right;
        root.right =temp.left;
        temp.left = root;
        update(root);
        update(temp);
        return temp;
    }
    private AVLNode remove(AVLNode root,int value){
        if(root == null){
            throw new IllegalArgumentException("BST is empty");
        }
        AVLNode current = root,prev=null;
        boolean isLeft = false;
        while(current != null && current.data!=value){
                prev = current;
                if(value<current.data){
                    isLeft = true;
                    current=current.left;
                }
                else{
                    isLeft = false;
                    current=current.right;
                }
        }
        if(current == null){
            throw new NoSuchElementException("can't find value "+value);
        }

        if(current.left==null && current.right==null){
            if(prev != null && isLeft){
                prev.left = null;
            }
            else if(prev != null){
                prev.right = null;
            }
            else{
                root =null;
            }
        }
        else if(current.left==null){
            if(prev != null && isLeft){
                prev.left = current.right;
            }
            else if(prev != null){
                prev.right = current.right;
            }
            else{
                root =null;
            }
        }
        else if(current.right==null){
            if(prev != null && isLeft){
                prev.left = current.left;
            }
            else if(prev != null){
                prev.right = current.left;
            }
            else{
                root =null;
            }
        }
        else{
            AVLNode successor = current.right;
            while(successor.left != null){
                successor=successor.left;
            }
            current.data = successor.data;
            remove(successor,successor.data);
        }
        update(root);
        return balance(root);
    }
    public void inorder(AVLNode root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + "(BF : "+root.bf+" ) ");
        inorder(root.right);
    }
    public AVLNode search(AVLNode root, int value){
        if(root == null){
            return null;
        }
        if(root.data == value){
            return root;
        }
        else if(root.data > value){
            return search(root.left,value);
        }
        else{
            return search(root.right,value);
        }
    }
    private boolean validateBSTInvariant(AVLNode root){
        if(root == null){
            return true;
        }
        return validateBSTInvariant(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
    private boolean validateBSTInvariant(AVLNode root,int min,int max){
        if(root == null){
            return true;
        }
        if(root.data < min || root.data > max){
            return false;
        }
        return validateBSTInvariant(root.left,min,root.data) && validateBSTInvariant(root.right,root.data,max);
    }
    private boolean validateAVLTreeInvariant(AVLNode root){
        if(root == null){
            return true;
        }
        if(root.left!=null && (root.left.bf<-1 || root.left.bf>1)){
            return false;
        }
        if(root.right != null && (root.right.bf < -1 || root.right.bf > 1)){
            return false;
        }
        return validateAVLTreeInvariant(root.left) && validateAVLTreeInvariant(root.right);
    }
    static void main() {
        /*
            Case	Insertion sequence	Expected root
            LL	    30, 20, 10	        20
            RR	    10, 20, 30	        20
            LR	    30, 10, 20	        20
            RL	    10, 30, 20	        20
        */

        //LL Case :
        testInsert(createAVLTree(new int[]{30,20,10}),20);
        //RR Case:
        testInsert(createAVLTree(new int[]{10,20,30}),20);
        //LR Case:
        testInsert(createAVLTree(new int[]{30,10,20}),20);
        //RL Case:
        testInsert(createAVLTree(new int[]{10,30,20}),20);

        testInsert(createAVLTree(new int[]{10, 20, 30, 40, 50}),20);
        testInsert(createAVLTree(new int[]{50, 40, 30, 20, 10}),40);
        testInsert(createAVLTree(new int[]{10, 20, 30, 40, 50}),20);
        testInsert(createAVLTree(new int[]{20, 20}),20);
        testInsert(createAVLTree(new int[]{}),0);//null

        AVlTree avlTree = createAVLTree(new int[]{1,4,5,6,7,8,9,10});
        //remove leaf node
        testRemove(avlTree,8,5);
        //single child
        testRemove(avlTree,9,5);
        //two child remove root node
        avlTree = createAVLTree(new int[]{1,2,3,4,5,7,11,12,14,15,18,19,20,25,33,28,31,34});
        testRemove(avlTree,7,7);
        //two child, non root node
        testRemove(avlTree,33,11);

         /*
            console o/p:
                10(BF : 0 ) 20(BF : 1 ) 30(BF : 0 ) 40(BF : 0 ) 50(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 20 Expected Root : 20
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 20 Expected Root : 20
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 20 Expected Root : 20
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 20 Expected Root : 20
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 20 Expected Root : 20
         */
    }
    private static AVlTree createAVLTree(int[] arr){
        AVlTree avlTree = new AVlTree();
        for(int i:arr){
            avlTree.insert(i);
        }
        return avlTree;
    }
    private static void testInsert(AVlTree avlTree,int expectedRoot){
        System.out.println("AVL Tree :");
        avlTree.inorder(avlTree.root);
        System.out.println();
        System.out.println("isValid BST :"+avlTree.validateBSTInvariant(avlTree.root));
        System.out.println("isValid AVL Tree :"+
                avlTree.validateAVLTreeInvariant(avlTree.root));
        System.out.println("Actual Root : "+avlTree.root.data+" Expected Root : "+expectedRoot);
    }
    private static AVlTree  testRemove(AVlTree avlTree,int value,int expectedRoot){
        System.out.println("Original AVL Tree :");
        avlTree.inorder(avlTree.root);
        avlTree.root =avlTree.remove(avlTree.root,value);
        System.out.println("AVL Tree After Delete :");
        avlTree.inorder(avlTree.root);
        System.out.println();
        System.out.println("isValid BST :"+avlTree.validateBSTInvariant(avlTree.root));
        System.out.println("isValid AVL Tree :"+
                avlTree.validateAVLTreeInvariant(avlTree.root));
        System.out.println("Actual Root : "+avlTree.root.data+" Expected Root : "+expectedRoot);
        return avlTree;
    }
}
