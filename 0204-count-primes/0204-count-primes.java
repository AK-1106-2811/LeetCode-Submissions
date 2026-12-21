class Solution {
    public int countPrimes(int n) {
        if(n == 0 || n == 1)
        {
            return 0;
        }
        boolean arr[] = new boolean[n];
        int counter = 0;
        for(int i = 0;i<n;i++)
        {
            arr[i] = true;
        }
        for(int i  = 2;i<n;i++)
        {
            if(arr[i] == true)
            {
                counter++;
                for(int j = i*2;j<n;j = j + i)
                {
                    arr[j] = false;
                }
            }
        }
        return counter;
    }
}