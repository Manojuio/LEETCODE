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
    public ListNode reverseList(ListNode head) {
           ListNode prev = null;
        ListNode c= head;
        
        while(c!=null){
            ListNode next1= c.next;
            c.next= prev;
            prev = c;
            c=next1;
            
            
        }
        return prev;
    }
}