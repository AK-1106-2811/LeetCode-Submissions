/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
import java.util.*;
class Solution {
    
    public static void adder(TreeNode root,ArrayList<Integer>list)
    {
        if(root == null)
        {
            return;
        }
        list.add(root.val);
        adder(root.left,list);
        adder(root.right,list);
    }
    public int kthSmallest(TreeNode root, int k) {
        ArrayList<Integer>list = new ArrayList<>();
        adder(root,list);
        Iterator it = list.iterator();
        while(it.hasNext())
        {
            if(it.next()==null)
            {
                it.remove();
            }
        }
        list.sort(Comparator.naturalOrder());
        if(k==list.size())
        {
            return list.get(list.size()-1);
        }
        return list.get(k-1);

    }
}
