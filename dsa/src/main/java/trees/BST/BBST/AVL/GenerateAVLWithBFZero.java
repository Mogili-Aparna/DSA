
package trees.BST.BBST.AVL;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;

/*
	                    Sorted array + binary search	    Counter + inorder
Sorted array	        Required	                        Not required
Middle calculation	    Required	                        Not required
Recursion	            Yes	                                Yes
Time	                O(N)	                            O(N)
Extra array	            O(N)	                            None
*/
public class GenerateAVLWithBFZero {

    static void main() {

        GenerateAVLWithBFZero generator = new GenerateAVLWithBFZero();

        int[] heights = {0, 1, 2, 3, 4, 5};

        for (int h : heights) {
            System.out.println("\nRequested height: " + h);

            //AVLNode root = generator.generateAVL(h);
            AVLNode root = generator.generateAVL2(h);

            System.out.println("Inorder traversal:");
            generator.inorder(root);

            System.out.println("\nTree structure:");
            generator.printTree(root, 0);

            System.out.println();
            generator.printTree(root);
            System.out.println();
            /*
            console o/p:
                Requested height: 0
                Inorder traversal:
                1
                Tree structure:
                1

                1 (bf: 0)


                Requested height: 1
                Inorder traversal:
                1 2 3
                Tree structure:
                    3
                2
                    1

                2 (bf: 0)
                1 (bf: 0)  3 (bf: 0)


                Requested height: 2
                Inorder traversal:
                1 2 3 4 5 6 7
                Tree structure:
                        7
                    6
                        5
                4
                        3
                    2
                        1

                4 (bf: 0)
                2 (bf: 0)  6 (bf: 0)
                1 (bf: 0)  3 (bf: 0)  5 (bf: 0)  7 (bf: 0)


                Requested height: 3
                Inorder traversal:
                1 2 3 4 5 6 7 8 9 10 11 12 13 14 15
                Tree structure:
                            15
                        14
                            13
                    12
                            11
                        10
                            9
                8
                            7
                        6
                            5
                    4
                            3
                        2
                            1

                8 (bf: 0)
                4 (bf: 0)  12 (bf: 0)
                2 (bf: 0)  6 (bf: 0)  10 (bf: 0)  14 (bf: 0)
                1 (bf: 0)  3 (bf: 0)  5 (bf: 0)  7 (bf: 0)  9 (bf: 0)  11 (bf: 0)  13 (bf: 0)  15 (bf: 0)


                Requested height: 4
                Inorder traversal:
                1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24 25 26 27 28 29 30 31
                Tree structure:
                                31
                            30
                                29
                        28
                                27
                            26
                                25
                    24
                                23
                            22
                                21
                        20
                                19
                            18
                                17
                16
                                15
                            14
                                13
                        12
                                11
                            10
                                9
                    8
                                7
                            6
                                5
                        4
                                3
                            2
                                1

                16 (bf: 0)
                8 (bf: 0)  24 (bf: 0)
                4 (bf: 0)  12 (bf: 0)  20 (bf: 0)  28 (bf: 0)
                2 (bf: 0)  6 (bf: 0)  10 (bf: 0)  14 (bf: 0)  18 (bf: 0)  22 (bf: 0)  26 (bf: 0)  30 (bf: 0)
                1 (bf: 0)  3 (bf: 0)  5 (bf: 0)  7 (bf: 0)  9 (bf: 0)  11 (bf: 0)  13 (bf: 0)  15 (bf: 0)  17 (bf: 0)  19 (bf: 0)  21 (bf: 0)  23 (bf: 0)  25 (bf: 0)  27 (bf: 0)  29 (bf: 0)  31 (bf: 0)


                Requested height: 5
                Inorder traversal:
                1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24 25 26 27 28 29 30 31 32 33 34 35 36 37 38 39 40 41 42 43 44 45 46 47 48 49 50 51 52 53 54 55 56 57 58 59 60 61 62 63
                Tree structure:
                                    63
                                62
                                    61
                            60
                                    59
                                58
                                    57
                        56
                                    55
                                54
                                    53
                            52
                                    51
                                50
                                    49
                    48
                                    47
                                46
                                    45
                            44
                                    43
                                42
                                    41
                        40
                                    39
                                38
                                    37
                            36
                                    35
                                34
                                    33
                32
                                    31
                                30
                                    29
                            28
                                    27
                                26
                                    25
                        24
                                    23
                                22
                                    21
                            20
                                    19
                                18
                                    17
                    16
                                    15
                                14
                                    13
                            12
                                    11
                                10
                                    9
                        8
                                    7
                                6
                                    5
                            4
                                    3
                                2
                                    1

                32 (bf: 0)
                16 (bf: 0)  48 (bf: 0)
                8 (bf: 0)  24 (bf: 0)  40 (bf: 0)  56 (bf: 0)
                4 (bf: 0)  12 (bf: 0)  20 (bf: 0)  28 (bf: 0)  36 (bf: 0)  44 (bf: 0)  52 (bf: 0)  60 (bf: 0)
                2 (bf: 0)  6 (bf: 0)  10 (bf: 0)  14 (bf: 0)  18 (bf: 0)  22 (bf: 0)  26 (bf: 0)  30 (bf: 0)  34 (bf: 0)  38 (bf: 0)  42 (bf: 0)  46 (bf: 0)  50 (bf: 0)  54 (bf: 0)  58 (bf: 0)  62 (bf: 0)
                1 (bf: 0)  3 (bf: 0)  5 (bf: 0)  7 (bf: 0)  9 (bf: 0)  11 (bf: 0)  13 (bf: 0)  15 (bf: 0)  17 (bf: 0)  19 (bf: 0)  21 (bf: 0)  23 (bf: 0)  25 (bf: 0)  27 (bf: 0)  29 (bf: 0)  31 (bf: 0)  33 (bf: 0)  35 (bf: 0)  37 (bf: 0)  39 (bf: 0)  41 (bf: 0)  43 (bf: 0)  45 (bf: 0)  47 (bf: 0)  49 (bf: 0)  51 (bf: 0)  53 (bf: 0)  55 (bf: 0)  57 (bf: 0)  59 (bf: 0)  61 (bf: 0)  63 (bf: 0)


            */
        }
    }
    /*
        Operation	            Complexity
        Generate sorted array	O(N)
        Construct tree	        O(N)
        Calculate height/BF	    O(N)
        Total	                O(N)
        Auxiliary space	        O(N) including array and recursion stack
    */

    public AVLNode generateAVL(int height) {

        // Height cannot be negative
        if (height < 0) {
            throw new IllegalArgumentException("Height cannot be negative");
        }

        // Base case: A tree of height 0 contains exactly one node
        if (height == 0) {
            return new AVLNode(1);
        }

        // Calculate the total number of nodes in a perfect binary tree
        // N = 2^(h+1) - 1
        int noOfNodes = (1 << (height + 1)) - 1; //(int)Math.power(2,height+1)+1;

        System.out.println("noOfNodes: " + noOfNodes);

        // Create a sorted array containing values from 1 to N
        int[] arr = new int[noOfNodes];

        AVLNode root = null;

        for (int i = 1; i < Math.pow(2, height + 1); i++) {
            arr[i - 1] = i;
        }

        // Construct a balanced BST from the sorted array
        root = construct(arr, 0, arr.length - 1);

        return root;
    }

    private AVLNode construct(int[] arr, int start, int end) {

        // Base case: No elements are available to construct a node
        if (start > end) {
            return null;
        }

        // Select the middle element to maintain balanced left and right subtrees
        int mid = start + (end - start) / 2;

        // Create the root using the middle element
        AVLNode root = new AVLNode(arr[mid]);

        // Recursively construct the left subtree using smaller elements
        root.left = construct(arr, start, mid - 1);

        // Recursively construct the right subtree using larger elements
        root.right = construct(arr, mid + 1, end);

        // Calculate and store the height and balance factor of the current node
        // Children are updated before the current node (postorder processing)
        update(root);

        return root;
    }

    // Calculates the height and balance factor of a node
    // BF = height(right subtree) - height(left subtree)
    private void update(AVLNode root) {

        if (root == null) {
            return;
        }

        // Get the heights of the left and right subtrees
        // An empty subtree has height -1
        int lh = root.left != null ? root.left.height : -1;
        int rh = root.right != null ? root.right.height : -1;

        // Height of current node = maximum child height + 1
        root.height = Math.max(lh, rh) + 1;

        // Calculate balance factor using the right-minus-left convention
        root.bf = rh - lh;
    }

    /*
        **the structure is created top-down, but values are assigned bottom-up during the return from recursion.**

        In inorder, we fill the **leftmost node first**.

        Trace for height 2:

        Initial structure:

        ```plaintext
                  ?
               ?     ?
              ? ?   ? ?
        ```

        Counter = 1

        **1. Go all the way down the left side.**

        ```plaintext
                  ?
               ?     ?
              ? ?   ? ?
              ↑
        ```

        Assign 1:

        ```plaintext
                  ?
               ?     ?
              1 ?   ? ?
        ```

        **2. Return to its parent.** Assign 2:

        ```plaintext
                  ?
               2     ?
              1 ?   ? ?
        ```

        **3. Construct its right child.** Assign 3:

        ```plaintext
                  ?
               2     ?
              1 3   ? ?
        ```

        **4. Return to the root.** Assign 4:

        ```plaintext
                  4
               2     ?
              1 3   ? ?
        ```

        **5. Construct the root's right subtree.**

        ```plaintext
                  4
               2     6
              1 3   5 7
        ```

       key insight:

        - Top-down: create the tree structure.
        - Bottom-up: assign values using inorder traversal.
        - Counter increments each time we assign a value.

        One subtlety: the recursive calls don't literally create the entire tree first and then run another traversal.
        Construction and assignment happen together as recursion unfolds.

        For N=2^(h+1)-1:
        - Time: O(N)
        - Recursion stack: O(h)
        - Tree storage: O(N)
        - Extra counter storage: O(1)

    */
    public AVLNode generateAVL2(int height) {
        if (height < 0) {
            throw new IllegalArgumentException("Height cannot be negative");
        }
        if (height == 0) {
            return new AVLNode(1);
        }
        AtomicInteger counter = new AtomicInteger(1);//int[] counter = {1}; can be used instead of atomic integer , atomic is used for updates across threads
        return construct2(counter,height);
    }

    private AVLNode construct2(AtomicInteger counter,int level) {
        if (level ==-1) {
            return null;
        }
        AVLNode root = new AVLNode(-1);
        root.left = construct2(counter,level-1);//Left: construct the left subtree and assign its values.
        root.data=counter.getAndIncrement();//Root: assign the next available value.(if using int[] counter then root.data = counter[0]++;)
        root.right = construct2(counter,level-1);//Right: construct the right subtree and assign its values.
        update(root);//update height and bf for validation
        return root;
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

    private void printTree(AVLNode root) {
        if (root == null) return;

        Queue<AVLNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                AVLNode node = queue.poll();
                if(node != null) {
                    System.out.print(node.data + " (bf: "+node.bf+")  ");

                    if (node.left != null)
                        queue.offer(node.left);

                    if (node.right != null)
                        queue.offer(node.right);
                }
            }

            System.out.println();
        }
    }

}
