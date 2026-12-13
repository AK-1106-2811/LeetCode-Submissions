class Solution {
    public int longestGoodSubsequence(int[] nums) {
        if(nums.length == 1)
        {
            return 1;
        }
        int counter = 0;
        for(int i = 0;i<nums.length;i = i+2)
        {
            counter++;
        }
        return counter;
    }
}
