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
    public ListNode doubleIt(ListNode head) {
        String str="";
        ListNode temp=head;
        while(temp!=null){
            str+=temp.val;
            temp=temp.next;
        }
        int len=str.length()-1;
        String ans="";
        int carry=0;
        for(int i=len;i>=0;i--){
            int a=carry+((str.charAt(i)-'0')*2);
            ans=a%10+ans;
            carry=a/10;
        }
        if(carry!=0){
            ans=carry+ans;
        }
        ListNode dum=new ListNode(-1);
        ListNode t=dum;
        for(int i=0;i<ans.length();i++){
            ListNode s=new ListNode((ans.charAt(i)-'0'));
            t.next=s;
            t=t.next;
        }
        return dum.next;
    }
}