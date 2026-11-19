import java.util.*;
class Solution {
    public boolean checkRecord(String s) {
        int counter1 = 0;
        int counter2 = 0;
        for(int i = 0;i<s.length();i++)
        {
            if(s.charAt(i) == 'A')
            {
                counter1++;
            }
        }
        for(int i = 0;i<s.length();i++)
        {
            if(s.charAt(i) == 'L')
            {
                while(i<s.length() && s.charAt(i) == 'L')
                {
                    counter2++;
                    i++;
                }
                if(counter2 >= 3)
                {
                    return false;
                }
                counter2 = 0;
            }
        }
        if(counter1 < 2)
        {
            return true;
        }
        return false;
    }

}
