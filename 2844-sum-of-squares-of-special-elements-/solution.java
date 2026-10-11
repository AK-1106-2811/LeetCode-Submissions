class Solution {
    public int sumOfSquares(int[] nums) {
        int sumOfSquares = 0;
        for(int i =1;i<nums.length+1;i++)
        {
            if(nums.length%i==0)
            {
                sumOfSquares = sumOfSquares + (nums[i-1]*nums[i-1]);
            }
        }
        return sumOfSquares;
    }
}
