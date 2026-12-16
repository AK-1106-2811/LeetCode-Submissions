class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int max1 = 0;
        int max2 = 0;
        int current = 0;
        int right = 0;
        int left = 0;
        if(nums.length == 1)
        {
            return 1;
        }
        for(int i = 0;i<nums.length-1;i++)
        {
            if(nums[i] < nums[i+1])
            {
                right++;
            }
            if(nums[i] >= nums[i+1])
            {
                left = i+1;
                right = i+1;
            }
            max1 = Math.max(max1,(right-left)+1);
        }
        right = 0;
        left = 0;
        for(int i = 0;i<nums.length-1;i++)
        {
            if(nums[i] > nums[i+1])
            {
                right++;
            }
            if(nums[i] <= nums[i+1])
            {
                left = i+1;
                right = i+1;
            }
            max2 = Math.max(max2,(right-left)+1);
        }
        return Math.max(max1,max2);

    }
}
