import java.util.*;
class Solution {
    public static int reverse(int n)
    {
        StringBuilder sbr = new StringBuilder(n + "");
        sbr.reverse();
        return Integer.valueOf(sbr.toString());
    }
    public static int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }
        for(int i = 0;i<nums.length;i++)
        {
            if(!(set.contains(reverse(nums[i]))))
            {
                return nums[i];
            }
        }
        return -1;
    }
}
