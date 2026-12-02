class Solution {
    public int minimumCost(int[] nums, int k) {
        long counter = 0;
        long counter_1 = 0;
        long sum = 0;
        long left = k;
        int mod = 1000000000 + 7;
        long sum_1 = 0;
        for(int i = 0;i<nums.length;i++)
        {
            if(nums[i] <= left)
            {
                left = left - nums[i];
            }
            else if(nums[i] > left)
            {
                counter = (nums[i] - left + k - 1)/k; // Ceiling Division
                left = left + counter * k;
                left = left - nums[i];
                counter_1 = counter_1 + counter;
            }
        }
        // Modular theory
        long test = counter_1 + 1;
        if(counter_1 % 2 == 0)
        {
            counter_1 = counter_1 / 2;
        }
        else
        {
            test = (counter_1 + 1) / 2;
        }
        sum_1 = ((counter_1 % mod)*((test) % mod)) % mod;
        return (int)sum_1;
    }
}
