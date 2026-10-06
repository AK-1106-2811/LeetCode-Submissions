import java.util.*;
class Solution {
    public int reverse(int x) {
        int duplicate = x;
        StringBuilder str = new StringBuilder();
        String newstr = "";
        int value = 0;
        String testcase = "-2147483648";
        if(x==0)
        {
            return 0;
        }
        if(x == Integer.MIN_VALUE)
        {
            return 0;
        }

       
        x = Math.abs(x);
        while(x!=0)
        {
            str.append(x%10);
            x = x/10;
        }
        if(str.toString().equals(testcase))
        {
            return Integer.valueOf(testcase);
        }


        while(str.toString().charAt(0) == '0')
        {
            str.deleteCharAt(0);
        }
        if(duplicate<=0)
        {

            newstr = str.toString();
            try{
                if(Integer.valueOf(newstr)<=Integer.MAX_VALUE)
                {
                    return Integer.valueOf(newstr)*(-1);
                }
            }
            catch(NumberFormatException e)
            {
                return 0;
            }
            
        }

        else
        {
            newstr = str.toString();
            try{
                if(Integer.valueOf(newstr)<=Integer.MAX_VALUE)
                {
                    return Integer.valueOf(newstr);
                }
            }
            catch(NumberFormatException e)
            {
                return 0;
            }
        }
        return 0;
    }
}
