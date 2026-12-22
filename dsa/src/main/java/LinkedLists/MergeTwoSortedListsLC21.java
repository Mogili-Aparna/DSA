package LinkedLists;

public class MergeTwoSortedListsLC21 {
    private ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        if (l1 == null) return l2;
        if (l2 == null) return l1;
        ListNode tail = new ListNode();
        ListNode dummy = tail;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next=l1;
                tail = tail.next;
                l1 = l1.next;
            }
            else{
                tail.next = l2;
                tail = tail.next;
                l2 = l2.next;
            }
        }
        if (l1 == null)  tail.next=l2;
        else  tail.next=l1;
        return dummy.next;
    }

    static void main() {
        SinglyLinkedList list1 = new SinglyLinkedList();
        list1.insertAtStart(20);
        list1.insertAtEnd(40);
        list1.insertAtEnd(60);
        list1.insertAtEnd(80);
        System.out.println("First List :");
        list1.display();

        SinglyLinkedList list2 = new SinglyLinkedList();
        list2.insertAtStart(10);
        list2.insertAtEnd(30);
        list2.insertAtEnd(50);
        list2.insertAtEnd(70);
        System.out.println("Second List :");
        list2.display();

        MergeTwoSortedListsLC21 m = new MergeTwoSortedListsLC21();
        ListNode mergedList =m.mergeTwoLists(list1.head, list2.head);
        System.out.println("Merged List:");
        ListNode.display(mergedList);

        //with duplicates
        SinglyLinkedList list3 = new SinglyLinkedList();
        list3.insertAtStart(20);
        list3.insertAtEnd(40);
        list3.insertAtEnd(60);
        list3.insertAtEnd(80);
        list3.insertAtEnd(80);
        list3.insertAtEnd(100);
        System.out.println("First List with duplicates:");
        list3.display();

        SinglyLinkedList list4 = new SinglyLinkedList();
        list4.insertAtStart(10);
        list4.insertAtEnd(30);
        list4.insertAtEnd(30);
        list4.insertAtEnd(50);
        list4.insertAtEnd(70);
        list4.insertAtEnd(90);
        System.out.println("Second List with duplicates:");
        list4.display();

        mergedList =m.mergeTwoLists(list3.head, list4.head);
        System.out.println("Merged List:");
        ListNode.display(mergedList);


        //different lengths
        SinglyLinkedList list5 = new SinglyLinkedList();
        list5.insertAtStart(20);
        list5.insertAtEnd(40);
        list5.insertAtEnd(60);
        list5.insertAtEnd(80);
        list5.insertAtEnd(100);
        list5.insertAtEnd(120);
        System.out.println("First List with different length:");
        list5.display();

        SinglyLinkedList list6 = new SinglyLinkedList();
        list6.insertAtStart(10);
        list6.insertAtEnd(30);
        list6.insertAtEnd(30);
        System.out.println("Second List with different length:");
        list6.display();

        mergedList =m.mergeTwoLists(list5.head, list6.head);
        System.out.println("Merged List:");
        ListNode.display(mergedList);

        //different lengths
        SinglyLinkedList list7 = new SinglyLinkedList();
        list7.insertAtStart(20);
        list7.insertAtEnd(40);
        list7.insertAtEnd(60);
        list7.insertAtEnd(80);
        System.out.println("First List with different length:");
        list7.display();

        SinglyLinkedList list8 = new SinglyLinkedList();
        list8.insertAtStart(10);
        list8.insertAtEnd(30);
        list8.insertAtEnd(30);
        list8.insertAtEnd(50);
        list8.insertAtEnd(70);
        list8.insertAtEnd(90);
        System.out.println("Second List with different length:");
        list8.display();

        mergedList =m.mergeTwoLists(list7.head, list8.head);
        System.out.println("Merged List:");
        ListNode.display(mergedList);
        //one empty
        SinglyLinkedList list9 = new SinglyLinkedList();
        list9.insertAtStart(20);
        list9.insertAtEnd(40);
        list9.insertAtEnd(60);
        list9.insertAtEnd(80);
        System.out.println("First List with other list empty or null:");
        list9.display();

        mergedList =m.mergeTwoLists(list9.head, null);
        System.out.println("Merged List:");
        ListNode.display(mergedList);
        //one empty
        SinglyLinkedList list10 = new SinglyLinkedList();
        list10.insertAtStart(20);
        list10.insertAtEnd(40);
        list10.insertAtEnd(60);
        list10.insertAtEnd(80);
        System.out.println("Second List with other list empty or null:");
        list10.display();

        mergedList =m.mergeTwoLists(null,list10.head);
        ListNode.display(mergedList);
        //both null
        mergedList =m.mergeTwoLists(null,null);
        System.out.println("both empty or null lists:");
        ListNode.display(mergedList);
    }

}
