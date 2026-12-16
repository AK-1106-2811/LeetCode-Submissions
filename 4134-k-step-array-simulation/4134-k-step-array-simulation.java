class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int updated[] = new int[nums.length];
        for(int i = 0;i<nums.length;i++)
        {
            updated[i] = nums[i];
        }
        
        for(int i = 1;i<=k;i++)
        {
            int j = 0;
            nums = updated.clone();
            while(j < nums.length)
            {
                if(j == 0)
                {
                    if(nums[j] <= nums[j+1])
                    {
                        updated[j] = updated[j] - 1; 
                    }
                    j++;
                    continue;
                }
                if(j == nums.length-1)
                {
                    if(nums[j] > nums[j-1])
                    {
                        updated[j] = updated[j] + 1;
                    }
                    break;
                }
                 if(nums[j] <= nums[j+1])
                    {
                        updated[j] = updated[j] - 1;
                    }
                if(nums[j] > nums[j-1])
                    {
                        updated[j] = updated[j] + 1;
                    }
                j++; 
            }
        }
        return updated;
    }
}
