
package trees.BST.BBST.AVL;
/*
    Operation	        Time
    isBST()	            O(n)
    update()	        O(n) worst case
    isAVL() overall	    O(n) worst case
    Auxiliary space:    O(h) recursion stack, where h is tree height.
*/
public class ValidateAVLTree {

    static void main() {

        // Test 1: Valid AVL tree
        AVLNode root1 = new AVLNode(20);
        root1.left = new AVLNode(10);
        root1.right = new AVLNode(30);

        // Test 2: Valid BST but not AVL
        AVLNode root2 = new AVLNode(40);
        root2.left = new AVLNode(30);
        root2.left.left = new AVLNode(20);
        root2.left.left.left = new AVLNode(10);

        // Test 3: Balanced tree but violates BST property
        AVLNode root3 = new AVLNode(20);
        root3.left = new AVLNode(30);
        root3.right = new AVLNode(10);

        // Test 4: Valid larger AVL tree
        AVLNode root4 = new AVLNode(40);
        root4.left = new AVLNode(20);
        root4.right = new AVLNode(60);
        root4.left.left = new AVLNode(10);
        root4.left.right = new AVLNode(30);
        root4.right.left = new AVLNode(50);
        root4.right.right = new AVLNode(70);

        // Test 5: Empty tree
        AVLNode root5 = null;

        // Test 6: Single node
        AVLNode root6 = new AVLNode(100);

        // Test 7: Root is balanced, but a deeper node is unbalanced
        AVLNode root7 = new AVLNode(50);
        root7.left = new AVLNode(30);
        root7.right = new AVLNode(70);
        root7.left.left = new AVLNode(20);
        root7.left.left.left = new AVLNode(10);

        // Test 8: Duplicate values
        AVLNode root8 = new AVLNode(20);
        root8.left = new AVLNode(10);
        root8.right = new AVLNode(20);

        ValidateAVLTree validator = new ValidateAVLTree();

        System.out.println("Test 1: " + validator.isAVL(root1));
        System.out.println("Test 2: " + validator.isAVL(root2));
        System.out.println("Test 3: " + validator.isAVL(root3));
        System.out.println("Test 4: " + validator.isAVL(root4));
        System.out.println("Test 5: " + validator.isAVL(root5));
        System.out.println("Test 6: " + validator.isAVL(root6));
        System.out.println("Test 7: " + validator.isAVL(root7));
        System.out.println("Test 8: " + validator.isAVL(root8));

        /*
         Console o/p:
            Test 1: true
            Test 2: false
            Test 3: false
            Test 4: true
            Test 5: true
            Test 6: true
            Test 7: false
            Test 8: false //not allowing duplicates in my AVL tree implementation.
        */
    }
    //O(n)
    /*
        1. First establish that the tree is a BST.
        2. Then calculate subtree heights recursively.
        3. Calculate each node's balance factor.
        4. Return -2 immediately when an unbalanced node is discovered.
    */
    public boolean isAVL(AVLNode root) {
        if(root == null) return true;
        if(!isBST(root)) return false;
        return calculateHeightOrInvalid(root)!=-2;
        //return verifyBf(root);
    }
    //O(n)
    private boolean verifyBf(AVLNode root) {
        if(root == null) return true;
        if(root.bf<-1) return false;
        if(root.bf>1) return false;
        return verifyBf(root.left) && verifyBf(root.right);
    }
    //O(n)
    /*
        - null returns -1(considering, leaf node height =0 leaf->null,height of null is -1)
        - calculate the left subtree height first.
        - If it returns -2, propagate the invalid result immediately.
        - do the same for the right subtree.
        - calculate the balance factor without modifying the original node.
        - If the BF is outside [-1, 1], return -2.
        - Otherwise, return the actual height.

         took sentinel = -2 ,
         Because a valid height can never be less than -1.
         Therefore, -2 can unambiguously represent an invalid subtree.
    */
    private int calculateHeightOrInvalid(AVLNode root) {
        if(root == null) return -1;
        int lh = calculateHeightOrInvalid(root.left);
        if(lh <-1) {
            return lh;
        }
        int rh = calculateHeightOrInvalid(root.right);
        if(rh <-1) return rh;
        /*
        root.height = Math.max(rh,lh) + 1;//not needed.
        root.bf = rh-lh;
        commenting above code - it's a valid approach but to avoid modifying input using following lines instead
        //check if we can stop here while calculating bf , if its invalid .
        // we can throw exception and catch in its parent isAVL function and return false if we get exception else true.
        */
        int bf = rh-lh;
        if(bf<-1 || bf>1) return -2;//stopping the process here and returning an invalid value
        return Math.max(lh, rh)+1;
    }
    //O(n)
    public boolean isBST(AVLNode root) {
        if(root == null)
            return true;
        return isBST(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    //O(n)
    /*
        - checking the entire valid range, not just comparing a node with its immediate children.
        - Strict inequalities correctly reject duplicates.(<= and >=), duplicates not allowed
        - Using long for boundaries handles Integer.MIN_VALUE and Integer.MAX_VALUE.
        - Short-circuiting with && avoids unnecessary traversal after finding an invalid subtree.
    */
    private boolean isBST(AVLNode root, long minValue, long maxValue) {
        if(root == null)
            return true;
        if(root.data <= minValue || root.data >= maxValue)
            return false;
        return isBST(root.left, minValue, root.data) && isBST(root.right, root.data, maxValue);
    }
}
