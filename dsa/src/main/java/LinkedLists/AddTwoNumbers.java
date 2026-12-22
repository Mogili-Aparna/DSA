package LinkedLists;

public class AddTwoNumbers {
    /**
     *
     * @param l1
     * @param l2
     * @return head of l1+l2 likedlist in reverse order
     *
     * Time : O(n+m) where n, m are lengths of l1 and l2;
     *  Auxiliary space: O(1) — excluding the output linked list.
     *  Output space: O(max(n,m) + 1) — including a possible extra carry node.
     *
     *
     * In Java, combining / 10 and % 10 is a standard pattern for extracting digits from an integer
     * (such as in palindrome checks or digit-sum problems):
     * • n % 10 extracts the last digit of n.
     * • n / 10 removes the last digit of n.
     */
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        int carry = 0;
        int num1 =0,num2=0,sum=0;
        while(l1!=null||l2!=null||carry!=0){
            num1=l1!=null?l1.val:0;
            num2=l2!=null?l2.val:0;
            sum=num1+num2+carry;
            carry=sum/10;
            tail.next=new ListNode(sum%10);
            tail=tail.next;
            if(l1!=null){
                l1=l1.next;
            }
            if(l2!=null){
                l2=l2.next;
            }
        }
        return dummy.next;
    }

    static void main() {
        AddTwoNumbers solution = new AddTwoNumbers();

        // Example 1
        ListNode l1 = createList(2, 4, 3);
        ListNode l2 = createList(5, 6, 4);

        System.out.println("Example 1:");
        System.out.print("L1: ");
        ListNode.display(l1);
        System.out.print("L2: ");
        ListNode.display(l2);

        ListNode result1 = solution.addTwoNumbers(l1, l2);
        System.out.print("Result: ");
        ListNode.display(result1);

        // Example 2
        ListNode l3 = createList(0);
        ListNode l4 = createList(0);

        System.out.println("\nExample 2:");
        ListNode result2 = solution.addTwoNumbers(l3, l4);
        System.out.print("Result: ");
        ListNode.display(result2);

        // Example 3
        ListNode l5 = createList(9, 9, 9, 9, 9, 9, 9);
        ListNode l6 = createList(9, 9, 9, 9);

        System.out.println("\nExample 3:");
        System.out.print("L1: ");
        ListNode.display(l5);
        System.out.print("L2: ");
        ListNode.display(l6);

        ListNode result3 = solution.addTwoNumbers(l5, l6);
        System.out.print("Result: ");
        ListNode.display(result3);

        // Example 4
        ListNode l7 = createList(9);
        ListNode l8 = createList(1);
        System.out.println("\nExample 4:");
        System.out.print("L1: ");
        ListNode.display(l7);
        System.out.print("L2: ");
        ListNode.display(l8);
        ListNode result4 = solution.addTwoNumbers(l7, l8);
        System.out.print("Result: ");
        ListNode.display(result4);

        // Example 5
        ListNode l9 = createList(9,9);
        ListNode l10= createList(1,0);
        System.out.println("\nExample 5:");
        System.out.print("L1: ");
        ListNode.display(l9);
        System.out.print("L2: ");
        ListNode.display(l10);
        ListNode result5 = solution.addTwoNumbers(l9, l10);
        System.out.print("Result: ");
        ListNode.display(result5);

        // Example 6
        ListNode l11 = createList(1);
        ListNode l12= createList(9,9,9);
        System.out.println("\nExample 6:");
        System.out.print("L1: ");
        ListNode.display(l11);
        System.out.print("L2: ");
        ListNode.display(l12);
        ListNode result6 = solution.addTwoNumbers(l11, l12);
        System.out.print("Result: ");
        ListNode.display(result6);

    }

    // Helper method to create a linked list
    private static ListNode createList(int... values) {
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }

        return dummy.next;
    }

}