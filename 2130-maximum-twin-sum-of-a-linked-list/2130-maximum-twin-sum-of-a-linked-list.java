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
    public int pairSum(ListNode head) {
        ArrayList<Integer> al=new ArrayList<>();
        ListNode t=head;
        while(t!=null){
            al.add(t.val);
            t=t.next;
        }
        int max=-1;
        int n=al.size();
        for(int i=0;i<=(n/2)-1;i++){
            int s=al.get(i)+al.get(n-1-i);
            if(s>max){
                max=s;
            }
        }
        return max;
    }
}