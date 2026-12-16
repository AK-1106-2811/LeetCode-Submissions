class Solution {
    public boolean isPalindrome(int x) {
        int c1 = 0;
        if(x<0)
        {
            return false;
        }
        if(x<10)
        {
            return true;
        }

        String result = String.valueOf(x);
        for(int i =0;i<result.length()/2;i++)
        {
            if(!(result.charAt(i)==result.charAt(result.length()-1-i)))
            {
                c1++; 
            }
        }
        if(c1 != 0)
        {
            return false;
        }
        return true;
    }
}
