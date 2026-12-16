class Solution {
    public static int helper(String s)
    {
        for(int i = 0;i<s.length();i++)
        {
            if(s.charAt(i) == '-')
            {
                return -1;
            }
            if(s.charAt(i) == '+')
            {
                return 1;
            }
        }
        return 0;
    }
    public static int finalValueAfterOperations(String[] operations) {
        int sum = 0;
        for(int i = 0;i<operations.length;i++)
        {

            sum = sum + helper(operations[i]);
        }
        return sum;
    }
}
