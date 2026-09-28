/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
import java.util.*;
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ArrayList<ListNode> list1 = new ArrayList<>(); 
        ArrayList<ListNode> list2 = new ArrayList<>(); 
        ListNode current = headA;
        int i = 1;
        int check = 0;
      

        while(current.next!=null)
        {
            list1.add(current);
            current = current.next;
        }
        list1.add(current);
        current = headB;

        while(current.next!=null)
        {
            list2.add(current);
            current = current.next;
        }
        list2.add(current);

         ListNode trackerNode = null;

        while(((list1.size()-i>=0) && (list2.size()-i>=0))&&(list1.get(list1.size()-i) == list2.get(list2.size()-i)))
        {
            int count_alt = i;
             trackerNode = list1.get(list1.size()-i);
            check = 1;
            i++;

        }

        if(check == 0)
        {
            return null;
        }

       
        return trackerNode;
    }
}
