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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode current = head;
        ArrayList<Integer> list = new ArrayList<>();
        int count = 0;
        while(current != null)
        {
            list.add(current.val);
            current = current.next;
            count++;
        }
        if(count == 0)
        {
            return head;
        }
        left--;
        right--;
        while(left<right)
        {
    int temp = list.get(left);      // 1. Save the left value safely in a temp variable
    list.set(left, list.get(right));   // 2. Overwrite the left index with the right value
    list.set(right, temp);          // 3. Put the saved temp value into the right index
    left++;
    right--;
        }
    
     // Move right pointer backward
        ListNode head_1 = new ListNode(list.get(0),null);
        ListNode current_1 = head_1;
        for(int i = 1;i<list.size();i++)
        {
            ListNode nodes = new ListNode(list.get(i));
            current_1.next = nodes;
            current_1 = current_1.next;
        }
        return head_1;

    }
}
