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
    public static int[] findMode(TreeNode root) {
        ArrayList<Integer> list_2 = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();
        in_Order(root,list);
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<list.size();i++)
        {
            map.put(list.get(i),map.getOrDefault(list.get(i),0)+1);
        }
        ArrayList<Integer> list_1 = new ArrayList<>();
        for(Map.Entry<Integer,Integer> e: map.entrySet())
        {
            list_1.add(e.getValue());
        }
        Collections.sort(list_1);
        for(Map.Entry<Integer,Integer> e: map.entrySet())
        {
            if(e.getValue() == list_1.get(list_1.size()-1))
            {
                list_2.add(e.getKey());
            }
        }
        int arr_mode[] = new int[list_2.size()];
        for(int i = 0;i<list_2.size();i++)
        {
            arr_mode[i] = list_2.get(i);
        }
        return arr_mode;
    }
}
