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
    public static void preorder(TreeNode root,ArrayList<Integer> list)
    {
        if(root == null)
        {
            list.add(null);
            return; 
        }
        list.add(root.val);
        preorder(root.left,list);
        preorder(root.right,list);
    }
    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if(p == null&&q==null)
        {
            return true;
        }
        ArrayList<Integer>p_list = new ArrayList<>();
        ArrayList<Integer>q_list = new ArrayList<>();
        preorder(p,p_list);
        preorder(q,q_list);

        if(p_list.equals(q_list))
        {
            return true;
        }
        return false;
    }
}
