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
    public static boolean isValidBST(TreeNode root) {
        if(root.left == null && root.right == null)
        {
            return true;
        }
        ArrayList<Integer> list = new ArrayList<>();
        in_Order(root,list);
        ArrayList<Integer> list_2 = new ArrayList<>(list);
        list_2.sort(Comparator.naturalOrder());
        for(int i = 0;i<list_2.size()-1;i++)
        {
            if(list_2.get(i).equals(list_2.get(i+1)))
            {
                return false;
            }
        }
        return list.equals(list_2); 

    }
}
