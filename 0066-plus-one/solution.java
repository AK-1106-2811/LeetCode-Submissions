class Solution
{
    public static int[] plusOne(int [] array)
    {
        for(int i = array.length-1;i>=0;i--)
        {
            if(array[i]< 9)
            {
                array[i]++;
                return array;
            }
            array[i] = 0;
        }

        int [] newDigits = new int[array.length+1];
        newDigits[0] = 1;

        return newDigits;

    }
}
