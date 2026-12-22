
package trees.BinaryTrees;

import trees.TreeNode;
import java.util.*;

public class PrintRootToLeafPaths {

    static void printPaths(TreeNode root) {
        List<List<TreeNode>> paths = findPaths(root);
        display(paths);
        System.out.println("Recursive :");
        paths = new ArrayList<>();
        findPathsRecursive(root,paths,new ArrayList<>());
        display(paths);
        System.out.println("Recursive With backtracking:");
        paths = new ArrayList<>();
        findPathsRecursiveBackTracking(root,paths,new ArrayList<>());
        display(paths);
    }
    static void display(List<List<TreeNode>> paths){
        for(List<TreeNode> path : paths){
            for(TreeNode node : path){
                System.out.print(node.val + "->");
            }
            System.out.println("null");
        }
    }
    /*
    Traversal	O(n)
    Path storage	O(n + kh)
    Auxiliary stack and current path	O(h)
    */
    static List<List<TreeNode>>  findPaths(TreeNode node) {
        List<List<TreeNode>> paths = new ArrayList<>();
        if(node == null) return paths;
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode current = node,lastVisited = null;
        ArrayList<TreeNode> path = new ArrayList<>();
        while(current!=null){
            if(current.left == null && current.right == null) {
                ArrayList<TreeNode> temp = new ArrayList<>();
                temp.addAll(path);
                temp.add(current);
                paths.add(temp);
            }
            stack.push(current);
            path.add(current);
            current = current.left;
            while(current == null && !stack.isEmpty()) {
                TreeNode processing = stack.peek();
                while(processing!=null &&((processing.right == null) || (lastVisited != null && lastVisited == processing.right))){
                    TreeNode processed =  stack.pop();
                    path.remove(processed);
                    lastVisited = processed;
                    processing = stack.peek();
                }
                if(processing!= null){
                    current=processing.right;
                }
            }
        }
        return paths;
    }
    /*
    Traversal	            O(n)	            O(n)
    Output storage	        O(kh)	            O(kh)
    Temporary path storage	Up to O(h²)	        O(h)
    */
    static void findPathsRecursive(TreeNode node,List<List<TreeNode>> paths,List<TreeNode> path) {
        if(node == null)return;
        if(node.left == null && node.right == null){
            ArrayList<TreeNode> temp = new ArrayList<>();
            temp.addAll(path);
            temp.add(node);
            paths.add(temp);
            return;
        }
        path.add(node);
        findPathsRecursive(node.left,paths,new ArrayList<>(path));
        findPathsRecursive(node.right,paths,new ArrayList<>(path));
    }
    /*
    Traversal	            O(n)
    Output storage	        O(kh)
    Temporary path storage	O(h)
    */
    /*
        1. Add the current node.
        2. Explore both subtrees.
        3. Remove the current node while backtracking.
        This is the classic recursive backtracking pattern.
    */
    static void findPathsRecursiveBackTracking(
            TreeNode node, List<List<TreeNode>> paths,
            List<TreeNode> path) {

        if (node == null) return;

        path.add(node);

        if (node.left == null && node.right == null) {
            paths.add(new ArrayList<>(path));
        } else {
            findPathsRecursiveBackTracking(node.left, paths, path);
            findPathsRecursiveBackTracking(node.right, paths, path);
        }
        path.removeLast();
    }
    static TreeNode createTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.right.left = new TreeNode(5);
        root.right.right = new TreeNode(6);
        root.right.left.left = new TreeNode(7);
        return root;
    }

    public static void main(String[] args) {
        printPaths(createTree());

        System.out.println("--- Single node ---");
        printPaths(new TreeNode(10));

        System.out.println("--- Empty tree ---");
        printPaths(null);
        /*
            console o/p:
                1->2->4->null
                1->3->5->7->null
                1->3->6->null
                Recursive :
                1->2->4->null
                1->3->5->7->null
                1->3->6->null
                Recursive With backtracking:
                1->2->4->null
                1->3->5->7->null
                1->3->6->null
                --- Single node ---
                10->null
                Recursive :
                10->null
                Recursive With backtracking:
                10->null
                --- Empty tree ---
                Recursive :
                Recursive With backtracking:



        */
    }
}
