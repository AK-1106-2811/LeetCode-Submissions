class Solution {
    public int countCommas(int n) {
        if(n < 1000)
        {
            return 0;
        }
        int counter = 0;
        for(int i = 1000;i<=n;i++)
        {
            if(i >= 1000 && i < 1000000)
            {
                counter++;
            }
            else
            {
                counter = counter + 2;
            }
        }
        return counter;
    }
}