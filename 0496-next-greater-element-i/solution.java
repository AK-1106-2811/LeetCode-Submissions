import java.util.*;
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int ans[] = new int[nums1.length];
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<nums2.length;i++)
        {
            map.put(nums2[i],i);
        }
        for(int i = 0;i<nums1.length;i++)
        {
            int element = map.get(nums1[i]);
            if(element == nums2.length-1)
            {
                ans[i] = -1;
            }
            int j = element;
            while(j<nums2.length)
            {
                if(nums2[j]>nums2[element])
                {
                    ans[i] = nums2[j];
                    break;
                }
                j++;
            }
            if(j == nums2.length)
            {
                ans[i] = -1;
            }

        }
        return ans;
        

    }
}
