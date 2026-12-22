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
    public ListNode mergeKLists(ListNode[] lists) {
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<lists.length;i++){
            ListNode l=lists[i];
            while(l!=null){
                al.add(l.val);
                l=l.next;
            }
        }
        Collections.sort(al);
        ListNode dum=new ListNode(-1);
        ListNode t=dum;
        for(int i=0;i<al.size();i++){
            ListNode n=new ListNode(al.get(i));
            t.next=n;
            t=t.next;
        }
        return dum.next;
    }
}