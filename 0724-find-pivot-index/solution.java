import java.util.*;
class Solution {
    public int pivotIndex(int[] nums) {
        int sum_reverse = 0;
        int copy_nums[] = new int[nums.length];
        for(int i = 0;i<nums.length;i++)
        {
            sum_reverse = sum_reverse + nums[i];
            copy_nums[i] = nums[i];
        }
        for(int i = 1;i<nums.length;i++)
        {
            nums[i] = nums[i] + nums[i-1];
        }
        if(sum_reverse - nums[0] == 0)
        {
            return 0;
        }
        for(int i = 1;i<nums.length;i++)
        {
            sum_reverse = sum_reverse - copy_nums[i-1];
            if(sum_reverse - copy_nums[i] == nums[i-1])
            {
                return i;
            }

        }
        return -1;

    }
}
