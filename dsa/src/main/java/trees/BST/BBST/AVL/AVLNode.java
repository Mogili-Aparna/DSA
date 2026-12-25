package trees.BST.BBST.AVL;

public class AVLNode {
    int data;
    int bf;
    int height;
    AVLNode left;
    AVLNode right;

    public AVLNode(int value) {
        this.data = value;
        this.bf = 0;
        this.height = 0;//height = no.of edges so;initial height of single node is always 0
    }
}
