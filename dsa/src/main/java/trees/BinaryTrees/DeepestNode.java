package trees.BinaryTrees;

import trees.TreeNode;

public class DeepestNode {
    class NodeDepth{
        TreeNode node;
        int depth;

        public NodeDepth(TreeNode root, int i) {
            node = root;
            depth = i;
        }

        public TreeNode getNode() {
            return node;
        }

        public void setNode(TreeNode node) {
            this.node = node;
        }

        public int getDepth() {
            return depth;
        }

        public void setDepth(int Depth) {
            this.depth = Depth;
        }
    }
    /*
    - Time: O(n) — every node is visited once.
    - Space: O(h) — recursive call stack, where h is the tree height.
    */
    //returning rightmost deepest node if there's are multiple nodes at the maximum depth
    private TreeNode findDeepestNode(TreeNode root) {
        if(root == null) return null;
        NodeDepth maxNodeDepth = new NodeDepth(null,-1);
        findDeepestNode(root,0,maxNodeDepth);
        return maxNodeDepth.getNode();
    }
    //Visiting left before right and using >= rather than > so that the rightmost node wins when multiple nodes share the maximum depth.
    private void findDeepestNode(TreeNode root,int currentDepth, NodeDepth maxNodeDepth) {
        if(root == null) return;
        //1.Compare currentDepth with the maximum depth stored.
        if(currentDepth >= maxNodeDepth.getDepth()){
            //2. If currentDepth >= maxDepth, update both the depth and node reference.
            maxNodeDepth.setDepth(currentDepth);
            maxNodeDepth.setNode(root);
        }
        //3. Visit the left child with currentDepth + 1.
        findDeepestNode(root.left,currentDepth+1,maxNodeDepth);
        //4. Visit the right child with currentDepth + 1.
        findDeepestNode(root.right,currentDepth+1,maxNodeDepth);
    }


    static void main() {
        DeepestNode tree = new DeepestNode();

        /*
                 10
                /  \
               20   30
              / \     \
             40  50    60
                 /
                70
        */

        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(50);
        root.right.right = new TreeNode(60);
        root.left.right.left = new TreeNode(70);

        // Test 1: Normal tree
        System.out.println("Deepest node: " + tree.findDeepestNode(root));
        // Expected: 70

        /*
                10
               /
              20
             /
            30
        */

        // Test 2: Left-skewed tree
        TreeNode leftSkewed = new TreeNode(10);
        leftSkewed.left = new TreeNode(20);
        leftSkewed.left.left = new TreeNode(30);

        System.out.println("Left-skewed: " + tree.findDeepestNode(leftSkewed));
        // Expected: 30

        /*
                10
                  \
                   20
                     \
                      30
        */

        // Test 3: Right-skewed tree
        TreeNode rightSkewed = new TreeNode(10);
        rightSkewed.right = new TreeNode(20);
        rightSkewed.right.right = new TreeNode(30);

        System.out.println("Right-skewed: " + tree.findDeepestNode(rightSkewed));
        // Expected: 30

        // Test 4: Single node
        TreeNode singleNode = new TreeNode(100);

        System.out.println("Single node: " + tree.findDeepestNode(singleNode));
        // Expected: 100

        // Test 5: Empty tree
        TreeNode emptyRoot = null;

        System.out.println("Empty tree: " + tree.findDeepestNode(emptyRoot));
        // Expected: null

        /*
        console o/p:
            Deepest node: TreeNode{val=70, size=1, left=null, right=null}
            Left-skewed: TreeNode{val=30, size=1, left=null, right=null}
            Right-skewed: TreeNode{val=30, size=1, left=null, right=null}
            Single node: TreeNode{val=100, size=1, left=null, right=null}
            Empty tree: null
        */
    }

}