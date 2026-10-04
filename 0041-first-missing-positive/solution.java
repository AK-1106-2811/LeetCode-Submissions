class Solution {
    public int firstMissingPositive(int[] nums) {
        int min = 1;
        for(int i = 0;i<nums.length;i++)
        {
            while(nums[i]>0 && nums[i]<nums.length && nums[i]!=nums[nums[i]-1])
            {
                int target_index = nums[i]-1;

                int temp = nums[i];
                nums[i] = nums[target_index];
                nums[target_index] = temp;

            }    
        }


        for(int i = 0;i<nums.length;i++)
        {
            if(nums[i] != i+1)
            {
                 return i+1;
            }
        }
        return nums.length+1; 
    }
}
