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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode fast = head, slow = head;

        // Initially, we've to move the fast pointer till "n" steps
        for(int i = 0; i < n; i++){
            fast = fast.next;
        }

        // Check edge case
        if(fast == null) return head.next;

        // Simultanously, move both the pointers at a time by 1 step..
        while(fast.next != null){
            fast = fast.next;
            slow = slow.next;
        }
        // After that, slow is pointing to middle one. So, simply ignore that one..
        slow.next = slow.next.next;

        return head;
    }
}