/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        boolean checker = false;

        if(head == null || fast.next == null)
        {
            return null;
        }

       
        while( fast!=null&&fast.next!=null)
        {
            fast = fast.next.next;
            slow = slow.next;

            if(fast == slow)
            {
               checker = true;
               break;
            }
        }
        if(checker)
        {
            slow = head;
            while(slow!=fast)
            {
                fast = fast.next;
                slow = slow.next;
            }
            return slow;
        }
        return null;
    }
}
