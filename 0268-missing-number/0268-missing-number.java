import java.util.Arrays;
class Solution {
    public int missingNumber(int[] nums) {
        Arrays.sort(nums);
        if(nums[0]!=0)
        return 0;
        for(int i = 0;i<nums.length;i++)
        {
           if(i+1 < nums.length && nums[i+1]-nums[i] != 1)
            {
                return nums[i]+1;
            }
            
            if(nums.length == 1)
            {
                if(nums[i] == 0)
                return 1;
                else
                return 0;
            }
            if(nums.length == 2)
            {
                return 2;
            }
        }
        return nums.length;
        
    }
}
