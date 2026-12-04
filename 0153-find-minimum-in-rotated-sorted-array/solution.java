class Solution {
    public int findMin(int[] nums) {
        int right = nums.length-1;
        int left = 0;
        int min = 5001;
        int current = 0;
        if(nums.length == 1)
        {
            return nums[0];
        }
        while(left < right)
        {
            int mid = (left+right)/2;
            if(nums[mid] < nums[right])
            {
                right = mid; // mid since nums[mid] can be minimum
                current = nums[right];
            }
            else if(nums[mid] > nums[right])
            {
                left = mid + 1; // mid+1 since nums[mid] cannot be minimum
                current = nums[left];
            }
            min = Math.min(min,current);
        }
        return nums[left]; // Shrinking the box to size 1
    }
}
