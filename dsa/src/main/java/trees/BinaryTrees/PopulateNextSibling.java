package trees.BinaryTrees;

import java.util.LinkedList;
import java.util.Queue;

public class PopulateNextSibling {

    static class Node {
        int val;
        Node left;
        Node right;
        Node nextSibling;

        Node(int val) {
            this.val = val;
        }
    }
    /*
    1. Captured queue.size() at the beginning of each level. This is the key to keeping sibling connections within the same level.
    2. Used queue.peek() to connect the current node to the next node in that level.
    3. Set the last node's nextSibling to null.
    4. Added children only after establishing the current node's sibling connection.

    - Time: O(n) — each node is processed once.
    - Auxiliary space: O(w) — the queue holds at most the maximum number of nodes at a level, where w is the tree's maximum width.
    */
    static Node connect(Node root) {
        if(root == null) return null;
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                Node node = queue.poll();
                if(node!=null) {
                    if(i == size - 1) {
                        node.nextSibling = null;
                    }
                    else {
                    node.nextSibling = queue.peek();
                    }
                    if(node.left!=null) {
                        queue.add(node.left);
                    }
                    if(node.right!=null) {
                        queue.add(node.right);
                    }
                }

            }
        }
        return root;
    }

    static void printLevelsUsingNextSibling(Node root) {
        Node levelStart = root;

        while (levelStart != null) {
            Node current = levelStart;
            Node nextLevelStart = null;

            while (current != null) {
                System.out.print(current.val + " -> ");

                if (nextLevelStart == null) {
                    if (current.left != null)
                        nextLevelStart = current.left;
                    else if (current.right != null)
                        nextLevelStart = current.right;
                }

                current = current.nextSibling;
            }

            System.out.println("null");
            levelStart = nextLevelStart;
        }
    }

    static Node createExampleTree() {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(7);

        return root;
    }

    static Node createSparseTree() {
        /*
                1
               / \
              2   3
               \   \
                5   7
        */
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.right = new Node(5);
        root.right.right = new Node(7);

        return root;
    }

    static void test(String name, Node root) {
        System.out.println(name);
        connect(root);
        printLevelsUsingNextSibling(root);
        System.out.println("--------------------");
    }

    static void main() {
        test("Empty tree", null);

        test("Single node", new Node(10));

        test("Example tree", createExampleTree());

        test("Sparse tree", createSparseTree());
        /*
        CONSOLE O/P:
            Empty tree
            --------------------
            Single node
            10 -> null
            --------------------
            Example tree
            1 -> null
            2 -> 3 -> null
            4 -> 5 -> 7 -> null
            --------------------
            Sparse tree
            1 -> null
            2 -> 3 -> null
            5 -> 7 -> null
            --------------------
        */

    }
}
