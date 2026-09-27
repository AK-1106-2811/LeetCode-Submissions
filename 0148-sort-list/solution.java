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
    public ListNode sortList(ListNode head) {
        int count = 0;
        ListNode dummy = new ListNode(0);
        ListNode current = head;
        dummy.next =head;
        ArrayList<Integer> list = new ArrayList<>();

        if(head == null)
        {
            return null;
        }

        if(head.next == null)
        {
            return head;
        }

        while(current.next!=null)
        {
            list.add(current.val);
            current = current.next;
        }
        list.add(current.val);

        int newlist[] = new int[list.size()];

        for(int i = 0;i<list.size();i++)
        {
            newlist[i] = list.get(i);
        }

        Arrays.sort(newlist);

        current = dummy;

        while(count<newlist.length)
        {
            current.next = new ListNode(newlist[count]);
            current = current.next;
            count++;
        }

        return dummy.next;
    }
}
