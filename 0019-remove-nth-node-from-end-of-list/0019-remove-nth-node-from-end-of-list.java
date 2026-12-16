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
        ListNode current = new ListNode();
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        current = dummy;
        int counter = 0;
        int new_counter = 0;

        

        
        while(current.next!=null)
        {
            current = current.next;
            counter++;
        }
       
        current = dummy;

        while(current.next!=null)
        {
            if(new_counter == counter - n)
            {
                current.next = current.next.next;
                break;
            }

             new_counter++;
             current = current.next;

             
        }

        

        return dummy.next;



    }
}
