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
class Solution {

    public static boolean checkidentical(TreeNode root,TreeNode subRoot)
    {
        if(root == null && subRoot == null)
        {
            return true;
        }

        if(root == null || subRoot == null)
        {
            return false;
        }
        if(root.val == subRoot.val)
        {
        return checkidentical(root.left,subRoot.left) && checkidentical(root.right,subRoot.right);
        }
        return false;
    }
    public static boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(subRoot == null)
        {
            return true;
        }
        if(root == null)
        {
            return false;
        }

        if(root.val == subRoot.val)
        {
            if(checkidentical(root,subRoot))
            {
                return true;
            }

        }
        return isSubtree(root.left,subRoot) || isSubtree(root.right,subRoot);
    }
}
