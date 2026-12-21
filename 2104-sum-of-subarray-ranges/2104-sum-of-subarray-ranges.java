class Solution {
    public long subArrayRanges(int[] nums) {
        long current = 0;
        long max = Long.MIN_VALUE;
        long min = Long.MAX_VALUE;
        for(int i = 0;i<nums.length;i++)
        {
            min = nums[i];
            max = nums[i];
            for(int j = i+1;j<nums.length;j++)
            {
                max = Math.max(max,nums[j]);
                min = Math.min(min,nums[j]);
                current = current + Math.abs((max-min));
            }
        }
        return current;
    }
}