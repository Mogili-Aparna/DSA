package trees.BST;

public class ClosestValueInBST {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }
    static class MinDiffWrapper{
        TreeNode node;
        long minDiff;

        public MinDiffWrapper(TreeNode node, long minDiff) {
            this.node = node;
            this.minDiff = minDiff;
        }
    }
    //- Time complexity: O(h).
    //- Recursive space: O(h).
    //- Balanced BST: O(log n)
    //- Skewed BST: O(n)
    static int closestValue(TreeNode root, int key) {
        MinDiffWrapper  minDiffWrapper = new MinDiffWrapper(null, Long.MAX_VALUE);
        closestValue(root,key,minDiffWrapper);
        return minDiffWrapper.node!=null?minDiffWrapper.node.val:-1;
    }
    static void closestValue(TreeNode root, int key, MinDiffWrapper minDiffWrapper) {
        if(root==null) return;
        long diff = Math.abs((long)key-root.val);
        if(diff<=minDiffWrapper.minDiff) {
            minDiffWrapper.minDiff=diff;
            minDiffWrapper.node=root;
        }
        if(root.val<key){
            closestValue(root.right,key,minDiffWrapper);
        }
        else {
            closestValue(root.left, key, minDiffWrapper);
        }
    }

    static TreeNode createTree1() {
        /*
                     50
                   /    \
                 30      70
                /  \    /  \
              20   40  60   80
        */

        TreeNode root = new TreeNode(50);
        root.left = new TreeNode(30);
        root.right = new TreeNode(70);

        root.left.left = new TreeNode(20);
        root.left.right = new TreeNode(40);
        root.right.left = new TreeNode(60);
        root.right.right = new TreeNode(80);

        return root;
    }

    static TreeNode createTree2() {
        /*
                   100
                  /   \
                 50   150
                / \   / \
               25 75 125 175
        */

        TreeNode root = new TreeNode(100);
        root.left = new TreeNode(50);
        root.right = new TreeNode(150);

        root.left.left = new TreeNode(25);
        root.left.right = new TreeNode(75);
        root.right.left = new TreeNode(125);
        root.right.right = new TreeNode(175);

        return root;
    }

    static void main(String[] args) {

        TreeNode root1 = createTree1();

        System.out.println("Test 1: Key = 65");
        System.out.println("Output: " + closestValue(root1, 65));
        System.out.println("Expected: 60 or 70");

        System.out.println("\nTest 2: Key = 38");
        System.out.println("Output: " + closestValue(root1, 38));
        System.out.println("Expected: 40");

        System.out.println("\nTest 3: Key = 50");
        System.out.println("Output: " + closestValue(root1, 50));
        System.out.println("Expected: 50");

        System.out.println("\nTest 4: Key = 10");
        System.out.println("Output: " + closestValue(root1, 10));
        System.out.println("Expected: 20");

        System.out.println("\nTest 5: Key = 200");
        TreeNode root2 = createTree2();
        System.out.println("Output: " + closestValue(root2, 200));
        System.out.println("Expected: 175");

        System.out.println("\nTest 6: Key = 88");
        System.out.println("Output: " + closestValue(root2, 88));
        System.out.println("Expected: 100");
        /*
          console o/p:
            Test 1: Key = 65
            Output: 60
            Expected: 60 or 70

            Test 2: Key = 38
            Output: 40
            Expected: 40

            Test 3: Key = 50
            Output: 50
            Expected: 50

            Test 4: Key = 10
            Output: 20
            Expected: 20

            Test 5: Key = 200
            Output: 175
            Expected: 175

            Test 6: Key = 88
            Output: 100
            Expected: 100
         */
    }
}