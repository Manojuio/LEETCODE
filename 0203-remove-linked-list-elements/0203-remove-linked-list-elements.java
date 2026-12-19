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
    public ListNode removeElements(ListNode head, int val) {
       ListNode d = new ListNode(0);
       ListNode t = d;
       t.next = head;
       while(t.next!=null){
        if(t.next.val==val){
            t.next = t.next.next;
        }
        else{
            t = t.next;
        }
       }
       return d.next;
    }
}