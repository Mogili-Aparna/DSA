
package trees.BST.BBST.AVL;

public class GenerateAVLWithBFZero {

    static void main() {

        GenerateAVLWithBFZero generator = new GenerateAVLWithBFZero();

        int[] heights = {0, 1, 2, 3, 4, 5};

        for (int h : heights) {
            System.out.println("\nRequested height: " + h);

            AVLNode root = generator.generateAVL(h);

            System.out.println("Inorder traversal:");
            generator.inorder(root);

            System.out.println("\nTree structure:");
            generator.printTree(root, 0);

            System.out.println();
        }
    }

    public AVLNode generateAVL(int height) {
        if (height < 0) {
            throw new IllegalArgumentException("Height cannot be negative");
        }
        if (height == 0) {
            return new AVLNode(1);
        }
        AVLNode root = null;
        for (int i = 1; i <= Math.pow(2,height); i++) {
            root = insert(root, i);

        }
        return null;
    }
    private AVLNode insert(AVLNode root, int data) {
        if (root == null) {
            return new AVLNode(data);
        }
        if (data < root.data) {
            root.left = insert(root.left, data);
        }
        if (data > root.data) {
            root.right = insert(root.right, data);
        }
        update(root);
        return balance(root);
    }
    private void update(AVLNode root) {
        if (root == null) {
            return;
        }
        int lh=root.left!=null?root.left.height:0;
        int rh=root.right!=null?root.right.height:0;
        root.height = Math.max(lh, rh)+1;
        root.bf =rh-lh;
    }
    private AVLNode balance(AVLNode root) {
        if (root == null) {
            return null;
        }
        if(root.bf == -1){
              
        }
        if(root.bf == 1){

        }
    }

    private void inorder(AVLNode root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    private void printTree(AVLNode root, int level) {
        if (root == null) return;

        printTree(root.right, level + 1);

        System.out.println("    ".repeat(level) + root.data);

        printTree(root.left, level + 1);
    }
}
