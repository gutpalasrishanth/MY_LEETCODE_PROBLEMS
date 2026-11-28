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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode slow=head;
        ListNode fast=head;
        int n=k;
        while(slow!=null&&n>1){
            slow=slow.next;
            n--;
        }
        ListNode tt=slow;
        while(slow.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        int temp=fast.val;
        fast.val=tt.val;
        tt.val=temp;
        return head;
    }
}