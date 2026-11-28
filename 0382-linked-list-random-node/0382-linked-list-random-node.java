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
    int size=0;
    Random rand = new Random();
    ListNode h;
    public Solution(ListNode head) {
        h=head;
        ListNode temp=head;
        while(temp!=null){
            size++;
            temp=temp.next;
        }
    }
    
    public int getRandom() {
        int num = rand.nextInt(size); 
        ListNode t=h;
        while(num>0){
            num--;
            t=t.next;
        }
        return t.val;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(head);
 * int param_1 = obj.getRandom();
 */