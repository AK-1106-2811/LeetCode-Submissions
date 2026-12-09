import java.util.*;
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long arr[] = new long[nums.length];
        long left = 0;
        long left_count = 0;
        long right = 0;
        long right_count = 0;
        long avg_diff = 0;
        for(int i = 0;i<nums.length;i++)
        {
            right = right + nums[i];
            right_count = right_count +1;
        }
        for(int i = 0;i<nums.length;i++)
        {
            right_count--;
            left_count++;
            avg_diff = 0;
            if(right_count == 0)
            {
                left = left + nums[i];
                avg_diff = left/left_count;
                arr[i] = avg_diff;
                break;
            }
            else{
            left = left + nums[i];
            right = right - nums[i];
            avg_diff = Math.abs((left/left_count) - (right/right_count));
            arr[i] = avg_diff;
            }
        }
        long arr_1[][] = new long[nums.length][2];
        long min = Long.MAX_VALUE;
        for(int i = 0;i<nums.length;i++)
        {
            min = Math.min(min,arr[i]);
            arr_1[i][0] = arr[i];
            arr_1[i][1] = (long)i;
        }
        for(int i = 0;i<nums.length;i++)
        {
            if(arr_1[i][0] == min)
            {
                return (int)arr_1[i][1];
            }
        }

        return 0;
    }
}
