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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null)
        {
            return null;
        }
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        LinkedHashMap<Integer,Integer> map = new LinkedHashMap<>();
        while(head.next != null)
        {
            map.put(head.val,map.getOrDefault(head.val,0) + 1);
            head = head.next;
        }
        map.put(head.val,map.getOrDefault(head.val,0) + 1);
        for(Map.Entry<Integer,Integer> e : map.entrySet())
        {
            if(e.getValue()>1)
            {
                continue;
            }
            current.next = new ListNode(e.getKey());
            current = current.next;
        }
        return dummy.next;

    }
}
