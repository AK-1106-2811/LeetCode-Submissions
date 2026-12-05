class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        numChildren++;
        int count = 0;
        while(true)
        {
            if(numAdults == 0)
            {
                numChildren = numChildren - 12;
            }
            else
            {
            numChildren = numChildren - 8;
            }
            if(numAdults != 0)
            {
                if(numAdults > 4)
            {
                numAdults = numAdults - 4;
            }
            else
            {
                int left = 4 - numAdults;
                numAdults = 0;
                numChildren = numChildren - left;
            }
            }
            if(numChildren <= 0)
            {
                return count;
            }
            count = count + 5;
            
        }
    }
}
