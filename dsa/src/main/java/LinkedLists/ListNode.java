package LinkedLists;

public class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    public ListNode(int val) { this.val = val; }
    public ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    public static void display(ListNode node) {
        while(node!=null){
            System.out.print(node.val + "->");
            node = node.next;
        }
        System.out.println("null");
    }

    public int getVal() {
        return val;
    }

    public void setVal(int val) {
        this.val = val;
    }

    public ListNode getNext() {
        return next;
    }

    public void setNext(ListNode next) {
        this.next = next;
    }
}
