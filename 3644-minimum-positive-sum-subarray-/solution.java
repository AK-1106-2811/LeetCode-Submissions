class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int min = Integer.MAX_VALUE;
        int current = 0;
        int check = 0;
        for(int i = l;i<=r;i++)
        {
            for(int j = 0;j<i;j++)
        {
            current = current + nums.get(j);
        }
            for(int k = i;k<nums.size();k++)
            {
                check++;
                if(current > 0)
                {
                    min = Math.min(min,current);
                }
                current = current + nums.get(k) - nums.get(k-i);
                if(current <= 0)
                {
                    continue;
                }
                min = Math.min(min,current);
            }
            if(current > 0)
            {       
                min = Math.min(min,current);
            }   
                current = 0;
        }
        
        if(min <=0 || min == Integer.MAX_VALUE)
        {
            return -1;
        }
        return min;
    }
}
