class Solution {
    public int maxProduct(int[] nums) {
        int leftp =1;
        int rightp =1;
        int max = 0;

        if(nums.length == 1)
        {
            return nums[0];
        }

        for(int i =0;i<nums.length;i++)
        {
            if(leftp ==0)
            leftp =1;
            if(rightp ==0)
            rightp =1;

            leftp = leftp * nums[i];
            rightp = rightp * nums[nums.length-1-i];

            max = Math.max(max,Math.max(leftp,rightp));
        }  
        return max; 
        }
}
