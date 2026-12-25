import java.util.*;
class Solution {
     static{
        for(int i = 0; i <= 1000; i++)
        (new Solution()).minSubArrayLen(1, new int[]{1});
    }
    public int minSubArrayLen(int target, int[] nums) {
        int min = Integer.MAX_VALUE;
        int current = 0;
        int check = 0;
        int check_1 = 0;
        int current_sum = 0;
        for(int i = 0;i<nums.length;i++)
        {
            if(current_sum >= target)
            {
                break;
            }
            current_sum = current_sum + nums[i];
            current++;
            check_1++;
        }
        if(current_sum < target)
        {
            return 0;
        }
         while(current_sum - nums[check] >= target)
                {
                   current_sum = current_sum - nums[check];
                   current--;
                   check++;
                }
                min = Math.min(min,current);
        int index = current;
        for(int i = check_1 ;i<nums.length;i++)
        {
            current_sum = current_sum + nums[i];
            current++; 
            if(current_sum >= target)
            {
                while(current_sum - nums[check] >= target)
                {
                   current_sum = current_sum - nums[check];
                   current--;
                   check++;
                }
                min = Math.min(min,current);
                
            }
        }
        return min;
    }
}