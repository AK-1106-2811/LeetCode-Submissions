import java.util.*;
class Solution {
    public int thirdMax(int[] nums) {
        if(nums.length == 1)
        {
            return nums[0];
        }
        if(nums.length == 2)
        {
            return Math.max(nums[0],nums[1]);
        }
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }
        ArrayList<Integer> list = new ArrayList<>(set);
        list.sort(null);
        if(list.size() == 1)
        {
            return list.get(0);
        }
        if(list.size() == 2)
        {
            return list.get(1);
        }

        return (list.get(list.size()-3));
    }
}
