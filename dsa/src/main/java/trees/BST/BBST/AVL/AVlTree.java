package trees.BST.BBST.AVL;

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
    private boolean validateAVLTreeInvariant(AVLNode root){
        if(root == null){
            return true;
        }
        if(root.left!=null && root.left.data>root.data && (root.left.bf<-1 || root.left.bf>1)){
            return false;
        }
        if(root.right != null && root.right.data < root.data && (root.right.bf < -1 || root.right.bf > 1)){
            return false;
        }
        return validateAVLTreeInvariant(root.left) && validateAVLTreeInvariant(root.left);
    }
    static void main() {
         AVlTree avlTree = new AVlTree();
         avlTree.insert(10);
         avlTree.insert(20);
         avlTree.insert(30);
         avlTree.insert(40);
         avlTree.insert(50);
         avlTree.inorder(avlTree.root);
         System.out.println();
         System.out.println(
                avlTree.validateAVLTreeInvariant(avlTree.root));
         /*
            console o/p:
                10(BF : 0 ) 20(BF : 1 ) 30(BF : 0 ) 40(BF : 0 ) 50(BF : 0 )
                true
         */
    }
}
