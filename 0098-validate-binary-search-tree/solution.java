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
    public static void max_BST(TreeNode root,ArrayList<Integer> list)
    {
        if(root == null)
        {
            list.add(null);
            return;
        }
        max_BST(root.left,list);
        list.add(root.val);
        max_BST(root.right,list);

    }
    public static boolean isValidBST(TreeNode root) {
        if(root == null ||(root.left == null && root.right == null))
        {
            return true;
        }
        if(!isValidBST(root.left) || !isValidBST(root.right))
        {
            return false;
        }
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        int i = 0;
        int j = 0;
        max_BST(root.left,list1);
        max_BST(root.right,list2);
        list1.removeIf(Objects::isNull);
        list2.removeIf(Objects::isNull);
        list1.sort(Comparator.naturalOrder());
        list2.sort(Comparator.naturalOrder());

        return ((list1.isEmpty() || list1.get(list1.size()-1)<root.val) && (list2.isEmpty() || list2.get(0)>root.val));

    }
}
