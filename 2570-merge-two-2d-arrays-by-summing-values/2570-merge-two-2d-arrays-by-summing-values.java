import java.util.*;
class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        TreeMap<Integer,Integer> map1 = new TreeMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0;i<nums1.length;i++)
        {
            map1.put(nums1[i][0],nums1[i][1]);
        }
        for(int i = 0;i<nums2.length;i++)
        {
            if(map1.containsKey(nums2[i][0]))
            {
                map1.put(nums2[i][0],map1.get(nums2[i][0])+nums2[i][1]);
            }
            else
            {
            map1.put(nums2[i][0],nums2[i][1]);
            }
        }

        for(Map.Entry<Integer,Integer> e : map1.entrySet())
        {
            list.add(e.getKey());
        }
        int nums[][] = new int[list.size()][2];
        int j = 0;
        for(Map.Entry<Integer,Integer> e : map1.entrySet())
        {
            nums[j][0] = e.getKey();
            nums[j][1] = e.getValue();
            j++;
        }
        return nums;



    }

}
