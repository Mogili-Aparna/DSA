package trees.BST.BBST.AVL;

import java.util.NoSuchElementException;
import java.util.Stack;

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
    private static class PathNode {
        AVLNode node;
        boolean isLeft;

        PathNode(AVLNode node, boolean isLeft) {
            this.node = node;
            this.isLeft = isLeft;
        }
    }
    private AVLNode remove(AVLNode root,int value){
        if(root == null){
            throw new IllegalArgumentException("BST is empty");
        }
        Stack<PathNode> stack = new Stack<PathNode>();
        AVLNode current = root;
        // Find the node to delete.
        while(current!=null && current.data!=value){
            if(current.data>value){
                stack.push(new PathNode(current,true));
                current = current.left;
            }
            else {
                stack.push(new PathNode(current,false));
                current = current.right;
            }
        }
        if(current==null){
            throw new NoSuchElementException("can't find value "+value+" in BST");
        }
        // Two-child case: find inorder successor.
        if(current.left!=null && current.right!=null){
            AVLNode successor = current.right;
            // Current node's right subtree is the starting point.
            stack.push(new PathNode(current,false));
            while(successor.left!=null){
                stack.push(new PathNode(successor,true));
                successor = successor.left;
            }
            current.data = successor.data;
            //Successor has no left child.
            current = successor;
        }
        //for leaf node replacement will be null.
        // this handles successor's recursive removal also in case 2 child node
        //Removes a node having at most one child also.
        AVLNode replacement = current.left!=null?current.left:current.right;
        //if deleting root node, the stack will be empty.
        if(stack.isEmpty()){
            update(replacement);
            return balance(replacement);
        }

        PathNode parentInfo=stack.peek();
        AVLNode parent = parentInfo.node;
        if(parentInfo.isLeft){
            parent.left = replacement;
        }
        else{
            parent.right = replacement;
        }

        // Rebalance all ancestors, bottom-up.
        //1. Pop an ancestor.
        //2. Update its height and BF.
        //3. Balance it.
        //4. Reconnect the possibly rotated subtree to its grandparent.
        //5. Continue upwards.
        while(!stack.isEmpty()){
            parentInfo=stack.pop();
            parent = parentInfo.node;
            update(parent);
            parent = balance(parent);
            if (stack.isEmpty()) {
                return parent;
            }

            PathNode grandParentInfo=stack.peek();
            AVLNode grandParent = grandParentInfo.node;
            if(grandParentInfo.isLeft){
                grandParent.left = parent;
            }
            else{
                grandParent.right = parent;
            }
        }
        return parent;
    }
    public AVLNode removeRecursive(AVLNode root, int value) {
        if (root == null) {
            throw new IllegalArgumentException("BST is empty");
        }

        return removeRecursiveHelper(root, value);
    }
    public AVLNode removeRecursiveHelper(AVLNode root,int value){
        if(root == null){
            throw new NoSuchElementException("Value " + value + " not found");
        }
        if(root.data>value){
            root.left=removeRecursiveHelper(root.left,value);
        }
        else if(root.data<value){
            root.right=removeRecursiveHelper(root.right,value);
        }
        else{
            if(root.left!=null && root.right!=null){
                AVLNode successor = root.right;
                while(successor.left!=null){
                    successor=successor.left;
                }
                root.right=removeRecursiveHelper(root.right,successor.data);
                root.data=successor.data;
            }
            else {
                return root.left != null ? root.left : root.right;
            }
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

        AVlTree avlTree = createAVLTree(new int[]{1,4,7,5,6,9,10,8});
        //remove leaf node
        testRemove(avlTree,8,6);
        //remove leaf node
        testRemove(avlTree,1,6);
        //single child
        testRemove(avlTree,4,6);
        //two child remove root node
        avlTree = createAVLTree(new int[]{1,2,3,4,5,7,11,12,14,15,18,19,20,25,33,28,31,34});
        testRemove(avlTree,12,14);
        //two child, non root node
        testRemove(avlTree,31,14);
        System.out.println("Testing Recursive method : ");
        avlTree = createAVLTree(new int[]{1,4,7,5,6,9,10,8});
        //remove leaf node
        testRemoveRecursive(avlTree,8,6);
        //remove leaf node
        testRemoveRecursive(avlTree,1,6);
        //single child
        testRemoveRecursive(avlTree,4,6);
        //two child remove root node
        avlTree = createAVLTree(new int[]{1,2,3,4,5,7,11,12,14,15,18,19,20,25,33,28,31,34});
        testRemoveRecursive(avlTree,12,14);
        //two child, non root node
        testRemoveRecursive(avlTree,31,14);


        System.out.println("\n===== RECURSIVE AVL DELETION EDGE CASES =====");

        // 1. Delete the only node (root becomes null)
        testRecursiveDelete(new int[]{10}, 10);

        // 2. Delete root with only left child
        testRecursiveDelete(new int[]{10, 5}, 10);

        // 3. Delete root with only right child
        testRecursiveDelete(new int[]{10, 15}, 10);

        // 4. Delete root with two children.
        // Successor is the immediate right child.
        testRecursiveDelete(new int[]{20, 10, 30}, 20);

        // 5. Delete root with two children.
        // Successor is deeper in the right subtree.
        testRecursiveDelete(
                new int[]{40, 20, 60, 10, 30, 50, 70, 45, 55},
                40
        );

        // 6. Delete a node with two children (non-root)
        testRecursiveDelete(
                new int[]{40, 20, 60, 10, 30, 50, 70, 45, 55},
                50
        );

        // 7. Delete a value that doesn't exist
        AVlTree missingTree = createAVLTree(new int[]{20, 10, 30});
        try {
            missingTree.root =
                    missingTree.removeRecursive(missingTree.root, 99);
        } catch (NoSuchElementException e) {
            System.out.println("Missing value test passed: " + e.getMessage());
        }

        // 8. Delete from an empty tree
        AVlTree emptyTree = new AVlTree();
        try {
            emptyTree.root =
                    emptyTree.removeRecursive(emptyTree.root, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Empty tree test passed: " + e.getMessage());
        }

        int[][] testCases = {
                {4, 2, 6, 1, 3},  // LL
                {4, 2, 6, 3},     // LR
                {4, 2, 6, 5, 7},  // RR
                {4, 2, 6, 5}      // RL
        };

        int[] deleteValues = {
                6,  // LL
                6,  // LR
                2,  // RR
                2   // RL
        };

        String[] rotationNames = {"LL", "LR", "RR", "RL"};

        for (int i = 0; i < testCases.length; i++) {

            AVlTree tree = createAVLTree(testCases[i]);
            AVLNode root = tree.root;
            System.out.println("\n========== " + rotationNames[i] + " CASE ==========");

            System.out.print("Before deletion: ");
            tree.inorder(root);
            System.out.println();

            root = tree.removeRecursive(root, deleteValues[i]);

            System.out.print("After deleting " + deleteValues[i] + ": ");
            tree.inorder(root);
            System.out.println();

            System.out.println("Root: " + (root != null ? root.data : "null"));

            System.out.println("AVL valid: " + tree.validateAVLTreeInvariant(root));
            System.out.println("BST valid: " + tree.validateBSTInvariant(root));
        }
         /*
            console o/p:
                AVL Tree :
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 20 Expected Root : 20
                AVL Tree :
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 20 Expected Root : 20
                AVL Tree :
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 20 Expected Root : 20
                AVL Tree :
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 20 Expected Root : 20
                AVL Tree :
                10(BF : 0 ) 20(BF : 1 ) 30(BF : 0 ) 40(BF : 0 ) 50(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 20 Expected Root : 20
                AVL Tree :
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 ) 40(BF : -1 ) 50(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 40 Expected Root : 40
                AVL Tree :
                10(BF : 0 ) 20(BF : 1 ) 30(BF : 0 ) 40(BF : 0 ) 50(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 20 Expected Root : 20
                AVL Tree :
                20(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 20 Expected Root : 20
                AVL Tree :

                isValid BST :true
                isValid AVL Tree :true
                Original AVL Tree :
                1(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 6(BF : 1 ) 7(BF : 1 ) 8(BF : 0 ) 9(BF : -1 ) 10(BF : 0 )
                AVL Tree After Deleting 8 :
                1(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 6(BF : 0 ) 7(BF : 0 ) 9(BF : 0 ) 10(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 6 Expected Root : 6
                Original AVL Tree :
                1(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 6(BF : 0 ) 7(BF : 0 ) 9(BF : 0 ) 10(BF : 0 )
                AVL Tree After Deleting 1 :
                4(BF : 1 ) 5(BF : 0 ) 6(BF : 0 ) 7(BF : 0 ) 9(BF : 0 ) 10(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 6 Expected Root : 6
                Original AVL Tree :
                4(BF : 1 ) 5(BF : 0 ) 6(BF : 0 ) 7(BF : 0 ) 9(BF : 0 ) 10(BF : 0 )
                AVL Tree After Deleting 4 :
                5(BF : 0 ) 6(BF : 1 ) 7(BF : 0 ) 9(BF : 0 ) 10(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 6 Expected Root : 6
                Original AVL Tree :
                1(BF : 0 ) 2(BF : 0 ) 3(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 7(BF : 0 ) 11(BF : 0 ) 12(BF : 1 ) 14(BF : 0 ) 15(BF : 0 ) 18(BF : 0 ) 19(BF : 1 ) 20(BF : 0 ) 25(BF : 0 ) 28(BF : 0 ) 31(BF : 0 ) 33(BF : 1 ) 34(BF : 0 )
                AVL Tree After Deleting 12 :
                1(BF : 0 ) 2(BF : 0 ) 3(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 7(BF : 0 ) 11(BF : 0 ) 14(BF : 1 ) 15(BF : 1 ) 18(BF : 0 ) 19(BF : 1 ) 20(BF : 0 ) 25(BF : 0 ) 28(BF : 0 ) 31(BF : 0 ) 33(BF : 1 ) 34(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 14 Expected Root : 14
                Original AVL Tree :
                1(BF : 0 ) 2(BF : 0 ) 3(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 7(BF : 0 ) 11(BF : 0 ) 14(BF : 1 ) 15(BF : 1 ) 18(BF : 0 ) 19(BF : 1 ) 20(BF : 0 ) 25(BF : 0 ) 28(BF : 0 ) 31(BF : 0 ) 33(BF : 1 ) 34(BF : 0 )
                AVL Tree After Deleting 31 :
                1(BF : 0 ) 2(BF : 0 ) 3(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 7(BF : 0 ) 11(BF : 0 ) 14(BF : 1 ) 15(BF : 1 ) 18(BF : 0 ) 19(BF : 1 ) 20(BF : 0 ) 25(BF : 0 ) 28(BF : 0 ) 33(BF : -1 ) 34(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 14 Expected Root : 14
                Testing Recursive method :
                Original AVL Tree :
                1(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 6(BF : 1 ) 7(BF : 1 ) 8(BF : 0 ) 9(BF : -1 ) 10(BF : 0 )
                AVL Tree After Deleting 8 :
                1(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 6(BF : 0 ) 7(BF : 0 ) 9(BF : 0 ) 10(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 6 Expected Root : 6
                Original AVL Tree :
                1(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 6(BF : 0 ) 7(BF : 0 ) 9(BF : 0 ) 10(BF : 0 )
                AVL Tree After Deleting 1 :
                4(BF : 1 ) 5(BF : 0 ) 6(BF : 0 ) 7(BF : 0 ) 9(BF : 0 ) 10(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 6 Expected Root : 6
                Original AVL Tree :
                4(BF : 1 ) 5(BF : 0 ) 6(BF : 0 ) 7(BF : 0 ) 9(BF : 0 ) 10(BF : 0 )
                AVL Tree After Deleting 4 :
                5(BF : 0 ) 6(BF : 1 ) 7(BF : 0 ) 9(BF : 0 ) 10(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 6 Expected Root : 6
                Original AVL Tree :
                1(BF : 0 ) 2(BF : 0 ) 3(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 7(BF : 0 ) 11(BF : 0 ) 12(BF : 1 ) 14(BF : 0 ) 15(BF : 0 ) 18(BF : 0 ) 19(BF : 1 ) 20(BF : 0 ) 25(BF : 0 ) 28(BF : 0 ) 31(BF : 0 ) 33(BF : 1 ) 34(BF : 0 )
                AVL Tree After Deleting 12 :
                1(BF : 0 ) 2(BF : 0 ) 3(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 7(BF : 0 ) 11(BF : 0 ) 14(BF : 1 ) 15(BF : 1 ) 18(BF : 0 ) 19(BF : 1 ) 20(BF : 0 ) 25(BF : 0 ) 28(BF : 0 ) 31(BF : 0 ) 33(BF : 1 ) 34(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 14 Expected Root : 14
                Original AVL Tree :
                1(BF : 0 ) 2(BF : 0 ) 3(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 7(BF : 0 ) 11(BF : 0 ) 14(BF : 1 ) 15(BF : 1 ) 18(BF : 0 ) 19(BF : 1 ) 20(BF : 0 ) 25(BF : 0 ) 28(BF : 0 ) 31(BF : 0 ) 33(BF : 1 ) 34(BF : 0 )
                AVL Tree After Deleting 31 :
                1(BF : 0 ) 2(BF : 0 ) 3(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 7(BF : 0 ) 11(BF : 0 ) 14(BF : 1 ) 15(BF : 1 ) 18(BF : 0 ) 19(BF : 1 ) 20(BF : 0 ) 25(BF : 0 ) 28(BF : 0 ) 33(BF : -1 ) 34(BF : 0 )
                isValid BST :true
                isValid AVL Tree :true
                Actual Root : 14 Expected Root : 14

                ===== RECURSIVE AVL DELETION EDGE CASES =====

                Before deleting 10:
                10(BF : 0 )
                After deleting 10:

                BST valid: true
                AVL valid: true
                Root: null

                Before deleting 10:
                5(BF : 0 ) 10(BF : -1 )
                After deleting 10:
                5(BF : 0 )
                BST valid: true
                AVL valid: true
                Root: 5

                Before deleting 10:
                10(BF : 1 ) 15(BF : 0 )
                After deleting 10:
                15(BF : 0 )
                BST valid: true
                AVL valid: true
                Root: 15

                Before deleting 20:
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 )
                After deleting 20:
                10(BF : 0 ) 30(BF : -1 )
                BST valid: true
                AVL valid: true
                Root: 30

                Before deleting 40:
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 ) 40(BF : 1 ) 45(BF : 0 ) 50(BF : 0 ) 55(BF : 0 ) 60(BF : -1 ) 70(BF : 0 )
                After deleting 40:
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 ) 45(BF : 1 ) 50(BF : 1 ) 55(BF : 0 ) 60(BF : -1 ) 70(BF : 0 )
                BST valid: true
                AVL valid: true
                Root: 45

                Before deleting 50:
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 ) 40(BF : 1 ) 45(BF : 0 ) 50(BF : 0 ) 55(BF : 0 ) 60(BF : -1 ) 70(BF : 0 )
                After deleting 50:
                10(BF : 0 ) 20(BF : 0 ) 30(BF : 0 ) 40(BF : 1 ) 45(BF : 0 ) 55(BF : -1 ) 60(BF : -1 ) 70(BF : 0 )
                BST valid: true
                AVL valid: true
                Root: 40
                Missing value test passed: Value 99 not found
                Empty tree test passed: BST is empty

                ========== LL CASE ==========
                Before deletion: 1(BF : 0 ) 2(BF : 0 ) 3(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 6(BF : -1 )
                After deleting 6: 1(BF : 0 ) 2(BF : 0 ) 3(BF : 0 ) 4(BF : -1 ) 5(BF : 0 )
                Root: 4
                AVL valid: true
                BST valid: true

                ========== LR CASE ==========
                Before deletion: 1(BF : 0 ) 2(BF : -1 ) 4(BF : 0 ) 5(BF : 0 ) 6(BF : -1 )
                After deleting 1: 2(BF : 0 ) 4(BF : 1 ) 5(BF : 0 ) 6(BF : -1 )
                Root: 4
                AVL valid: true
                BST valid: true

                ========== RR CASE ==========
                Before deletion: 2(BF : 1 ) 3(BF : 0 ) 4(BF : 0 ) 5(BF : 0 ) 6(BF : 0 ) 7(BF : 0 )
                After deleting 2: 3(BF : 0 ) 4(BF : 1 ) 5(BF : 0 ) 6(BF : 0 ) 7(BF : 0 )
                Root: 4
                AVL valid: true
                BST valid: true

                ========== RL CASE ==========
                Before deletion: 2(BF : 1 ) 3(BF : 0 ) 4(BF : 0 ) 6(BF : 1 ) 7(BF : 0 )
                After deleting 7: 2(BF : 1 ) 3(BF : 0 ) 4(BF : -1 ) 6(BF : 0 )
                Root: 4
                AVL valid: true
                BST valid: true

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
        if(avlTree.root!=null){
            System.out.println("Actual Root : "+avlTree.root.data+" Expected Root : "+expectedRoot);
        }
    }
    private static void testRemove(AVlTree avlTree, int value, int expectedRoot){
        System.out.println("Original AVL Tree :");
        avlTree.inorder(avlTree.root);
        avlTree.root =avlTree.remove(avlTree.root,value);
        validateAVlTreeAfterDelete(avlTree, value, expectedRoot);
    }
    private static void testRemoveRecursive(AVlTree avlTree, int value, int expectedRoot){
        System.out.println("Original AVL Tree :");
        avlTree.inorder(avlTree.root);
        avlTree.root =avlTree.removeRecursive(avlTree.root,value);
        validateAVlTreeAfterDelete(avlTree, value, expectedRoot);
    }

    private static void validateAVlTreeAfterDelete(AVlTree avlTree, int value, int expectedRoot) {
        System.out.println();
        System.out.println("AVL Tree After Deleting "+value+" :");
        avlTree.inorder(avlTree.root);
        System.out.println();
        System.out.println("isValid BST :"+avlTree.validateBSTInvariant(avlTree.root));
        System.out.println("isValid AVL Tree :"+
                avlTree.validateAVLTreeInvariant(avlTree.root));
        System.out.println("Actual Root : "+avlTree.root.data+" Expected Root : "+expectedRoot);
    }

    private static void testRecursiveDelete(int[] values, int deleteValue) {
        AVlTree tree = createAVLTree(values);

        System.out.println("\nBefore deleting " + deleteValue + ":");
        tree.inorder(tree.root);

        tree.root = tree.removeRecursive(tree.root, deleteValue);

        System.out.println("\nAfter deleting " + deleteValue + ":");
        tree.inorder(tree.root);

        System.out.println("\nBST valid: " +
                tree.validateBSTInvariant(tree.root));

        System.out.println("AVL valid: " +
                tree.validateAVLTreeInvariant(tree.root));

        System.out.println("Root: " +
                (tree.root == null ? "null" : tree.root.data));
    }

}
