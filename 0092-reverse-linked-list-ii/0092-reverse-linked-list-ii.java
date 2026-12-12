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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }
        ListNode dummy=new ListNode(-1);
        dummy.next=head;
        ListNode prev=dummy;
        ListNode curr=head;
        ListNode next=null;
        for(int i=1;i<left;i++){
            prev=curr;
            curr=curr.next;
        }
        ListNode beforeLeft = prev;
        ListNode subStart = curr;
        for(int i=0;i<right-left+1;i++){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        beforeLeft.next = prev;
        subStart.next = curr;
        return dummy.next;

    }
}