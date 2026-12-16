class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int checker_i = 0;
        int counter = 0;
        for(int i = 0;i<arr1.length;i++)
        {
            for(int j = 0;j<arr2.length;j++)
            {
                if((Math.abs(arr1[i]-arr2[j]) <= d))
                {
                    break;  
                }
                if(j == arr2.length-1)
                {
                    counter++;
                }
            }
        }
        return counter;
    }
}
