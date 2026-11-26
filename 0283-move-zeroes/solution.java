class Solution {
    public static void swap_nums(int nums[],int i,int j)
    {
        int temp = 0;
        temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public static void moveZeroes(int[] nums) {
        int left = 0;
        int right = 0;
        while(true)
        {
            while(left < nums.length - 1 && nums[left] != 0)
            {
                left++;
                right = left;
            }
            while(right < nums.length  && nums[right] == 0)
            {
                right++;
            }
            if(right == nums.length)
            {
                right--;
            }
            
            swap_nums(nums,left,right);
            left++;
            if(left >= nums.length-1 || right >= nums.length-1)
            {
                break;
            }

        }
    }
}
