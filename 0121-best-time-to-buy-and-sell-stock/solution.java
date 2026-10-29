import java.util.*;
class Solution {
    public int maxProfit(int[] prices) {
        int current = 0;
        int max = 0;
        int min = Integer.MAX_VALUE;
        if(prices.length == 1)
        {
            return 0;
        }
        for(int i = 0;i<prices.length;i++)
        {
            if(prices[i]>=min)
            {
                current = prices[i] - min;
            }
            if(prices[i]<min)
            {
                min = prices[i];
            }
            max = Math.max(max,current);
        }
        return max;


    }
}
