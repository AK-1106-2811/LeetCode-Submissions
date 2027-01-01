import java.util.*;
class Solution {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        HashSet<Integer> set = new HashSet<>();
        long counter = 0;
        long run = 0; // Streak counter
        if(nums[0] <= maxK && nums[0] >= minK)
            {
                set.add(nums[0]);
                run++;
            }
        for(int i = 1;i<nums.length;i++)
        {
            if(nums[i] <= maxK && nums[i] >= minK)
            {
                set.add(nums[i]);
                counter = counter + run;
                run++;
            }
            else
            {
                set.clear();
                run = 0;
                while(i < nums.length && !(nums[i] <= maxK && nums[i] >= minK))
                {
                i++;
                }
                if(i < nums.length)
                {
                    set.add(nums[i]);
                    run = 1;
                }
            }
        }
        for(int i = 0;i<nums.length;i++)
        {
            if(nums[i] <= maxK && nums[i] >= minK)
            {
                counter++;
            }
        }
        return counter;
    }
}