package LinkedLists;

import java.util.HashMap;

public class CloneLLWithRandomPointer {

    public Node copyRandomList(Node head) {
        //empty Linked list
        if(head==null) return head;
        Node current = head;
        //stores relation between original and clone
        HashMap<Node, Node> oriCloneRel = new HashMap<>();
        //creates clone of every node with just value and stores relation between original and clone in a map
        while(current!=null){
            Node clone= new  Node(current.val);
            oriCloneRel.put(current,clone);
            current=current.next;
        }
        current=head;
        //traverse again , find cloned node of original current node, next node and random node and assign them to clone found
        while(current!=null){
            Node clone = oriCloneRel.get(current);
            clone.next=oriCloneRel.get(current.next);
            clone.random=oriCloneRel.get(current.random);
            current=current.next;
        }
        //return cloned head of original node
        return oriCloneRel.get(head);
    }
    static void main() {
        CloneLLWithRandomPointer solution = new CloneLLWithRandomPointer();

        // Create original nodes
        Node n1 = new Node(7);
        Node n2 = new Node(13);
        Node n3 = new Node(11);
        Node n4 = new Node(10);
        Node n5 = new Node(1);

        // Connect next pointers
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        // Connect random pointers
        n1.random = null;
        n2.random = n1;
        n3.random = n5;
        n4.random = n3;
        n5.random = n1;

        // Clone the list
        Node clonedHead = solution.copyRandomList(n1);

        System.out.println("Original List:");
        printList(n1);

        System.out.println("\nCloned List:");
        printList(clonedHead);

        // Verify deep copy
        System.out.println("\nDeep Copy Verification:");
        System.out.println("Original head == Cloned head: " + (n1 == clonedHead));

        // Example 2
        Node e2n1 = new Node(1);
        Node e2n2 = new Node(2);

        e2n1.next = e2n2;

        e2n1.random = e2n2;
        e2n2.random = e2n2;

        Node clone2 = solution.copyRandomList(e2n1);

        System.out.println("\nExample 2 - Original:");
        printList(e2n1);

        System.out.println("Example 2 - Cloned:");
        printList(clone2);

        // Example 3
        Node e3n1 = new Node(3);
        Node e3n2 = new Node(3);
        Node e3n3 = new Node(3);

        e3n1.next = e3n2;
        e3n2.next = e3n3;

        e3n1.random = null;
        e3n2.random = e3n1;
        e3n3.random = null;

        Node clone3 = solution.copyRandomList(e3n1);

        System.out.println("\nExample 3 - Original:");
        printList(e3n1);

        System.out.println("Example 3 - Cloned:");
        printList(clone3);

    }

    private static void printList(Node head) {
        while (head != null) {
            System.out.println(
                    "Node: " + head.val +
                            ", Next: " + (head.next != null ? head.next.val : "null") +
                            ", Random: " + (head.random != null ? head.random.val : "null")
            );
            head = head.next;
        }
    }
}
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
/*
* O/p :
* Original List:
Node: 7, Next: 13, Random: null
Node: 13, Next: 11, Random: 7
Node: 11, Next: 10, Random: 1
Node: 10, Next: 1, Random: 11
Node: 1, Next: null, Random: 7

Cloned List:
Node: 7, Next: 13, Random: null
Node: 13, Next: 11, Random: 7
Node: 11, Next: 10, Random: 1
Node: 10, Next: 1, Random: 11
Node: 1, Next: null, Random: 7

Deep Copy Verification:
Original head == Cloned head: false

Example 2 - Original:
Node: 1, Next: 2, Random: 2
Node: 2, Next: null, Random: 2
Example 2 - Cloned:
Node: 1, Next: 2, Random: 2
Node: 2, Next: null, Random: 2

Example 3 - Original:
Node: 3, Next: 3, Random: null
Node: 3, Next: 3, Random: 3
Node: 3, Next: null, Random: null
Example 3 - Cloned:
Node: 3, Next: 3, Random: null
Node: 3, Next: 3, Random: 3
Node: 3, Next: null, Random: null

* */