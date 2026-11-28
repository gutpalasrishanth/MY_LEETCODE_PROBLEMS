/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode prev=list1;
        ListNode next=list1;
        ListNode temp=list1;
        while(temp!=null&&a>0){
            prev=temp;
            temp=temp.next;
            a--;
        }
        temp=list1;
        ListNode ppp=list1;
        while(temp!=null&&b>=0){
            temp=temp.next;
            next=temp;
            b--;
        }
        prev.next=list2;
        ListNode p=list2;
        while(p.next!=null){
            p=p.next;
        }
        p.next=next;
        return list1;
    }
}