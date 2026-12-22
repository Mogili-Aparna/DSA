package LinkedLists;

import java.util.HashSet;

public class IntersectingNode {
    //After aligning the pointers, both have the same number of nodes remaining until the end.
    // If the lists intersect, they will reach the common node together.
    //time - O(n+m),space -O(1), where n is length of listA,m is length of listB
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if(headA==null||headB==null)return null;//empty or null list return null
        int lengthOfL1=getLength(headA);
        int lengthOfL2=getLength(headB);
        ListNode p1=headA,p2=headB;
        if(lengthOfL1<lengthOfL2){
            while(lengthOfL1!=lengthOfL2){
                p2=p2.next;
                lengthOfL2=lengthOfL2-1;
            }
        }
        else if(lengthOfL1>lengthOfL2){
            while(lengthOfL1!=lengthOfL2){
                p1=p1.next;
                lengthOfL1=lengthOfL1-1;
            }
        }
        while(p1!=null && p2!=null){
            if(p1==p2)return p1;
            p1=p1.next;
            p2=p2.next;
        }
        return null;//no intersecting node
    }
    //O(n)
    public int getLength(ListNode head) {
        int length=0;
        while(head!=null){
            length++;
            head=head.next;
        }
        return length;
    }
    //HashSet.add():
    //- Returns true if the element is newly inserted.
    //- Returns false if the element already exists.
    //time -o(n+m) , space-O(n) where n is length of listA,m is length of listB
    public ListNode getIntersectionNode2(ListNode headA, ListNode headB) {
        if(headA==null||headB==null)return null;
        HashSet<ListNode> visited=new HashSet<>();
        while(headA!=null){
            visited.add(headA);
            headA=headA.next;
        }
        while(headB!=null){
            if(!visited.add(headB)){
                return headB;
            }
            headB=headB.next;
        }
        return null;
    }
    /*
        Aspect	Assessment
        Null handling
        Unequal lengths
        No intersection
        Same values, different nodes
        Actual node comparison
        Complexity
      */
    public ListNode getIntersectionNode3(ListNode headA, ListNode headB) {
        if(headA==null||headB==null)return null;
        ListNode p1=headA,p2=headB;
        while(p1!=p2){
            p1=p1.next;
            p2=p2.next;
            if(p1==p2)return p1;
            if(p1==null){
                p1=headB;
            }
            if(p2==null){
                p2=headA;
            }
        }
        return p1;
    }
}