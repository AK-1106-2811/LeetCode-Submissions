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

        ListNode fast = head;
        ListNode slow = head;
        ListNode prev = null;
        while(fast != null && fast.next != null)
        {
            fast = fast.next.next; 
            ListNode nxt = slow.next; // HOW: Copy the reference stored inside slow.next (the next unvisited node) into temp variable nxt.
// WHY: The very next line overwrites slow.next; without nxt, the entire rest of the list is dropped.
            slow.next = prev; // HOW: Overwrite slow's outgoing arrow so it points to prev (the node just behind slow, or null at the start).
// WHY: This is the actual reversal step that makes the first half walk right-to-left later.
            prev = slow; // HOW: Move prev onto the node slow is currently standing on.
// WHY: slow is about to step forward, and the next node will need prev to point back to this node.
            slow = nxt;// HOW: Move slow onto the node we saved in nxt at line 1.
// WHY: slow.next now points backward to prev, so slow = slow.next would walk backward instead of forward.
        }
        int max = 0;
        while(prev != null)
        {
            max = Math.max(max,prev.val + slow.val);
            prev = prev.next;
            slow = slow.next;
        }
        return max;
    }
}