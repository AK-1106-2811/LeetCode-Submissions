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
    public static void in_Order(TreeNode root,ArrayList<Integer> list)
    {
        if(root == null)
        {
            return;
        }
        in_Order(root.left,list);
        list.add(root.val);
        in_Order(root.right,list);

    }
    public static int getMinimumDifference(TreeNode root) {
        ArrayList<Integer> list1 = new ArrayList<>();
        in_Order(root,list1);
        Collections.sort(list1);
        int min = Integer.MAX_VALUE;
        for(int i = 0;i<list1.size()-1;i++)
        {
            min = Math.min(min,(list1.get(i+1) - list1.get(i)));
        }
        return min;

    }
}
