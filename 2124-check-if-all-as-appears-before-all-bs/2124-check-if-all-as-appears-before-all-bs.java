class Solution {
    public static boolean helper(String s)
    {
        if(s.length() == 1)
        {
            return true;
        }
        int i = 1;
        while(i<s.length())
        {
            if(s.charAt(i) == 'a')
            {
                return false;
            }
            i++;
        }
        return true;
    }
    public static boolean checkString(String s) {
        if(s.charAt(0) == 'a')
        {
            int i = 0;
            while(i<s.length())
            {
                if(s.charAt(i) == 'a')
                {
                    i++;
                }
                else
                {
                    return helper(s.substring(i,s.length()));
                }
            }
        }
        else
        {
            return helper(s);
        }
        return true;
    }
}
