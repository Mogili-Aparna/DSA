package LinkedLists;

/*
    insertAtStart → O(1)
    insertAtEnd   → O(n) ,O(1) if we maintain tail pointer also
    insertAtPos   → O(n)
    display       → O(n)
 */
public class SinglyLinkedList {
    ListNode head = null;
    //O(1)
    public void insertAtStart(int value) {
        ListNode newNode = new ListNode(value);
        newNode.next = this.head;
        this.head = newNode;
    }
    //O(n)
    public void insertAtEnd(int value) {
        ListNode newNode = new ListNode(value);
        if(this.head == null){
            this.head = newNode;
            return;
        }
        ListNode current = this.head;
        while(current.next != null){
            current = current.next;
        }
        current.next = newNode;
    }
    //O(n)
    public void insertAtPosition(int value, int pos) {

        if (pos < 0) {
            throw new IllegalArgumentException("Invalid position");
        }

        if (pos == 0) {
            insertAtStart(value);
            return;
        }

        ListNode current = head;

        // Move to the node just before the required position
        for (int index = 0; index < pos - 1 && current != null; index++) {
            current = current.next;
        }

        // Position is beyond the current list
        if (current == null) {
           throw new IllegalArgumentException("Invalid position");
        }

        ListNode newNode = new ListNode(value);

        newNode.next = current.next;
        current.next = newNode;
    }
    //O(n)
    public void display() {
        ListNode current = this.head;
        while(current!= null){
            System.out.print(current.val+"->");
            current = current.next;
        }
        System.out.println("null");
    }

    //O(n)
    public ListNode findNthNodeFromEnd(int value) {

        if(head == null){
            throw new IllegalArgumentException("List is empty");
        }

        if(value <= 0){
            throw new IllegalArgumentException("Invalid value");
        }

        ListNode p1 = this.head;
        ListNode p2 = this.head;

        int i = 0;

        // Move p2 exactly value positions ahead
        while(i < value){
            if(p2 == null){
                throw new IllegalArgumentException("Invalid value");
            }

            p2 = p2.next;
            i++;
        }

        // Move both pointers until p2 reaches null
        while(p2 != null){
            p1 = p1.next;
            p2 = p2.next;
        }

        return p1;
    }
    //O(1)
    public void deleteFirst() {
        if(head == null){
            throw new IllegalArgumentException("List is empty");
        }
        head = head.next;
    }
    //O(n)
    public void deleteLast() {
        if(head == null){
            throw new IllegalArgumentException("List is empty");
        }
        if(head.next == null){
            head = null;
            return;
        }
        ListNode current = head,prev=head;
        while(current.next != null){
            prev = current;
            current = current.next;
        }
        prev.next=null;
    }
    //O(n)
    public void deleteNode(int pos) {
        if(head == null){
            throw new IllegalArgumentException("List is empty");
        }
        if(pos == 0){
           deleteFirst();
            return;
        }
        if(pos < 0){
            throw new IllegalArgumentException("Invalid position");
        }
        ListNode current = head;
        for(int index = 0; current!=null && index < pos - 1; index++){
            current = current.next;
        }
        if(current == null || current.next == null){
            throw new IllegalArgumentException("Invalid position");
        }
        current.next = current.next.next;
    }
    //O(n)
    void reverse(){
        if(head == null){
            throw new IllegalArgumentException("List is empty");
        }
        ListNode current = head;
        ListNode prev = null;
        while (current != null){
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }
    //O(n)
    boolean isCyclicLL(){
        if(head == null){
            return false;
        }
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){

            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                return true;
            }
        }
        return false;
    }
    //O(n)
    int getLength(){
        if(head == null){
            return 0;
        }
        ListNode current = head;
        int length = 0;
        while(current != null){
            length++;
            current = current.next;
        }
        return length;
    }
    //time O(n)
    int getMiddleElement(){
        if(head == null){
            throw new IllegalArgumentException("List is empty");
        }
        ListNode current = head;
        int length = getLength(),index = 0;//O(n)
        while(index < length/2){//O(n/2)=O(n)
            current = current.next;
            index++;
        }
        return current.val;
    }
    //O(n) - single loop- slow and fast pointers
    int getMiddleElementPointers(){

        if(head == null){
            throw new IllegalArgumentException("List is empty");
        }

        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow.val;
    }
    static void main() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insertAtStart(10);
        list.display();
        list.insertAtEnd(20);
        list.display();
        list.insertAtStart(30);
        list.display();
        list.insertAtEnd(40);
        list.display();
        list.insertAtPosition(50,2);
        list.display();
        list.insertAtPosition(60,0);
        list.display();
        list.insertAtPosition(70,6);
        list.display();
        ListNode nthNode = list.findNthNodeFromEnd(2);
        System.out.println("Nth Node is at position 2 is: " + nthNode.val);
        System.out.println("Length of the list is: " + list.getLength());
        System.out.println("Middle element is: " + list.getMiddleElement());
        System.out.println("Middle element is: " + list.getMiddleElementPointers());
        list.reverse();
        list.display();
        list.deleteFirst();
        list.display();
        list.deleteLast();
        list.display();
        list.deleteNode(4);
        list.display();
        list.deleteNode(2);
        list.display();
        list.deleteNode(0);
        list.display();
        list.insertAtStart(30);
        list.display();
        list.insertAtEnd(40);
        list.display();
        list.insertAtPosition(50,2);
        list.display();
        System.out.println("Length of the list is: " + list.getLength());
        System.out.println("Middle element is: " + list.getMiddleElement());
        System.out.println("Middle element is: " + list.getMiddleElementPointers());
        System.out.println("is Circular Linked List? " + list.isCyclicLL());
        ListNode newNode = new ListNode(60);
        newNode.next = list.head.next.next;
        ListNode current = list.head;
        while(current.next != null){
            current= current.next;
        }
        current.next = newNode;
        System.out.println("is Circular Linked list :"+list.isCyclicLL());
    }
}
