class Solution {

    public static int extract(int n)
    {
        int sum = 0;
        int extract1 = 0;
        if(n==0)
        {
            return 0;
        }
        while(n>0)
        {
            extract1 = n%10;
            sum = sum + extract1;
            n = n/10;
        }
        return sum;
    }
    public int smallestIndex(int[] nums) {
        int count = 0;
        for(int i = 0;i<nums.length;i++)
        {
            int digit_extract = extract(nums[i]);
            if(digit_extract==i)
            {
                count ++;
                return i;
            }
            if(count==1)
            {
                break;
            }

        }

        return -1;
    }
}
