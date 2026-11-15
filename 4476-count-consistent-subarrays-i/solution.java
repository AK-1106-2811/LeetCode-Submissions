import java.util.*;
class Solution {
    public int countConsistent(int[] nums) {
        int bitwise_result = 0;
        int count = 0;
        int min = 101;
        for(int i = 0;i<nums.length - 1;i++)
        {
            bitwise_result = nums[i];
            min = nums[i];
            for(int j = i;j<nums.length-1;j++)
            {
                bitwise_result = bitwise_result & (nums[j] & nums[j+1]);
                min = Math.min(min,Math.min(nums[j],nums[j+1]));
                if(bitwise_result == min)
                {
                    count++;
                }
            }
        }
        return count + nums.length;
        
        
    }
}
