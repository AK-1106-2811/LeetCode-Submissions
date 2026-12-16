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
import java.util.*;
class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode current = head;
        Stack<Integer> stack = new Stack<>();

        if(current.next == null)
        {
            return true;
        }

        while(current !=null )
        {
            stack.push(current.val);
            current = current.next;
        }

        ListNode current1 = head;

        while(current1!=null && !stack.isEmpty())
        {
            if(stack.pop()==current1.val)
            {
                current1 = current1.next;
                continue;
            }
            else
            {
                return false;
            }
        }

        return true;
    }
}
