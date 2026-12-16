import java.util.*;
class Solution {
    public int countSegments(String s) {
        String str = s.trim();
        int count = 1;
        if(str.equals(""))
        {
            return 0;
        }
        for(int i = 0;i<str.length();i++)
        {
            if(str.charAt(i) == ' ')
            {
                while(str.charAt(i) == ' ')
                {
                    i++;
                }
                count++;
            }
        }
        return count;
    }
}
