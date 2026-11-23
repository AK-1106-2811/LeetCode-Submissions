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
    public static int helper(TreeNode root)
    {
        int sum = 0;
        if(root == null )
        {
            return 0;
        }
        if(root.left != null && root.left.right == null && root.left.left == null)
        {
            sum = sum + root.left.val;
        }
        sum = sum + helper(root.left);
        sum = sum + helper(root.right);
        return sum ;
    }
    public static int sumOfLeftLeaves(TreeNode root) {
        int sum = helper(root);
        return sum;
    }
}
