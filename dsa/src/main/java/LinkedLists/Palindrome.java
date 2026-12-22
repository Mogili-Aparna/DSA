package LinkedLists;

public class Palindrome {
    public boolean isPalindrome(ListNode head) {
        if(head == null || head.next == null)return true;
        ListNode p1 = head,p2 = head,next;
        while(p2!=null && p2.next!=null){
            p1=p1.next;
            p2=p2.next.next;
        }
        /*System.out.println("p1: ");
        ListNode.display(p1);
        System.out.println("p2: ");
        ListNode.display(p2);*/
        p2 =null;
        while(p1!=null){
            next=p1.next;
            p1.next=p2;
            p2=p1;
            p1=next;
        }
        /*System.out.println("p1: ");
        ListNode.display(p1);
        System.out.println("p2: ");
        ListNode.display(p2);
        System.out.println("head: ");
        ListNode.display(head);*/
        p1=head;
        while(p1!=null && p2!=null){
            if(p2.val!=p1.val){
                return false;
            }
            p2=p2.next;
            p1=p1.next;
        }
        return true;
    }
    static void main() {
        SinglyLinkedList list1 = new SinglyLinkedList();
        list1.insertAtStart(20);
        list1.insertAtEnd(40);
        list1.insertAtEnd(40);
        list1.insertAtEnd(20);
        System.out.println("even length List :");
        list1.display();

        Palindrome p = new Palindrome();
        System.out.println(p.isPalindrome(list1.head));

        SinglyLinkedList list2 = new SinglyLinkedList();
        list2.insertAtStart(10);
        list2.insertAtEnd(30);
        list2.insertAtEnd(50);
        list2.insertAtEnd(30);
        list2.insertAtEnd(10);
        System.out.println("odd length List :");
        list2.display();
        System.out.println(p.isPalindrome(list2.head));

        SinglyLinkedList list3 = new SinglyLinkedList();
        list3.insertAtStart(10);
        list3.insertAtEnd(30);
        list3.insertAtEnd(20);
        list3.insertAtEnd(10);
        System.out.println("even length List 2:");
        list3.display();
        System.out.println(p.isPalindrome(list3.head));

        SinglyLinkedList list4 = new SinglyLinkedList();
        list4.insertAtStart(10);
        list4.insertAtEnd(30);
        list4.insertAtEnd(30);
        list4.insertAtEnd(20);
        list4.insertAtEnd(10);
        System.out.println("odd length List 2 :");
        list4.display();
        System.out.println(p.isPalindrome(list4.head));

        System.out.println("empty or null list :");
        System.out.println(p.isPalindrome(null));

        System.out.println("single element list :");
        System.out.println(p.isPalindrome(new ListNode(50)));

    }
}